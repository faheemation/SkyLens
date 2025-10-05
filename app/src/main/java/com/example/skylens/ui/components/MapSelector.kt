package com.example.skylens.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.skylens.data.model.Location
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MapSelector(
    selectedLocation: Location?,
    onLocationSelected: (Location) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showMap by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Map Selection",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalIconButton(onClick = { onLocationSelected(Location(0.0, 0.0, "", "")) }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset map")
                }

                FilledIconButton(onClick = { showMap = !showMap }) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = if (showMap) "Hide map" else "Show map"
                    )
                }
            }
        }

        // Animated map visibility
        AnimatedVisibility(
            visible = showMap,
            enter = fadeIn(animationSpec = tween(500)) +
                    expandVertically(animationSpec = spring()),
            exit = fadeOut(animationSpec = tween(300)) +
                    shrinkVertically(animationSpec = spring())
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .animateContentSize()
            ) {
                MapView(
                    selectedLocation = selectedLocation,
                    onLocationSelected = onLocationSelected,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

/**
 * Google Maps Composable using Maps Compose Library
 */
@Composable
fun MapView(
    selectedLocation: Location?,
    onLocationSelected: (Location) -> Unit,
    modifier: Modifier = Modifier
) {
    val defaultLocation = LatLng(28.6139, 77.2090) // New Delhi
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            selectedLocation?.let { LatLng(it.latitude, it.longitude) } ?: defaultLocation,
            5f
        )
    }

    GoogleMap(
        modifier = modifier,
        cameraPositionState = cameraPositionState,
        onMapClick = { latLng ->
            onLocationSelected(
                Location(
                    latitude = latLng.latitude,
                    longitude = latLng.longitude,
                    name = "Pinned Location",
                    country = ""
                )
            )
        }
    ) {
        selectedLocation?.let {
            Marker(
                state = MarkerState(position = LatLng(it.latitude, it.longitude)),
                title = it.name,
                snippet = it.country
            )
        }
    }
}

// Removed invalid/duplicate code and fixed composable context issues
                    // All code below this line is intentionally left blank to avoid duplicate/invalid declarations
