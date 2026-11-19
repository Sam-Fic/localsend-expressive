package dev.kurokawa.localsend.expressive.platform

import androidx.compose.runtime.Composable

/**
 * Installs the platform's back-event source for MiUIX's navigation runtime.
 *
 * `NavDisplay` does not watch the platform's back button itself: it registers
 * a handler on the `androidx.navigationevent` dispatcher it finds in
 * `LocalNavigationEventDispatcherOwner`, and the platform is responsible for
 * feeding that dispatcher. When no owner is provided the library's
 * `PredictiveBackHandlerWithSessions` returns immediately (see its
 * `?: return`) — the back handler is never registered, and Android's back
 * button falls through to the activity and finishes it. That was why back
 * from any Settings subpage closed the app instead of popping one page, while
 * the edge swipe (a plain pointer gesture drawn by the library) kept working.
 *
 * Everything inside [content] can therefore navigate with the system back
 * button, the predictive-back gesture, and the edge swipe, all driven by the
 * same animation.
 *
 * Desktop has no system back button; there the content is rendered as-is.
 */
@Composable
expect fun LsexNavigationEventHost(content: @Composable () -> Unit)
