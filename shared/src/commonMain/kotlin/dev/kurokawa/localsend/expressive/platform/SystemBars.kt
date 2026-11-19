package dev.kurokawa.localsend.expressive.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Whether the theme this composition sits under is a dark one.
 *
 * Provided by `LocalSendExpressiveTheme` from the luminance of the scheme
 * that is actually on screen, so it is right even for a dark-bodied
 * colour scheme running in "light" mode. Read by [SyncSystemBars] below —
 * the system bars need it in windows where the theme itself cannot pass
 * an argument (a Dialog's content is composed separately).
 */
val LocalAppThemeDark = staticCompositionLocalOf { false }

/**
 * Tells the platform how the window's system bars look, in terms of the
 * APP's theme rather than the system's.
 *
 * The app carries its own Light / Dark switch (`themeMode`), and it runs
 * edge-to-edge — the status bar and the navigation bar are drawn by the
 * app, not by the system. Which colour the clock, the battery and the
 * navigation buttons should be is therefore an APP decision, and the
 * platform has no way to guess it: `enableEdgeToEdge()` picks the glyph
 * colour from the SYSTEM dark mode at launch and never looks at the app
 * theme again. So a dark app on a light-mode phone kept dark glyphs on a
 * dark background (an invisible clock and battery) and vice versa.
 *
 * Call it from the theme, and AGAIN inside the content of every
 * full-screen Dialog: a dialog owns a window of its own, and the theme
 * composable runs outside it — its `LocalView` is the activity's, so the
 * dialog's window would keep whatever glyph colour it was born with.
 */
@Composable
expect fun SyncSystemBarsAppearance(dark: Boolean)

/**
 * [SyncSystemBarsAppearance] for the theme this composition sits under —
 * including the theme inherited through a Dialog's separate composition.
 */
@Composable
fun SyncSystemBars() {
    SyncSystemBarsAppearance(LocalAppThemeDark.current)
}
