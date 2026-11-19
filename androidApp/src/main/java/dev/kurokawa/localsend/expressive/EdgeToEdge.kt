package dev.kurokawa.localsend.expressive

import android.graphics.Color
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge

/**
 * Edge-to-edge with NO system bar scrims at all.
 *
 * The one-argument `enableEdgeToEdge()` is not scrim-free: its default
 * navigation bar style is `SystemBarStyle.auto(DefaultLightScrim,
 * DefaultDarkScrim)` — i.e. a translucent WHITE strip whenever the system
 * is in light mode. On API 35+ that scrim is painted by the library's own
 * protection layer over the bottom of the window, so a dark app on a
 * light-mode phone got a white bar under a dark page (and the system
 * glyphs stayed dark on top of it). The status bar default is already
 * transparent; the navigation bar was the inconsistent one.
 *
 * Both bars are transparent here: the app paints behind them (its root
 * surface is the page background), and which colour the glyphs get is
 * decided by the theme through `SyncSystemBarsAppearance`.
 */
internal fun ComponentActivity.enableLsexEdgeToEdge() {
    enableEdgeToEdge(
        statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
        navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
    )
}
