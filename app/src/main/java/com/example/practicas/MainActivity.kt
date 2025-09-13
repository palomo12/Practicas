package com.example.practicas

import android.R
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
                )
                {
                    Nombre();
                }
            }
        }
    }
}

@Composable
fun Nombre(){
    var Resultado by remember { mutableStateOf("") }
    val context = LocalContext.current //para usar el textfield y boton
    var valorA by remember { mutableStateOf("") }
    var valorB by remember { mutableStateOf("") }



    Column(modifier = Modifier){

        Spacer(modifier = Modifier.padding(0.dp,450.dp,0.dp,0.dp))

        //row de 1,2 y 3
        Row(modifier = Modifier.padding(40.dp, 0.dp, 0.dp, 0.dp))
        //REFERENCIA DE SUMA, DESPUES CAMBIAR AL BOTON DE SUMA
        {
            Button(onClick = {
                val a = valorA.toInt()
                val b = valorB.toInt()
                val c = a+b
                Resultado = c.toString()
            },
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("1")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("2")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("3")
            }

            Spacer(modifier = Modifier.padding(45.dp,0.dp,0.dp,0.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.LightGray),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,


                    )) {
                Text("+")

            }

            }

        //row de 4,5 y 6
        Row(modifier = Modifier.padding(40.dp, 20.dp, 0.dp, 0.dp)){
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("4")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("5")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("6")
            }
        }

        //row de 7,8 y 9
        Row(modifier = Modifier.padding(40.dp, 20.dp, 0.dp, 0.dp)){
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("7")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("8")
            }

            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("9")
            }


        }


        //row de 0
        Row(modifier = Modifier.padding(120.dp, 20.dp, 0.dp, 0.dp)){
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(Color.Black),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 10.dp,
                    pressedElevation = 25.dp,
                    disabledElevation = 0.dp,

                    )) {
                Text("0")
            }
        }




    }







    }

