package com.hotel.app.presentation.maps

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.hotel.app.R
import com.hotel.app.data.model.MarkerType
import com.hotel.app.data.repository.MapRepository

class MapFragment : Fragment(), OnMapReadyCallback {

    private var googleMap: GoogleMap? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager
            .findFragmentById(R.id.mapView) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        setupMap()
        addMarkers()
    }

    private fun setupMap() {
        googleMap?.apply {
            uiSettings.isZoomControlsEnabled = true
            uiSettings.isCompassEnabled = true
            uiSettings.isMapToolbarEnabled = true

            val hotelLocation = LatLng(55.7558, 37.6173)
            moveCamera(CameraUpdateFactory.newLatLngZoom(hotelLocation, 15f))
        }
    }

    private fun addMarkers() {
        val markers = MapRepository.getMarkers()

        markers.forEach { markerItem ->
            val position = LatLng(markerItem.latitude, markerItem.longitude)

            val color = when (markerItem.type) {
                MarkerType.PARKING    -> BitmapDescriptorFactory.HUE_AZURE
                MarkerType.TAXI       -> BitmapDescriptorFactory.HUE_YELLOW
                MarkerType.BUS_STOP   -> BitmapDescriptorFactory.HUE_GREEN
                MarkerType.RESTAURANT -> BitmapDescriptorFactory.HUE_RED
            }

            val options = MarkerOptions()
                .position(position)
                .title(markerItem.title)
                .snippet(markerItem.description)
                .icon(BitmapDescriptorFactory.defaultMarker(color))

            googleMap?.addMarker(options)
        }
    }
}
