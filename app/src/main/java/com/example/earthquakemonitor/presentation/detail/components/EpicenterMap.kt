package com.example.earthquakemonitor.presentation.detail.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.presentation.common.Formatters
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

private const val INITIAL_ZOOM = 6f

@Composable
fun EpicenterMap(
    detail: EarthquakeDetail,
    modifier: Modifier = Modifier,
) {
    val epicenter = remember(detail.id) { LatLng(detail.latitude, detail.longitude) }

    val cameraPositionState: CameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(epicenter, INITIAL_ZOOM)
    }

    LaunchedEffect(detail.id) {
        cameraPositionState.position = CameraPosition.fromLatLngZoom(epicenter, INITIAL_ZOOM)
    }

    val markerState = remember(detail.id) { MarkerState(position = epicenter) }

    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = remember { MapProperties(isBuildingEnabled = false) },
        uiSettings = remember {
            MapUiSettings(
                zoomControlsEnabled = false,
                myLocationButtonEnabled = false,
                mapToolbarEnabled = false,
            )
        },
    ) {
        Marker(
            state = markerState,
            title = "M ${Formatters.formatMagnitude(detail.magnitude)}",
            snippet = detail.place ?: detail.title,
        )
    }
}
