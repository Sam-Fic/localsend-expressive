package dev.kurokawa.localsend.expressive.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp

/**
 * The screen's own corner radius — the radius MiUIX clips an incoming
 * page's leading corners to while the page slides in.
 *
 * MiUIX ships this helper for Android only
 * (`rememberNavSystemCornerRadius` lives in the navigation library's
 * `androidMain` source set), and this module is Compose Multiplatform:
 * the shared code asks for it through this expect/actual pair. The
 * desktop build has no system corner to follow and answers 0.
 */
internal expect @Composable fun rememberNavSystemCornerRadius(): Dp
