package com.example.skylens.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skylens.data.model.Location
import java.time.LocalDate
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import org.json.JSONObject
import java.time.format.DateTimeFormatter

@Composable
fun DataExport(
    location: Location?,
    date: LocalDate?,
    probability: Float,
    onExportComplete: (Boolean, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showExportOptions by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Export header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Export Data",
                style = MaterialTheme.typography.titleLarge
            )
            
            IconButton(onClick = { showExportOptions = !showExportOptions }) {
                Icon(Icons.Filled.Menu, "Export options")
            }
        }
        
        // Export options
        AnimatedVisibility(
            visible = showExportOptions,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = {
                        scope.launch {
                            exportCsv(location, date, probability, onExportComplete)
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Export as CSV")
                }
                
                Button(
                    onClick = {
                        scope.launch {
                            exportJson(location, date, probability, onExportComplete)
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Export as JSON")
                }
            }
        }
    }
}

private suspend fun exportCsv(
    location: Location?,
    date: LocalDate?,
    probability: Float,
    onComplete: (Boolean, String) -> Unit
) {
    try {
        val csv = buildString {
            appendLine("Location,Date,Probability")
            appendLine("${location?.getDisplayName() ?: "N/A"},${date?.format(DateTimeFormatter.ISO_DATE) ?: "N/A"},${probability * 100}%")
        }
        
        val fileName = "weather_data_${System.currentTimeMillis()}.csv"
        val file = File(System.getProperty("user.home"), fileName)
        
        FileOutputStream(file).use { it.write(csv.toByteArray()) }
        onComplete(true, "Data exported to $fileName")
    } catch (e: Exception) {
        onComplete(false, "Failed to export CSV: ${e.message}")
    }
}

private suspend fun exportJson(
    location: Location?,
    date: LocalDate?,
    probability: Float,
    onComplete: (Boolean, String) -> Unit
) {
    try {
        val json = JSONObject().apply {
            put("location", JSONObject().apply {
                location?.let {
                    put("name", it.name)
                    put("latitude", it.latitude)
                    put("longitude", it.longitude)
                    put("country", it.country)
                    put("state", it.state)
                }
            })
            put("date", date?.format(DateTimeFormatter.ISO_DATE))
            put("probability", probability)
            put("timestamp", System.currentTimeMillis())
        }
        
        val fileName = "weather_data_${System.currentTimeMillis()}.json"
        val file = File(System.getProperty("user.home"), fileName)
        
        FileOutputStream(file).use { it.write(json.toString(2).toByteArray()) }
        onComplete(true, "Data exported to $fileName")
    } catch (e: Exception) {
        onComplete(false, "Failed to export JSON: ${e.message}")
    }
}