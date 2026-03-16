package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadora.ui.theme.CalculadoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    CalculadoraPrincipal(Modifier.padding(padding))
                }
            }
        }
    }
}

@Composable
fun CalculadoraPrincipal(modifier: Modifier = Modifier) {
    // Variáveis para guardar os números e a operação
    var visor by remember { mutableStateOf("0") }
    var primeiroNumero by remember { mutableStateOf<Double?>(null) }
    var operacao by remember { mutableStateOf<String?>(null) }
    var novoInput by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF212121)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Visor da Calculadora
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Black),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = visor,
                color = Color.White,
                fontSize = 64.sp,
                modifier = Modifier.padding(24.dp),
                textAlign = TextAlign.End
            )
        }

        // Grade de Botões
        Column(
            modifier = Modifier
                .weight(2.5f)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val botoes = listOf(
                listOf("7", "8", "9", "/"),
                listOf("4", "5", "6", "*"),
                listOf("1", "2", "3", "-"),
                listOf("C", "0", "=", "+")
            )

            for (linha in botoes) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (simbolo in linha) {
                        BotaoCalculadora(
                            texto = simbolo,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                when (simbolo) {
                                    "C" -> {
                                        visor = "0"
                                        primeiroNumero = null
                                        operacao = null
                                        novoInput = true
                                    }
                                    "=", "+", "-", "*", "/" -> {
                                        val numeroAtual = visor.toDoubleOrNull()
                                        if (simbolo == "=") {
                                            if (primeiroNumero != null && numeroAtual != null && operacao != null) {
                                                val resultado = when (operacao) {
                                                    "+" -> primeiroNumero!! + numeroAtual
                                                    "-" -> primeiroNumero!! - numeroAtual
                                                    "*" -> primeiroNumero!! * numeroAtual
                                                    "/" -> if (numeroAtual != 0.0) primeiroNumero!! / numeroAtual else Double.NaN
                                                    else -> 0.0
                                                }
                                                visor = if (resultado % 1 == 0.0) resultado.toInt().toString() else resultado.toString()
                                                primeiroNumero = null
                                                operacao = null
                                                novoInput = true
                                            }
                                        } else {
                                            primeiroNumero = numeroAtual
                                            operacao = simbolo
                                            novoInput = true
                                        }
                                    }
                                    else -> { // Números
                                        if (novoInput || visor == "0") {
                                            visor = simbolo
                                            novoInput = false
                                        } else {
                                            visor += simbolo
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BotaoCalculadora(texto: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        modifier = modifier.fillMaxHeight(),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF000080)) // Azul Marinho
    ) {
        Text(text = texto, fontSize = 28.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculadora() {
    CalculadoraTheme {
        CalculadoraPrincipal()
    }
}
