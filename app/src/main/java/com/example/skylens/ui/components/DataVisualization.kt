package com.example.skylens.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sqrt

@Composable
fun ProbabilityDisplay(
    probability: Float,
    modifier: Modifier = Modifier
) {
    var animatedProbability by remember { mutableFloatStateOf(0f) }
    
    LaunchedEffect(probability) {
        animate(
            initialValue = animatedProbability,
            targetValue = probability,
            animationSpec = tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            )
        ) { value, _ ->
            animatedProbability = value
        }
    }
    
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Probability",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "${(animatedProbability * 100).toInt()}%",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun BellCurveChart(
    mean: Float,
    stdDev: Float,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "bell")
    val animatedProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bell progress"
    )
    
    Canvas(
        modifier = modifier
            .height(200.dp)
            .fillMaxWidth()
    ) {
        val width = size.width
        val height = size.height
        val points = mutableListOf<Offset>()
        
        for (i in 0..100) {
            val x = i / 100f * width
            val xValue = (i - 50) / 10f
            val y = height * (1 - normalDist(xValue, mean, stdDev))
            points.add(Offset(x, y))
        }
        
        // Draw gradient under curve
        val fillPath = Path().apply {
            moveTo(0f, height)
            points.forEach { lineTo(it.x, it.y) }
            lineTo(width, height)
            close()
        }
        
        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF1976D2).copy(alpha = 0.3f),
                    Color(0xFF1976D2).copy(alpha = 0.1f)
                )
            )
        )
        
        // Draw animated curve
        for (i in 0 until points.size - 1) {
            val start = points[i]
            val end = points[i + 1]
            drawLine(
                color = Color(0xFF1976D2),
                start = start,
                end = end,
                strokeWidth = 3f
            )
        }
    }
}

@Composable
fun TrendChart(
    data: List<Pair<Float, Float>>,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .height(200.dp)
            .fillMaxWidth()
    ) {
        val width = size.width
        val height = size.height
        val points = data.mapIndexed { index, (_, value) ->
            Offset(
                x = (index / (data.size - 1f)) * width,
                y = height * (1 - value)
            )
        }
        
        // Draw grid lines
    val gridColor = Color(0xFF888888).copy(alpha = 0.1f)
        for (i in 0..4) {
            val y = height * i / 4
            drawLine(
                color = gridColor,
                start = Offset(0f, y),
                end = Offset(width, y),
                strokeWidth = 1f
            )
        }
        
        // Draw trend line
        val path = Path().apply {
            moveTo(points.first().x, points.first().y)
            points.forEach { lineTo(it.x, it.y) }
        }
        
        drawPath(
            path = path,
            color = Color(0xFF1976D2),
            style = Stroke(
                width = 3f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}

private fun normalDist(x: Float, mean: Float, stdDev: Float): Float {
    val variance = stdDev.pow(2)
    return (1 / (stdDev * sqrt(2 * PI.toFloat()))) *
            exp(-(x - mean).pow(2) / (2 * variance))
}