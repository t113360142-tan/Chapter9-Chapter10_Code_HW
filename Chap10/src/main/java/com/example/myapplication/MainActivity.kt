package com.example.myapplication

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions

class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    // 權限要求結果
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1) {
            for (result in grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    finish() // 若使用者拒絕給予權限則關閉 App
                } else {
                    initMap() // 執行 initMap()
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 檢查使用者是否已授權定位權限
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // 要求定位權限
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                1
            )
        } else {
            initMap()
        }
    }

    private fun initMap() {
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as? SupportMapFragment
        mapFragment?.getMapAsync(this) // 連接 MapFragment 物件
    }

    override fun onMapReady(googleMap: GoogleMap) {
        // 檢查是否授權定位權限
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        // 顯示目前位置與目前位置的按鈕
        googleMap.isMyLocationEnabled = true

        // 加入標記 (建立 MarkerOptions 物件)
        val markerOptions = MarkerOptions()
        markerOptions.position(LatLng(25.033611, 121.565000))
        markerOptions.title("台北 101")
        markerOptions.draggable(true)
        googleMap.addMarker(markerOptions)

        markerOptions.position(LatLng(25.047924, 121.517081))
        markerOptions.title("台北車站")
        markerOptions.draggable(true)
        googleMap.addMarker(markerOptions)

        // 繪製線段 (建立 PolylineOptions 物件)
        val polylineOptions = PolylineOptions()
        polylineOptions.add(LatLng(25.033611, 121.565000))
        polylineOptions.add(LatLng(25.032728, 121.564137))
        polylineOptions.add(LatLng(25.047924, 121.517081))
        polylineOptions.color(Color.BLUE)
        val polyline = googleMap.addPolyline(polylineOptions)
        polyline.width = 10f

        // 初始化地圖中心點及大小 (移動鏡頭)
        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(
                LatLng(25.034, 121.545),
                13f
            )
        )
    }
}