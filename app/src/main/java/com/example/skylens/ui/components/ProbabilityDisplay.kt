package com.example.skylens.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skylens.data.model.WeatherCondition
import kotlin.math.roundToInt

@Composable
fun ProbabilityDisplay(
    probability: Double,
    condition: WeatherCondition,
    modifier: Modifier = Modifier
) {
    val percentage = (probability * 100).roundToInt()
    
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Probability",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Large percentage display
            Text(
                text = "$percentage%",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                color = condition.color
            )
            
            // Bell curve visualization placeholder
            BellCurveChart(
                probability = probability,
                condition = condition,
                modifier = Modifier
                    .weight(1f)
                    .height(120.dp)
            )
        }
        
        // Map visualization placeholder
        MapVisualization(
            probability = probability,
            condition = condition,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )
    }
}

@Composable
private fun BellCurveChart(
    probability: Double,
    condition: WeatherCondition,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Bell Curve",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Distribution",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Simple bar representation
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    repeat(5) { index ->
                        val height = if (index == 2) 40.dp else (20 + index * 5).dp
                        Box(
                            modifier = Modifier
                                .width(8.dp)
                                .height(height)
                                .clip(RoundedCornerShape(2.dp))
                                .background(condition.color.copy(alpha = 0.7f))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MapVisualization(
    probability: Double,
    condition: WeatherCondition,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Heat Map",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Simple heat map representation
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            when {
                                probability > 0.7 -> condition.color.copy(alpha = 0.8f)
                                probability > 0.4 -> condition.color.copy(alpha = 0.5f)
                                else -> condition.color.copy(alpha = 0.2f)
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "📍",
                        fontSize = 24.sp
                    )
                }
                
                Text(
                    text = "Risk Level: ${getRiskLevel(probability)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun getRiskLevel(probability: Double): String {
    return when {
        probability > 0.8 -> "Extreme"
        probability > 0.6 -> "High"
        probability > 0.4 -> "Moderate"
        else -> "Low"
    }
}
