package com.example.ejercicio13_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ejercicio13_2.ui.theme.Ejercicio13_2Theme
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio13_2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SensoresScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun SensoresScreen(modifier: Modifier = Modifier) {
    val contexto = LocalContext.current
    val sensores = remember {
        val manager = contexto.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        manager.getSensorList(Sensor.TYPE_ALL)
    }

    Column(modifier.padding(16.dp)) {
        Text("Sensores disponibles: ${sensores.size}", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(sensores, key = { it.name + it.vendor + it.type }) { s ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(s.name, style = MaterialTheme.typography.titleSmall)
                        Text("Fabricante: ${s.vendor}")
                        Text("Tipo: ${s.stringType}")
                        Text("Rango máximo: ${s.maximumRange}  ·  Resolución: ${s.resolution}")
                        Text("Consumo: ${s.power} mA")
                    }
                }
            }
        }
    }
}