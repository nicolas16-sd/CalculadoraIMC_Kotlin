package com.aulascom.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulascom.calculadoraimc.ui.theme.CalculadoraImcTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraImcTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IMCScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun IMCScreen(modifier: Modifier = Modifier) {

    var altura by remember {
        mutableStateOf("")
    }

    var peso by remember {
        mutableStateOf("")
    }

    var resultado by remember {
        mutableStateOf(0.0)
    }

    fun colorCardImc(resultado: Double): Color{
        return when {
            resultado == 0.0 -> Color(51, 159, 107)
            resultado < 18.5 -> Color(171, 0, 0, 255)
            resultado < 24.9 -> Color(51, 159, 107)
            resultado < 29.9 -> Color(255, 100, 0, 255)
            else -> { Color(171, 0, 0, 255)
            }
        }
    }

    //Coluna da Tela inteira
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .background(color = colorResource(R.color.cor_app))

                //Limitar o tamanho da coluna
                .height(160.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.bmi),
                contentDescription = "Icon IMC",
                modifier = Modifier.size(80.dp)
                    .padding(16.dp)
            )

            Text(
                text = "Calculadora IMC",
                fontSize = 24.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        //Card Formulário
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()
                .offset(y = (-30).dp)
                .height(300.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF9F6F6)
                ),
                elevation = CardDefaults.cardElevation(4.dp),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Seus dados",
                        color = colorResource(R.color.cor_app),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedTextField(
                        value = altura,
                        onValueChange = { altura = it },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = {
                            Text(text = "Altura")
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = colorResource(R.color.cor_app),
                            unfocusedTextColor = colorResource(R.color.cor_app),
                            unfocusedPlaceholderColor = colorResource(R.color.cor_app)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = peso,
                        onValueChange = { peso = it },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        label = {
                            Text(text = "Peso")
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = colorResource(R.color.cor_app),
                            unfocusedTextColor = colorResource(R.color.cor_app),
                            //unfocusedPlaceholderColor = colorResource(R.color.cor_app)
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        modifier = Modifier.width(285.dp)
                            .height(55.dp),
                        onClick = {
                            val alturaDouble = altura.toDouble()
                            val pesoDouble = peso.toDouble()

                            resultado = pesoDouble / (alturaDouble * alturaDouble)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(R.color.cor_app),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(text = "CALCULAR",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            //Card Resultado
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .height(80.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = colorCardImc(resultado)
                        )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        if (resultado < 18.5){
                            Text(text = "${String.format("%.2f", resultado)} Abaixo do peso",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        } else if (resultado < 24.9){
                            Text(text = "${String.format("%.2f", resultado)} Peso ideal",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White)
                        } else if (resultado < 29.9) {
                            Text(text = "${String.format("%.2f", resultado)} Sobrepeso",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White)
                        } else if (resultado < 34.9){
                            Text(text = "${String.format("%.2f", resultado)} Obesidade Grau I",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White)
                        } else if (resultado < 39.9){
                            Text(text = "${String.format("%.2f", resultado)} Obesidade Grau II",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White)
                        } else {
                            Text(text = "${String.format("%.2f", resultado)} Obesidade mórbida",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White)
                        }
                    }
                }
            }
        }
    }
}