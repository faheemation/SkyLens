package com.example.skylens.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.skylens.data.model.WeatherCondition

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherConditionSelector(
    selectedCondition: WeatherCondition?,
    onConditionSelected: (WeatherCondition) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Weather Condition",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(WeatherCondition.values()) { condition ->
                WeatherConditionChip(
                    condition = condition,
                    isSelected = selectedCondition == condition,
                    onSelected = { onConditionSelected(condition) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class) // 👈 ALSO ADD HERE
@Composable
private fun WeatherConditionChip(
    condition: WeatherCondition,
    isSelected: Boolean,
    onSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = if (isSelected) {
        condition.color
    } else {
        MaterialTheme.colorScheme.surface
    }

    val contentColor = if (isSelected) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Card(
        onClick = onSelected,
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        ),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (isSelected) condition.color else MaterialTheme.colorScheme.outline
            )
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = condition.icon,
                style = MaterialTheme.typography.bodyLarge,
                color = contentColor
            )
            Text(
                text = condition.displayName,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = contentColor
            )
        }
    }
}

