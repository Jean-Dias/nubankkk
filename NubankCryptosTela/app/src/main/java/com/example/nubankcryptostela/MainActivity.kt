// MainActivity.kt
package com.example.nubankcryptostela

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import androidx.navigation.NavHostController
import com.example.nubankcryptostela.ui.theme.NubankCryptoTheme


/* ----- MODELS ----- */
data class Crypto(
    val id: Int,
    val name: String,
    val symbol: String,
    var price: Double,
    var variation: Double
)

/* Lista simulando backend */
val cryptoList = mutableListOf(
    Crypto(1, "Bitcoin", "BTC", 123456.78, 2.5),
    Crypto(2, "Ethereum", "ETH", 9876.54, -1.2),
    Crypto(3, "Polygon", "MATIC", 5.12, 3.1)
)

/* ----- MAIN ACTIVITY ----- */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NubankCryptoTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "cryptoList") {
                    composable("cryptoList") { CryptoListScreen(navController) }
                    composable(
                        "cryptoDetail/{cryptoId}",
                        arguments = listOf(navArgument("cryptoId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val cryptoId = backStackEntry.arguments?.getInt("cryptoId") ?: 0
                        val crypto = cryptoList.first { it.id == cryptoId }
                        CryptoDetailScreen(navController, crypto)
                    }
                    composable(
                        "buy/{cryptoId}",
                        arguments = listOf(navArgument("cryptoId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val cryptoId = backStackEntry.arguments?.getInt("cryptoId") ?: 0
                        val crypto = cryptoList.first { it.id == cryptoId }
                        TransactionScreen(navController, crypto, true)
                    }
                    composable(
                        "sell/{cryptoId}",
                        arguments = listOf(navArgument("cryptoId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val cryptoId = backStackEntry.arguments?.getInt("cryptoId") ?: 0
                        val crypto = cryptoList.first { it.id == cryptoId }
                        TransactionScreen(navController, crypto, false)
                    }
                }
            }
        }
    }
}

/* ----- COMPOSABLES ----- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CryptoListScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Criptos") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cryptoList) { crypto ->
                CryptoCard(crypto) { navController.navigate("cryptoDetail/${crypto.id}") }
            }
        }
    }
}

@Composable
fun CryptoCard(crypto: Crypto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = crypto.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = crypto.symbol)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = "R$ ${crypto.price}")
                Text(
                    text = "${crypto.variation}%",
                    color = if (crypto.variation >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CryptoDetailScreen(navController: NavHostController, crypto: Crypto) {
    Scaffold(topBar = { TopAppBar(title = { Text(crypto.name) }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(text = "Preço Atual: R$ ${crypto.price}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(
                text = "Variação: ${crypto.variation}%",
                fontSize = 18.sp,
                color = if (crypto.variation >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                ActionButton(text = "Comprar") { navController.navigate("buy/${crypto.id}") }
                ActionButton(text = "Vender") { navController.navigate("sell/${crypto.id}") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(navController: NavHostController, crypto: Crypto, isBuy: Boolean) {
    val context = LocalContext.current
    var amount by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text(if (isBuy) "Comprar ${crypto.name}" else "Vender ${crypto.name}") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TransactionInput("Quantidade em R$", amount) { amount = it }
            ActionButton(text = if (isBuy) "Confirmar Compra" else "Confirmar Venda") {
                Toast.makeText(context, "${if (isBuy) "Compra" else "Venda"} realizada: $amount", Toast.LENGTH_SHORT).show()
                navController.popBackStack()
            }
        }
    }
}

@Composable
fun TransactionInput(label: String, value: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ActionButton(text: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(text)
    }
}

/* ----- PREVIEWS ----- */
@Preview(showBackground = true)
@Composable
fun PreviewCryptoCard() {
    CryptoCard(crypto = Crypto(1, "Bitcoin", "BTC", 123456.78, 2.5), onClick = {})
}

@Preview(showBackground = true)
@Composable
fun PreviewCryptoListScreen() {
    NubankCryptoTheme {
        CryptoListScreen(navController = rememberNavController())
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewCryptoDetailScreen() {
    CryptoDetailScreen(navController = rememberNavController(), crypto = Crypto(1, "Bitcoin", "BTC", 123456.78, 2.5))
}

@Preview(showBackground = true)
@Composable
fun PreviewTransactionScreen() {
    TransactionScreen(navController = rememberNavController(), crypto = Crypto(1, "Bitcoin", "BTC", 123456.78, 2.5), isBuy = true)
}

@Preview(showBackground = true)
@Composable
fun PreviewTransactionInput() {
    TransactionInput(label = "Quantidade em R$", value = "0") {}
}

@Preview(showBackground = true)
@Composable
fun PreviewActionButton() {
    ActionButton(text = "Comprar") {}
}
