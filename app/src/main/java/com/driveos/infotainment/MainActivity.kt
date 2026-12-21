package com.driveos.infotainment

import android.Manifest
import android.os.Bundle
import android.content.Intent
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.net.Uri
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

class MainActivity : ComponentActivity(), LocationListener {

    private var speed by mutableStateOf<Int?>(null)
    private lateinit var locationManager: LocationManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        )

        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        locationManager = getSystemService(
            Context.LOCATION_SERVICE
        ) as LocationManager

        setContent {
            Dashboard()
        }
    }

    override fun onResume() {
        super.onResume()
        startGPS()
    }

    override fun onPause() {
        super.onPause()
        locationManager.removeUpdates(this)
        speed = null
    }

    private fun startGPS() {
        if (checkSelfPermission(
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) return

        try {
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                1000L,
                0f,
                this
            )
        } catch (e: Exception) {
            speed = null
        }
    }

    override fun onLocationChanged(location: Location) {
        speed = if (location.hasSpeed())
            (location.speed * 3.6f).roundToInt()
        else null
    }

    override fun onProviderDisabled(provider: String) {
        speed = null
    }

    override fun onProviderEnabled(provider: String) {}

    override fun onStatusChanged(
        provider: String?,
        status: Int,
        extras: Bundle?
    ) {}

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode, permissions, grantResults
        )
        if (requestCode == 100) startGPS()
    }

    private fun openApp(url: String) {
        try {
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse(url))
            )
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Application unavailable",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    @Composable
    fun Dashboard() {

        var dark by remember { mutableStateOf(true) }
        var page by remember { mutableStateOf("Home") }
        var clock by remember { mutableStateOf("") }

        LaunchedEffect(Unit) {
            while (true) {
                clock = SimpleDateFormat(
                    "hh:mm a", Locale.getDefault()
                ).format(Date())
                delay(1000)
            }
        }

        val bg = if (dark)
            Color(0xFF10151C) else Color(0xFFE8EDF3)

        val panel = if (dark)
            Color(0xFF202A36) else Color.White

        val fg = if (dark)
            Color.White else Color(0xFF142030)

        val accent = Color(0xFF2684FF)

        MaterialTheme(
            colorScheme = if (dark)
                darkColorScheme(
                    primary = accent,
                    onPrimary = Color.White
                )
            else lightColorScheme(
                primary = accent,
                onPrimary = Color.White
            )
        ) {

            Column(
                Modifier.fillMaxSize()
                    .background(bg)
                    .padding(14.dp)
            ) {

                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "DriveOS",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = fg
                    )

                    Spacer(Modifier.weight(1f))

                    Text(
                        clock,
                        fontSize = 24.sp,
                        color = fg
                    )

                    Spacer(Modifier.weight(1f))

                    Button(
                        onClick = { dark = !dark }
                    ) {
                        Text(
                            if (dark) "DAY" else "NIGHT",
                            fontSize = 16.sp
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                Row(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    Column(
                        Modifier.weight(1f)
                            .fillMaxHeight()
                            .background(
                                panel,
                                RoundedCornerShape(22.dp)
                            )
                            .padding(12.dp),
                        horizontalAlignment =
                            Alignment.CenterHorizontally,
                        verticalArrangement =
                            Arrangement.Center
                    ) {

                        Text(
                            speed?.toString() ?: "--",
                            fontSize = 64.sp,
                            fontWeight = FontWeight.Bold,
                            color = fg
                        )

                        Text("km/h • GPS", color = fg)

                        CarGraphic(
                            Modifier.fillMaxWidth()
                                .weight(1f)
                        )

                        Text(
                            "PERODUA ATIVA H",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = fg
                        )

                        Text(
                            "BLACK EDITION",
                            fontSize = 14.sp,
                            color = fg
                        )
                    }

                    Column(
                        Modifier.weight(1.6f)
                            .fillMaxHeight()
                            .background(
                                panel,
                                RoundedCornerShape(22.dp)
                            )
                            .padding(18.dp),
                        verticalArrangement =
                            Arrangement.Center,
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Text(
                            page,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = fg
                        )

                        Spacer(Modifier.height(16.dp))

                        when (page) {

                            "Music" -> {
                                LargeButton("Spotify") {
                                    openApp("spotify:")
                                }
                                LargeButton("YouTube Music") {
                                    openApp(
                                        "https://music.youtube.com"
                                    )
                                }
                            }

                            "Phone" -> {
                                LargeButton("Open Phone") {
                                    openApp("tel:")
                                }
                            }

                            "Settings" -> {
                                LargeButton("Enable GPS") {
                                    requestPermissions(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        ), 100
                                    )
                                }

                                LargeButton("Exit DriveOS") {
                                    finish()
                                }
                            }

                            else -> {
                                LargeButton("Google Maps") {
                                    openApp("geo:0,0?q=")
                                }

                                LargeButton("Waze") {
                                    openApp("https://waze.com/ul")
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                Row(
                    Modifier.fillMaxWidth()
                        .background(
                            panel,
                            RoundedCornerShape(18.dp)
                        )
                        .padding(6.dp),
                    horizontalArrangement =
                        Arrangement.SpaceEvenly
                ) {

                    listOf(
                        "Home", "Maps", "Music",
                        "Phone", "Settings"
                    ).forEach { item ->

                        TextButton(
                            onClick = { page = item },
                            modifier = Modifier.heightIn(
                                min = 48.dp
                            )
                        ) {
                            Text(
                                item,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (page == item)
                                    accent else fg
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun LargeButton(
        label: String,
        action: () -> Unit
    ) {
        Button(
            onClick = action,
            modifier = Modifier.fillMaxWidth()
                .padding(vertical = 5.dp)
                .heightIn(min = 54.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(label, fontSize = 20.sp)
        }
    }

    @Composable
    fun CarGraphic(modifier: Modifier) {

        Canvas(modifier.padding(10.dp)) {

            val w = size.width
            val h = size.height

            drawOval(
                color = Color(0xFF101010),
                topLeft = Offset(w * .08f, h * .76f),
                size = Size(w * .84f, h * .12f)
            )

            val body = Path().apply {
                moveTo(w * .06f, h * .70f)
                lineTo(w * .09f, h * .47f)
                lineTo(w * .25f, h * .39f)
                lineTo(w * .36f, h * .20f)
                lineTo(w * .68f, h * .20f)
                lineTo(w * .84f, h * .43f)
                lineTo(w * .94f, h * .49f)
                lineTo(w * .96f, h * .72f)
                lineTo(w * .06f, h * .72f)
                close()
            }

            drawPath(body, Color(0xFF080A0D))

            val glass = Path().apply {
                moveTo(w * .29f, h * .41f)
                lineTo(w * .38f, h * .24f)
                lineTo(w * .66f, h * .24f)
                lineTo(w * .79f, h * .41f)
                close()
            }

            drawPath(glass, Color(0xFF526778))

            drawLine(
                Color(0xFF778899),
                Offset(w * .10f, h * .48f),
                Offset(w * .90f, h * .48f),
                strokeWidth = 3f
            )

            drawRect(
                Color(0xFFE5F5FF),
                Offset(w * .08f, h * .50f),
                Size(w * .12f, h * .05f)
            )

            drawRect(
                Color(0xFFFF3535),
                Offset(w * .85f, h * .49f),
                Size(w * .09f, h * .05f)
            )

            listOf(.24f, .78f).forEach { x ->
                val center = Offset(w * x, h * .73f)
                val radius = minOf(w * .095f, h * .14f)

                drawCircle(
                    Color.Black,
                    radius,
                    center
                )

                drawCircle(
                    Color(0xFF929CA8),
                    radius * .62f,
                    center
                )

                drawCircle(
                    Color(0xFF303640),
                    radius * .28f,
                    center
                )
            }
        }
    }
}
