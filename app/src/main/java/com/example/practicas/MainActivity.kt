package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.practicas.ui.theme.PracticasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {

    var ingreso by remember { mutableStateOf("") }
    var textoIsr by remember { mutableStateOf("") }
    var textoNeto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(modifier = Modifier.padding(0.dp, 90.dp, 0.dp, 20.dp)) {
            Image(
                painter = painterResource(id = R.drawable.tax),
                contentDescription = null
            )

            Spacer(modifier = Modifier.padding(10.dp, 10.dp, 10.dp, 0.dp))
            Texto(
                "Pago de\nimpuestos",
                Color.Cyan,
                Color.Red
            )
        }

        Row(modifier = Modifier.padding(70.dp, 40.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = ingreso,
                label = { Text("Ingreso quincenal") },
                onValueChange = { ingreso = it }
            )
        }

        Row(modifier = Modifier.padding(150.dp, 0.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    val ingresoNum = ingreso.toDoubleOrNull() ?: 0.0

                    // Tabla simplificada ISR quincenal 2024
                    data class RangoISR(
                        val limInf: Double,
                        val limSup: Double,
                        val cuotaFija: Double,
                        val porcentaje: Double
                    )

                    val tabla = listOf(
                        RangoISR(0.01, 578.52, 0.0, 1.92),
                        RangoISR(578.53, 4910.18, 11.11, 6.40),
                        RangoISR(4910.19, 8629.20, 288.33, 10.88),
                        RangoISR(8629.21, 10031.07, 692.96, 16.00),
                        RangoISR(10031.08, 12009.94, 917.26, 17.92),
                        RangoISR(12009.95, 24222.31, 1271.87, 21.36),
                        RangoISR(24222.32, 38177.69, 3880.44, 23.52),
                        RangoISR(38177.70, 72887.50, 7162.74, 30.00),
                        RangoISR(72887.51, 97183.33, 17575.69, 32.00),
                        RangoISR(97183.34, 291550.00, 25350.35, 34.00),
                        RangoISR(291550.01, Double.MAX_VALUE, 91435.02, 35.00)
                    )

                    var isrCalculado = 0.0
                    for (r in tabla) {
                        if (ingresoNum in r.limInf..r.limSup) {
                            val excedente = ingresoNum - r.limInf
                            isrCalculado = r.cuotaFija + excedente * (r.porcentaje / 100.0)
                            break
                        }
                    }

                    textoIsr = String.format("%.2f", isrCalculado)
                    textoNeto = String.format("%.2f", ingresoNum - isrCalculado)

                },
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp
                )
            ) {
                Text("Calcular")
            }
        }

        Row(modifier = Modifier.padding(70.dp, 10.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = textoIsr,
                label = { Text("ISR") },
                onValueChange = { textoIsr = it }
            )
        }

        Row(modifier = Modifier.padding(70.dp, 0.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = textoNeto,
                label = { Text("Sueldo neto") },
                onValueChange = { textoNeto = it }
            )
        }
    }
}

@Composable
fun Texto(texto: String, fondo: Color, colorLetra: Color) {
    Text(
        text = texto,
        color = colorLetra,
        fontSize = 35.sp,
        modifier = Modifier
            .background(fondo)
    )
}
