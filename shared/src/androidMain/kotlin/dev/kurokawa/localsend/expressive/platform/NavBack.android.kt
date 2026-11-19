package dev.kurokawa.localsend.expressive.platform

import android.content.Context
import android.content.ContextWrapper
import androidx.activity.BackEventCompat
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigationevent.NavigationEvent
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventDispatcherOwner
import androidx.navigationevent.NavigationEventInput
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner

/**
 * Android: feed the activity's back events into the navigation runtime.
 *
 * MiUIX's `NavDisplay` registers its back handler on the dispatcher found in
 * `LocalNavigationEventDispatcherOwner`. Compose does not put one there by
 * itself, and `ComponentActivity` is not an owner either, so the lookup
 * returned `null`, the library's handler was never registered, and the back
 * button reached the activity — closing the app from every subpage while the
 * edge swipe (a pointer gesture the library draws itself) kept working.
 *
 * The dispatcher is fed from `OnBackPressedDispatcher` and not straight from
 * `OnBackInvokedDispatcher` on purpose: activity 1.11 already owns that
 * registration and applies the per-API-level differences (API 33 delivers a
 * bare invoke, API 34+ delivers the full predictive-back stream). A callback
 * there is also `isEnabled`-gated, so with an empty navigation stack the
 * activity gets the back event back and closes the app — exactly the
 * behaviour a root page should have.
 *
 * The owner is provided through the CompositionLocal rather than the view-tree
 * tag so that Dialogs — separate windows, separate view trees, but child
 * compositions — inherit it and can run a `NavDisplay` of their own.
 */
@Composable
actual fun LsexNavigationEventHost(content: @Composable () -> Unit) {
    val activity = LocalContext.current.findLsexActivity()
    if (activity == null) {
        content()
        return
    }
    val owner = remember(activity) { ActivityNavigationEventOwner(activity) }
    DisposableEffect(owner) {
        owner.install()
        onDispose { owner.dispose() }
    }
    CompositionLocalProvider(LocalNavigationEventDispatcherOwner provides owner) {
        content()
    }
}

/**
 * One activity's navigation-event plumbing: a dispatcher, an input that the
 * back callback writes into, and the callback itself.
 */
private class ActivityNavigationEventOwner(
    private val activity: ComponentActivity,
) : NavigationEventDispatcherOwner {

    override val navigationEventDispatcher = NavigationEventDispatcher()

    /** Set once the callback exists; the input reports handler availability into it. */
    private var onEnabledChanged: ((Boolean) -> Unit)? = null

    /**
     * The bridge from the activity's back callback into the dispatcher.
     *
     * `NavigationEventInput`'s dispatch methods are protected, which is why
     * this has to be a subclass rather than a `DirectNavigationEventInput`.
     */
    private val input = object : NavigationEventInput() {
        override fun onHasEnabledHandlersChanged(hasEnabledHandlers: Boolean) {
            onEnabledChanged?.invoke(hasEnabledHandlers)
        }

        fun started(event: NavigationEvent) = dispatchOnBackStarted(event)

        fun progressed(event: NavigationEvent) = dispatchOnBackProgressed(event)

        fun cancelled() = dispatchOnBackCancelled()

        fun completed() = dispatchOnBackCompleted()
    }

    /**
     * Enabled only while some navigation handler wants the event. A disabled
     * callback is invisible to `OnBackPressedDispatcher`, so the system's own
     * "leave the app" behaviour survives on a root page and inside overlays
     * that registered a handler after us.
     */
    private val backCallback = object : OnBackPressedCallback(false) {
        override fun handleOnBackStarted(backEvent: BackEventCompat) {
            input.started(backEvent.toNavigationEvent())
        }

        override fun handleOnBackProgressed(backEvent: BackEventCompat) {
            input.progressed(backEvent.toNavigationEvent())
        }

        override fun handleOnBackPressed() {
            // API 33 and below never send a started/progressed pair, so this
            // arrives as a discrete completion — which the library commits
            // immediately (`onCommit(null)`), animating the pop from rest.
            input.completed()
        }

        override fun handleOnBackCancelled() {
            input.cancelled()
        }
    }

    init {
        onEnabledChanged = { enabled -> backCallback.isEnabled = enabled }
    }

    fun install() {
        navigationEventDispatcher.addInput(input)
        activity.onBackPressedDispatcher.addCallback(activity, backCallback)
    }

    fun dispose() {
        backCallback.isEnabled = false
        backCallback.remove()
        navigationEventDispatcher.removeInput(input)
        navigationEventDispatcher.dispose()
    }
}

/** `BackEventCompat` and `NavigationEvent` carry the same five fields. */
private fun BackEventCompat.toNavigationEvent(): NavigationEvent = NavigationEvent(
    when (swipeEdge) {
        BackEventCompat.EDGE_LEFT -> NavigationEvent.EDGE_LEFT
        BackEventCompat.EDGE_RIGHT -> NavigationEvent.EDGE_RIGHT
        else -> NavigationEvent.EDGE_NONE
    },
    progress,
    touchX,
    touchY,
    frameTimeMillis,
)

/** The activity behind a (possibly wrapped) context. */
private tailrec fun Context.findLsexActivity(): ComponentActivity? = when (this) {
    is ComponentActivity -> this
    is ContextWrapper -> baseContext.findLsexActivity()
    else -> null
}
