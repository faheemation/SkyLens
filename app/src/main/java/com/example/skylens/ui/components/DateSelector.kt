package com.example.skylens.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.ZoneId
import java.time.Instant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateSelector(
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    modifier: Modifier = Modifier
) {
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Select Date",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        OutlinedTextField(
            value = selectedDate?.format(DateTimeFormatter.ofPattern("MMMM d, yyyy")) ?: "",
            onValueChange = { },
            readOnly = true,
            placeholder = { Text("Select a date") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Calendar"
                )
            },
            trailingIcon = {
                TextButton(
                    onClick = { showDatePicker = true }
                ) {
                    Text("Select")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Date picker dialog
        if (showDatePicker) {
            DatePickerDialog(
                selectedDate = selectedDate,
                onDateSelected = onDateSelected,
                onDismiss = { showDatePicker = false }
            )
        }
    }
}

@Composable
private fun DatePickerDialog(
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit,
    onDismiss: () -> Unit
) {
    // Simple date input fields
    var selectedYear by remember { mutableStateOf(selectedDate?.year ?: 2024) }
    var selectedMonth by remember { mutableStateOf(selectedDate?.monthValue ?: 1) }
    var selectedDay by remember { mutableStateOf(selectedDate?.dayOfMonth ?: 1) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Date") },
        text = {
            Column {
                Text("Choose a date for weather planning:")
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Year selector
                    Column {
                        Text("Year", style = MaterialTheme.typography.labelMedium)
                        OutlinedTextField(
                            value = selectedYear.toString(),
                            onValueChange = { 
                                selectedYear = it.toIntOrNull() ?: 2024
                            },
                            modifier = Modifier.width(80.dp)
                        )
                    }
                    
                    // Month selector
                    Column {
                        Text("Month", style = MaterialTheme.typography.labelMedium)
                        OutlinedTextField(
                            value = selectedMonth.toString(),
                            onValueChange = { 
                                selectedMonth = it.toIntOrNull()?.coerceIn(1, 12) ?: 1
                            },
                            modifier = Modifier.width(60.dp)
                        )
                    }
                    
                    // Day selector
                    Column {
                        Text("Day", style = MaterialTheme.typography.labelMedium)
                        OutlinedTextField(
                            value = selectedDay.toString(),
                            onValueChange = { 
                                selectedDay = it.toIntOrNull()?.coerceIn(1, 31) ?: 1
                            },
                            modifier = Modifier.width(60.dp)
                        )
                    }
                }
                
                // Quick date buttons
                Spacer(modifier = Modifier.height(16.dp))
                Text("Quick select:", style = MaterialTheme.typography.labelMedium)
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val today = LocalDate.now()
                            selectedYear = today.year
                            selectedMonth = today.monthValue
                            selectedDay = today.dayOfMonth
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Today")
                    }
                    
                    Button(
                        onClick = {
                            val tomorrow = LocalDate.now().plusDays(1)
                            selectedYear = tomorrow.year
                            selectedMonth = tomorrow.monthValue
                            selectedDay = tomorrow.dayOfMonth
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Tomorrow")
                    }
                }
                
                Button(
                    onClick = {
                        val nextWeek = LocalDate.now().plusWeeks(1)
                        selectedYear = nextWeek.year
                        selectedMonth = nextWeek.monthValue
                        selectedDay = nextWeek.dayOfMonth
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Next Week")
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    try {
                        val newDate = LocalDate.of(selectedYear, selectedMonth, selectedDay)
                        onDateSelected(newDate)
                        onDismiss()
                    } catch (e: Exception) {
                        // Handle invalid date
                    }
                }
            ) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

