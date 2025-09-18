package com.example.nubank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("cdb") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF7B1FA2))
            ) {
                when (currentScreen) {
                    "cdb" -> CdbScreen(
                        onNavigateToPoupanca = { currentScreen = "poupanca" }
                    )
                    "poupanca" -> PoupancaScreen(
                        onNavigateToCdb = { currentScreen = "cdb" }
                    )
                }
            }
        }
    }
}

// --- Tela de Investimentos em CDB ---

@Composable
fun CdbScreen(onNavigateToPoupanca: () -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Investir em CDB",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Encontre opções com a maior rentabilidade e segurança.",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        InvestimentoCard(
            title = "CDB DI",
            subtitle = "Rende mais que a poupança!",
            details = "100% do CDI • Liquidez diária",
            buttonText = "Investir agora"
        )
        Spacer(modifier = Modifier.height(16.dp))
        InvestimentoCard(
            title = "CDB Prefixado",
            subtitle = "Rendimento fixo até o vencimento.",
            details = "12% ao ano • Vencimento em 2026",
            buttonText = "Ver detalhes"
        )
        Spacer(modifier = Modifier.height(16.dp))
        InvestimentoCard(
            title = "CDB IPCA+",
            subtitle = "Rende de acordo com a inflação.",
            details = "IPCA + 5,5% ao ano",
            buttonText = "Ver detalhes"
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateToPoupanca,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8A05BE)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Ir para Poupança", color = Color.White)
        }
    }
}

// --- Tela de Investimentos em Poupança ---

@Composable
fun PoupancaScreen(onNavigateToCdb: () -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Sua Poupança",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Simples de usar, rende 70% da Selic.",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        InvestimentoCard(
            title = "Poupança Nu",
            subtitle = "Seu dinheiro seguro e rendendo.",
            details = "Rendimento mensal • Protegido pelo FGC",
            buttonText = "Depositar"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Opções e Simulações",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )

        OpcaoItem(text = "Calcular rendimento")
        OpcaoItem(text = "Ver histórico de rendimentos")
        OpcaoItem(text = "Perguntas frequentes")

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateToCdb,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8A05BE)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Ir para CDB", color = Color.White)
        }
    }
}

// --- Componentes Reutilizáveis ---

@Composable
fun InvestimentoCard(title: String, subtitle: String, details: String, buttonText: String) {
    ElevatedCard(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(details, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* Ação do botão */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8A05BE)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(buttonText, color = Color.White, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun OpcaoItem(text: String) {
    ElevatedCard(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text, color = Color.White, fontSize = 16.sp)
            // Ícone opcional, se precisar
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AppPreview() {
    AppNavigation()
}