package dev.kurokawa.localsend.expressive.platform

import androidx.compose.runtime.Composable

/**
 * Desktop draws its own window chrome and no system bars sit over the
 * app content, so there is no glyph colour to choose.
 */
@Composable
actual fun SyncSystemBarsAppearance(dark: Boolean) {
}
