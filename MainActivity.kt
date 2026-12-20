package com.driveos.infotainment
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
class MainActivity: ComponentActivity() {
 fun open(uri:String) { try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(uri))) } catch(e:Exception) { Toast.makeText(this,"App unavailable",Toast.LENGTH_SHORT).show() } }
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState); setContent {
 var dark by remember { mutableStateOf(true) }
 MaterialTheme(colorScheme=if(dark) darkColorScheme() else lightColorScheme()) { Surface(Modifier.fillMaxSize()) { Column(Modifier.fillMaxSize().padding(12.dp), verticalArrangement=Arrangement.spacedBy(8.dp)) {
 Row(verticalAlignment=Alignment.CenterVertically) { Text("DriveOS • ATIVA H",fontSize=22.sp); Spacer(Modifier.weight(1f)); TextButton(onClick={dark=!dark}) { Text("Day / Night") } }
 Row(Modifier.weight(1f).fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
 Card(Modifier.weight(1f).fillMaxHeight()) { Column(Modifier.fillMaxSize().padding(12.dp),horizontalAlignment=Alignment.CenterHorizontally) { Text("-- km/h",fontSize=30.sp); Canvas(Modifier.weight(1f).fillMaxWidth()) { val w=size.width; val h=size.height; drawRoundRect(Color(0xFF171B22),Offset(w*.08f,h*.4f),Size(w*.84f,h*.35f),CornerRadius(16f)); drawRoundRect(Color(0xFF404955),Offset(w*.25f,h*.2f),Size(w*.5f,h*.3f),CornerRadius(12f)); drawCircle(Color.DarkGray,w*.09f,Offset(w*.25f,h*.75f)); drawCircle(Color.DarkGray,w*.09f,Offset(w*.75f,h*.75f)) }; Text("Ativa H • Black"); Text("Preview graphic") } }
 Card(Modifier.weight(1.5f).fillMaxHeight()) { Column(Modifier.fillMaxSize(),verticalArrangement=Arrangement.Center,horizontalAlignment=Alignment.CenterHorizontally) { Text("Navigation",fontSize=24.sp); Button(onClick={open("geo:0,0?q=")}) { Text("Maps") }; OutlinedButton(onClick={open("https://waze.com/ul")}) { Text("Waze") } } }
 Card(Modifier.weight(1f).fillMaxHeight()) { Column(Modifier.fillMaxSize(),verticalArrangement=Arrangement.Center,horizontalAlignment=Alignment.CenterHorizontally) { Text("Music",fontSize=24.sp); Button(onClick={open("spotify:")}) { Text("Spotify") }; OutlinedButton(onClick={open("https://music.youtube.com")}) { Text("YouTube Music") } } }
 }
 Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceEvenly) { TextButton(onClick={open("geo:0,0?q=")}) { Text("Maps") }; TextButton(onClick={open("spotify:")}) { Text("Music") }; TextButton(onClick={try { startActivity(Intent(Intent.ACTION_DIAL)) } catch(e:Exception) { Toast.makeText(this@MainActivity,"Dialer unavailable",Toast.LENGTH_SHORT).show() }}) { Text("Phone") }; TextButton(onClick={finish()}) { Text("Exit") } }
 } } }
 } }
}
