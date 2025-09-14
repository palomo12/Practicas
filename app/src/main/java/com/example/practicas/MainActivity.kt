package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicas.ui.theme.PracticasTheme
import net.objecthunter.exp4j.ExpressionBuilder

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


    //para la pantalla
    var entrada by rememberSaveable { mutableStateOf("") }//el num que se ingresara
    var resul by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(0.dp,180.dp,0.dp,0.dp)) {

        /////////////////////////////////////////////////////////
        //PANTALLA
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(color = Color.LightGray)
                .padding(20.dp) //padding los num entrada
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // entrada de arriba mas chicca
                Text(
                    text = entrada,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End,
                    fontSize = 30.sp,
                    maxLines = 2,
                   // overflow = TextOverflow.Ellipsis
                )

                // resultado grande abajo
                Text(
                    text = resul,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End,
                    fontSize = 45.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                   // overflow = TextOverflow.Ellipsis
                )
            }
        }


////////////////////////////////////////////////////////////
        //BOTONES
        Column(modifier = Modifier) {

            Spacer(modifier = Modifier.padding(0.dp, 20.dp, 0.dp, 0.dp))


            //row de otros
            Row(modifier = Modifier.padding(50.dp, 20.dp, 0.dp, 0.dp)) {
                Button(
                    onClick = {
                        entrada = ""
                        resul = ""
                    },
                    colors = ButtonDefaults.buttonColors(Color.Red),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("Borrar")
                }

                //boton para borrar ultimo
                Spacer(modifier = Modifier.padding(65.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {
                        if (entrada.isNotEmpty()) {
                            entrada = entrada.dropLast(1) //va elimimando el ultimo
                        }

                    },
                    colors = ButtonDefaults.buttonColors(Color.Blue),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(
                        "⌫",
                        color = Color.White
                    )
                }



                Spacer(modifier = Modifier.padding(40.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {entrada += "/"},
                    colors = ButtonDefaults.buttonColors(Color.LightGray),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(
                        "/",
                        color = Color.Black
                    )
                }


            }

            Spacer(modifier = Modifier.padding(10.dp))

            //row de 1,2 y 3
            Row(modifier = Modifier.padding(50.dp, 0.dp, 0.dp, 0.dp))
            //REFERENCIA DE SUMA, DESPUES CAMBIAR AL BOTON DE SUMA
            {
                Button(
                    onClick = {
                        entrada += "1"
                    },
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("1")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "2"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("2")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "3"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("3")
                }

                Spacer(modifier = Modifier.padding(45.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {
                        entrada += "*"
                    },
                    colors = ButtonDefaults.buttonColors(Color.LightGray),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,


                        )
                ) {
                    Text(
                        "X",
                        color = Color.Black
                    )


                }

            }

            //row de 4,5 y 6
            Row(modifier = Modifier.padding(50.dp, 20.dp, 0.dp, 0.dp)) {
                Button(
                    onClick = {entrada += "4"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("4")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "5"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("5")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "6"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("6")
                }

                Spacer(modifier = Modifier.padding(45.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {entrada += "-"},
                    colors = ButtonDefaults.buttonColors(Color.LightGray),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(
                        "-",
                        color = Color.Black
                    )
                }
            }

            //row de 7,8 y 9
            Row(modifier = Modifier.padding(50.dp, 20.dp, 0.dp, 0.dp)) {
                Button(
                    onClick = {entrada += "7"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("7")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "8"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("8")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "9"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("9")
                }

                Spacer(modifier = Modifier.padding(45.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {entrada += "+"},
                    colors = ButtonDefaults.buttonColors(Color.LightGray),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(
                        "+",
                        color = Color.Black
                    )
                }

            }


            //row de 0
            Row(modifier = Modifier.padding(50.dp, 20.dp, 0.dp, 0.dp)) {
                Button(
                    onClick = {entrada += "Gracias por usar la mejor calculadora del mundo:)"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(":)")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "0"},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text("0")
                }

                Spacer(modifier = Modifier.padding(10.dp))
                Button(
                    onClick = {entrada += "."},
                    colors = ButtonDefaults.buttonColors(Color.Black),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(".")
                }


                //BOTON DE IGUAL
                //realiza los calculos
                Spacer(modifier = Modifier.padding(45.dp, 0.dp, 0.dp, 0.dp))
                Button(
                    onClick = {
                        try {
                            val expression = ExpressionBuilder(entrada).build()
                            val result = expression.evaluate()
                            resul = result.toString()
                        } catch (e: Exception) {
                            resul = "Error"
                        }

                    },
                    colors = ButtonDefaults.buttonColors(Color.Blue),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 10.dp,
                        pressedElevation = 25.dp,
                        disabledElevation = 0.dp,

                        )
                ) {
                    Text(
                        "=",
                        color = Color.White
                    )
                }

            }


        }

    }
    }

