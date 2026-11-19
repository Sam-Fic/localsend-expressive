package dev.kurokawa.localsend.expressive.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.nav.core.rememberNavSystemCornerRadius as miuixSystemCornerRadius

/** Android has a real screen corner — MiUIX reads it off the window. */
internal actual @Composable fun rememberNavSystemCornerRadius(): Dp =
    miuixSystemCornerRadius()
