package dev.kurokawa.localsend.expressive.platform

import androidx.compose.runtime.Composable

/**
 * Desktop: no back-event source to install.
 *
 * The JVM window host has no system back button; the AppRoot's own
 * navigation runtime gets nothing to listen to, and the edge-swipe /
 * toolbar back affordances keep working as before.
 */
@Composable
actual fun LsexNavigationEventHost(content: @Composable () -> Unit) = content()
