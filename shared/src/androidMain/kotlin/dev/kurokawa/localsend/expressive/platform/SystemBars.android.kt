package dev.kurokawa.localsend.expressive.platform

import android.view.View
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.ViewCompat

/**
 * Android: flip the window's glyph appearance to match the app theme.
 *
 * The app is edge-to-edge (see `enableLsexEdgeToEdge` in the androidApp
 * module), so the bars are transparent and the app paints behind them —
 * the only thing the system still controls is the GLYPH colour, which is
 * exactly what `isAppearanceLightStatusBars` /
 * `isAppearanceLightNavigationBars` switch.
 *
 * The controller is resolved FROM THE VIEW and not from an activity: a
 * Dialog (the full-screen pickers, the link page, the transfer sheet)
 * lives in its own window with its own glyph appearance, so flipping the
 * activity's window left the dialog showing white glyphs over a white
 * strip — the clock and the battery were there, just invisible. Asking
 * the view for its own window's controller covers the activity and every
 * dialog in one line.
 *
 * Also re-applied on attach: the request needs the view to be attached
 * to its window to find that window, and composition can run first.
 */
@Composable
actual fun SyncSystemBarsAppearance(dark: Boolean) {
    val view = LocalView.current
    if (view.isInEditMode) return
    DisposableEffect(view, dark) {
        fun apply() {
            ViewCompat.getWindowInsetsController(view)?.apply {
                // "light bars" means the glyphs are dark-on-light.
                isAppearanceLightStatusBars = !dark
                isAppearanceLightNavigationBars = !dark
            }
        }
        apply()
        val listener = object : View.OnAttachStateChangeListener {
            override fun onViewAttachedToWindow(v: View) = apply()
            override fun onViewDetachedFromWindow(v: View) = Unit
        }
        view.addOnAttachStateChangeListener(listener)
        onDispose { view.removeOnAttachStateChangeListener(listener) }
    }
}
