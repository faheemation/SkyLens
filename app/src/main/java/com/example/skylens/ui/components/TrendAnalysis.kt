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
import com.example.skylens.data.model.HistoricalDataPoint
import com.example.skylens.data.model.TrendDirection
import kotlin.math.abs

@Composable
fun TrendAnalysis(
    historicalData: List<HistoricalDataPoint>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Trend Analysis",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        if (historicalData.isNotEmpty()) {
            TrendChart(
                data = historicalData,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            
            TrendSummary(
                data = historicalData,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            // Placeholder for when no data is available
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Historical data will be displayed here",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun TrendChart(
    data: List<HistoricalDataPoint>,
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
                    text = "Historical Trend",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Simple trend line representation
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    data.take(5).forEachIndexed { index, point ->
                        val height = (point.probability * 100).toInt().coerceIn(10, 80)
                        val color = when {
                            point.probability > 0.7 -> MaterialTheme.colorScheme.error
                            point.probability > 0.4 -> MaterialTheme.colorScheme.tertiary
                            else -> MaterialTheme.colorScheme.primary
                        }
                        
                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(height.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(color)
                        )
                    }
                }
                
                Text(
                    text = "1980 → 2020",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TrendSummary(
    data: List<HistoricalDataPoint>,
    modifier: Modifier = Modifier
) {
    val trendDirection = calculateTrendDirection(data)
    val changeRate = calculateChangeRate(data)
    
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = when (trendDirection) {
                TrendDirection.INCREASING -> MaterialTheme.colorScheme.errorContainer
                TrendDirection.DECREASING -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = getTrendIcon(trendDirection),
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = getTrendDescription(trendDirection, changeRate),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
            }
            
            Text(
                text = "Based on ${data.size} years of historical data",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun calculateTrendDirection(data: List<HistoricalDataPoint>): TrendDirection {
    if (data.size < 2) return TrendDirection.STABLE
    
    val firstHalf = data.take(data.size / 2).map { it.probability }.average()
    val secondHalf = data.drop(data.size / 2).map { it.probability }.average()
    
    val change = secondHalf - firstHalf
    return when {
        change > 0.1 -> TrendDirection.INCREASING
        change < -0.1 -> TrendDirection.DECREASING
        else -> TrendDirection.STABLE
    }
}

private fun calculateChangeRate(data: List<HistoricalDataPoint>): Double {
    if (data.size < 2) return 0.0
    
    val firstValue = data.first().probability
    val lastValue = data.last().probability
    val years = data.last().year - data.first().year
    
    return if (years > 0) {
        ((lastValue - firstValue) / firstValue) * 100 / (years / 10.0) // Change per decade
    } else 0.0
}

private fun getTrendIcon(direction: TrendDirection): String {
    return when (direction) {
        TrendDirection.INCREASING -> "📈"
        TrendDirection.DECREASING -> "📉"
        TrendDirection.STABLE -> "➡️"
        TrendDirection.VARIABLE -> "📊"
    }
}

private fun getTrendDescription(direction: TrendDirection, changeRate: Double): String {
    return when (direction) {
        TrendDirection.INCREASING -> "Increasing trend (+${String.format("%.1f", abs(changeRate))}% per decade)"
        TrendDirection.DECREASING -> "Decreasing trend (-${String.format("%.1f", abs(changeRate))}% per decade)"
        TrendDirection.STABLE -> "Stable trend"
        TrendDirection.VARIABLE -> "Variable trend"
    }
}
