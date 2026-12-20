package com.driveos.infotainment

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        )

        setContent {
            DriveOS()
        }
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
    fun DriveOS() {

        var darkMode by remember {
            mutableStateOf(true)
        }

        val background = if (darkMode)
            Color(0xFF101318)
        else Color(0xFFF0F2F5)

        val panel = if (darkMode)
            Color(0xFF20262E)
        else Color.White

        val textColor = if (darkMode)
            Color.White
        else Color.Black

        MaterialTheme(
            colorScheme = if (darkMode)
                darkColorScheme()
            else lightColorScheme()
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(background)
                    .padding(12.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        "DriveOS",
                        color = textColor,
                        fontSize = 24.sp
                    )

                    Spacer(Modifier.weight(1f))

                    TextButton(
                        onClick = { darkMode = !darkMode }
                    ) {
                        Text(
                            if (darkMode)
                                "Day Mode"
                            else "Night Mode"
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = panel
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.Center
                        ) {

                            Text(
                                "--",
                                fontSize = 48.sp,
                                color = textColor
                            )

                            Text("km/h")

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "🚙",
                                fontSize = 72.sp
                            )

                            Text(
                                "PERODUA ATIVA",
                                fontSize = 18.sp
                            )

                            Text("H • Black Edition")
                        }
                    }

                    Card(
                        modifier = Modifier
                            .weight(1.5f)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = panel
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.Center
                        ) {

                            Text("Navigation", fontSize = 24.sp)

                            Spacer(Modifier.height(12.dp))

                            Button(
                                onClick = {
                                    openApp("geo:0,0?q=")
                                }
                            ) {
                                Text("Google Maps")
                            }

                            OutlinedButton(
                                onClick = {
                                    openApp("https://waze.com/ul")
                                }
                            ) {
                                Text("Waze")
                            }
                        }
                    }

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = panel
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            verticalArrangement =
                                Arrangement.Center
                        ) {

                            Text("Music", fontSize = 24.sp)

                            Spacer(Modifier.height(12.dp))

                            Button(
                                onClick = {
                                    openApp("spotify:")
                                }
                            ) {
                                Text("Spotify")
                            }

                            OutlinedButton(
                                onClick = {
                                    openApp(
                                        "https://music.youtube.com"
                                    )
                                }
                            ) {
                                Text("YouTube Music")
                            }
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.SpaceEvenly
                ) {

                    TextButton(
                        onClick = {
                            openApp("geo:0,0?q=")
                        }
                    ) {
                        Text("Maps")
                    }

                    TextButton(
                        onClick = {
                            openApp("spotify:")
                        }
                    ) {
                        Text("Music")
                    }

                    TextButton(
                        onClick = {
                            openApp("tel:")
                        }
                    ) {
                        Text("Phone")
                    }

                    TextButton(
                        onClick = {
                            darkMode = !darkMode
                        }
                    ) {
                        Text("Theme")
                    }

                    TextButton(
                        onClick = { finish() }
                    ) {
                        Text("Exit")
                    }
                }
            }
        }
    }
}
