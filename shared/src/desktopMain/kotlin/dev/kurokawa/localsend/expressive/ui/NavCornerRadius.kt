package dev.kurokawa.localsend.expressive.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** A desktop window has no system corner radius to follow. */
internal actual @Composable fun rememberNavSystemCornerRadius(): Dp = 0.dp
