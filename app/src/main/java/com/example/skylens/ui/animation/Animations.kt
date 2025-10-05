package com.example.skylens.ui.animation

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.runtime.Composable

// Shared animations for consistent look across the app
object SharedAnimations {
    val DefaultDuration = 300

    // Enter transition for cards and containers
    val enterTransition = fadeIn(
        animationSpec = tween(
            durationMillis = DefaultDuration,
            easing = FastOutSlowInEasing
        )
    ) + expandVertically(
        animationSpec = tween(
            durationMillis = DefaultDuration,
            easing = FastOutSlowInEasing
        )
    )

    // Exit transition for cards and containers
    val exitTransition = fadeOut(
        animationSpec = tween(
            durationMillis = DefaultDuration,
            easing = FastOutSlowInEasing
        )
    ) + shrinkVertically(
        animationSpec = tween(
            durationMillis = DefaultDuration,
            easing = FastOutSlowInEasing
        )
    )

    // Pulse animation for selection indicators
    val pulseSpec = infiniteRepeatable<Float>(
        animation = tween(800, easing = FastOutSlowInEasing),
        repeatMode = RepeatMode.Reverse
    )
}

@Composable
fun AnimatedVisibilityScope.enterAnimation(content: @Composable AnimatedVisibilityScope.() -> Unit) {
    content()
}