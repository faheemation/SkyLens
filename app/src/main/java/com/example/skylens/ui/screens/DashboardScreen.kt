package com.example.skylens.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skylens.ui.components.*
import com.example.skylens.ui.viewmodel.WeatherViewModel
import com.example.skylens.ui.animation.SharedAnimations
import kotlinx.coroutines.launch
import com.example.skylens.utils.DataExportUtils
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: WeatherViewModel,
    onNavigateBack: () -> Unit = {},
    onNavigateToMenu: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    
    // Optionally, restore state on configuration changes if implemented
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SkyLens") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToMenu) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Location Selection
            LocationSelector(
                selectedLocation = uiState.selectedLocation,
                onLocationSelected = viewModel::updateLocation
            )
            
            // Date Selection
            DateSelector(
                selectedDate = uiState.selectedDate,
                onDateSelected = viewModel::updateDate
            )
            
            // Weather Condition Selection
            WeatherConditionSelector(
                selectedCondition = uiState.selectedCondition,
                onConditionSelected = viewModel::updateWeatherCondition
            )
            
            // Data visualization section
            AnimatedVisibility(
                visible = uiState.selectedLocation != null && uiState.selectedDate != null,
                enter = SharedAnimations.enterTransition,
                exit = SharedAnimations.exitTransition
            ) {
                if (uiState.isLoading) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                WeatherVisualizationContent(
                    probabilityData = uiState.probabilityData,
                    trendData = uiState.trendData
                )
                    
                    // Data Export
                    if (uiState.selectedLocation != null && uiState.selectedDate != null) {
                        DataExport(
                            location = uiState.selectedLocation,
                            date = uiState.selectedDate,
                            probability = uiState.probabilityData?.probability?.toFloat() ?: 0f,
                            onExportComplete = { success, message ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = message,
                                        duration = if (success) SnackbarDuration.Short else SnackbarDuration.Long
                                    )
                                }
                            }
                        )
                    }
                }
            }
            
            // Error Display
            uiState.error?.let { error ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = error,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            
        }
    }
}

@Composable
private fun WeatherVisualizationContent(
    probabilityData: com.example.skylens.data.model.WeatherProbabilityData?,
    trendData: List<Pair<Float, Float>>?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Probability Display
        probabilityData?.let { data ->
            ProbabilityDisplay(
                probability = data.probability.toFloat(),
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // Bell Curve Distribution
        Text(
            text = "Probability Distribution",
            style = MaterialTheme.typography.titleLarge
        )
        
        probabilityData?.let { data ->
            BellCurveChart(
                mean = data.mean,
                stdDev = data.standardDeviation,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }
        
        // Historical Trend
        Text(
            text = "Historical Trend",
            style = MaterialTheme.typography.titleLarge
        )
        
        trendData?.let { data ->
            TrendChart(
                data = data,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }
    }
}

@Composable
private fun WeatherInsightSummary(
    weatherData: com.example.skylens.data.model.WeatherData,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Weather Insight",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            val percentage = (weatherData.probability * 100).toInt()
            Text(
                text = "For ${weatherData.date}, ${weatherData.location.getDisplayName()} has a $percentage% chance of ${weatherData.condition.displayName.lowercase()} and a ${(weatherData.confidence * 100).toInt()}% confidence level.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "Data Source: NASA POWER API",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}
