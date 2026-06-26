package com.coderkube.composeuicomponents.maps.interoperability

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberMarkerState
import com.coderkube.composeuicomponents.R
import com.coderkube.composeuicomponents.maps.MapScaffold
import com.coderkube.composeuicomponents.maps.currentMarkerLatLong
import com.coderkube.composeuicomponents.theme.AppThemeState
import com.coderkube.composeuicomponents.theme.BaseView
import com.coderkube.composeuicomponents.theme.SystemUiController

/**
 * Compose Maps in XML views.
 * Include example of how to use compose map in activity or fragment.
 */
class MapsInXMLActivity : AppCompatActivity() {
    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_compose_maps_in_xml)
        val composeView: ComposeView = findViewById(R.id.composeView)
        composeView.setContent {
            val systemUiController = remember { SystemUiController(window) }
            val appTheme = remember { mutableStateOf(AppThemeState()) }

            BaseView(appTheme.value, systemUiController) {
                var showLoading by remember { mutableStateOf(true) }
                val cameraPositionState = rememberCameraPositionState {
                    position = CameraPosition.fromLatLngZoom(currentMarkerLatLong, 15f)
                }

                MapScaffold(
                    title = "Compose Maps In XML",
                    onBackPressed = { onBackPressed() },
                    showLoading = showLoading
                ) {
                    GoogleMap(
                        cameraPositionState = cameraPositionState,
                        onMapLoaded = { showLoading = false }
                    ) {
                        Marker(rememberMarkerState(position = currentMarkerLatLong))
                    }
                }
            }
        }
    }
}