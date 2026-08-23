package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.CryptoAssetBalance
import com.example.model.CryptoCurrency
import com.example.model.CryptoTransaction
import com.example.model.CryptoTxType
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CryptoHubDialog(
    userBalanceGnf: Long,
    cryptoBalances: List<CryptoAssetBalance>,
    cryptoTransactions: List<CryptoTransaction>,
    onDismiss: () -> Unit,
    onBuyCrypto: (crypto: CryptoCurrency, gnfAmount: Long, pin: String) -> Boolean,
    onSellCrypto: (crypto: CryptoCurrency, cryptoAmount: Double, pin: String) -> Boolean,
    onSendCrypto: (crypto: CryptoCurrency, cryptoAmount: Double, targetAddress: String, network: String, pin: String) -> Boolean,
    onReceiveSimulated: (crypto: CryptoCurrency, cryptoAmount: Double) -> Boolean
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Portefeuille", "Achat / Vente", "Envoyer", "Recevoir", "Historique")
    val clipboardManager = LocalClipboardManager.current
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    val totalEstimatedGnf = cryptoBalances.sumOf { it.estimatedGnfValue }

    BackHandler {
        onDismiss()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 12.dp)
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x14000000),
                    spotColor = Color(0x20000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF7931A).copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CurrencyBitcoin,
                                contentDescription = null,
                                tint = Color(0xFFF7931A),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Portefeuille Crypto",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color(0xFFFEF3C7)
                                ) {
                                    Text(
                                        text = "DÉMO",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFFB45309),
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text(
                                text = "Simulation BTC, ETH, USDT, BNB, SOL",
                                fontSize = 12.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(ProfessionalSurfaceVariant)
                            .testTag("close_crypto_hub_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Balance summary card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "VALEUR TOTALE ESTIMÉE",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF94A3B8),
                                letterSpacing = 1.sp
                            )
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0x3338BDF8)
                            ) {
                                Text(
                                    text = "5 ACTIFS",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF38BDF8),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "${formatter.format(totalEstimatedGnf)} GNF",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Solde GNF disponible : ${formatter.format(userBalanceGnf)} GNF",
                            fontSize = 12.sp,
                            color = Color(0xFFCBD5E1)
                        )
                    }
                }

                // Navigation Tabs
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    edgePadding = 0.dp,
                    containerColor = ProfessionalCardBg,
                    divider = { HorizontalDivider(color = ProfessionalBorder) }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = {
                                Text(
                                    text = title,
                                    fontSize = 12.sp,
                                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedTab == index) ProfessionalBlue else ProfessionalSubtleText
                                )
                            }
                        )
                    }
                }

                // Tab Content
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .height(380.dp)
                ) {
                    when (selectedTab) {
                        0 -> CryptoAssetsListView(
                            balances = cryptoBalances,
                            onActionSelected = { tabIndex -> selectedTab = tabIndex }
                        )
                        1 -> CryptoSwapView(
                            userBalanceGnf = userBalanceGnf,
                            balances = cryptoBalances,
                            onBuyCrypto = onBuyCrypto,
                            onSellCrypto = onSellCrypto
                        )
                        2 -> CryptoSendView(
                            balances = cryptoBalances,
                            onSendCrypto = onSendCrypto
                        )
                        3 -> CryptoReceiveView(
                            balances = cryptoBalances,
                            onReceiveSimulated = onReceiveSimulated
                        )
                        4 -> CryptoHistoryView(
                            transactions = cryptoTransactions
                        )
                    }
                }

                // Disclaimer banner
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFEF3C7).copy(alpha = 0.6f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A))
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = Color(0xFFB45309),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Mode démo : aucune interaction blockchain réelle. Taux et soldes simulés.",
                            fontSize = 11.sp,
                            color = Color(0xFF92400E)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CryptoAssetsListView(
    balances: List<CryptoAssetBalance>,
    onActionSelected: (Int) -> Unit
) {
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(balances) { asset ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, ProfessionalBorder, RoundedCornerShape(14.dp)),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(asset.crypto.iconColorHex).copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = asset.crypto.symbol.take(1),
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp,
                                color = Color(asset.crypto.iconColorHex)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Text(
                                text = asset.crypto.fullName,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "1 ${asset.crypto.symbol} ≈ ${formatter.format(asset.crypto.exchangeRateGnf.toLong())} GNF",
                                fontSize = 11.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "${asset.formattedBalance} ${asset.crypto.symbol}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText
                        )
                        Text(
                            text = asset.formattedGnfValue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = ProfessionalBlue
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { onActionSelected(1) }, // Go to Swap
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                ) {
                    Icon(imageVector = Icons.Default.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Acheter / Vendre", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { onActionSelected(2) }, // Go to Send
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Envoyer / Recevoir", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun CryptoSwapView(
    userBalanceGnf: Long,
    balances: List<CryptoAssetBalance>,
    onBuyCrypto: (crypto: CryptoCurrency, gnfAmount: Long, pin: String) -> Boolean,
    onSellCrypto: (crypto: CryptoCurrency, cryptoAmount: Double, pin: String) -> Boolean
) {
    var mode by remember { mutableStateOf("BUY") } // BUY or SELL
    var selectedCrypto by remember { mutableStateOf(CryptoCurrency.USDT) }
    var gnfAmountText by remember { mutableStateOf("100000") }
    var cryptoAmountText by remember { mutableStateOf("10.0") }
    var pin by remember { mutableStateOf("") }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var isSuccess by remember { mutableStateOf(false) }

    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
    val currentAssetBalance = balances.firstOrNull { it.crypto == selectedCrypto }?.balance ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Mode Selector: Buy vs Sell
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ProfessionalSurfaceVariant, RoundedCornerShape(12.dp))
                .padding(4.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clickable { mode = "BUY"; feedbackMessage = null },
                shape = RoundedCornerShape(10.dp),
                color = if (mode == "BUY") ProfessionalBlue else Color.Transparent
            ) {
                Text(
                    text = "Acheter avec GNF",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (mode == "BUY") Color.White else ProfessionalNavyText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clickable { mode = "SELL"; feedbackMessage = null },
                shape = RoundedCornerShape(10.dp),
                color = if (mode == "SELL") Color(0xFFD97706) else Color.Transparent
            ) {
                Text(
                    text = "Vendre vers GNF",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (mode == "SELL") Color.White else ProfessionalNavyText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }

        // Crypto Selector
        Text(text = "Sélectionnez l'actif :", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CryptoCurrency.values().forEach { crypto ->
                val isSelected = selectedCrypto == crypto
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedCrypto = crypto; feedbackMessage = null },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) Color(crypto.iconColorHex).copy(alpha = 0.15f) else ProfessionalSurfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) Color(crypto.iconColorHex) else Color.Transparent
                    )
                ) {
                    Text(
                        text = crypto.symbol,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color(crypto.iconColorHex) else ProfessionalBodyText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }

        // Rate information
        Text(
            text = "Cours simulé : 1 ${selectedCrypto.symbol} = ${formatter.format(selectedCrypto.exchangeRateGnf.toLong())} GNF (Réseau ${selectedCrypto.network})",
            fontSize = 11.sp,
            color = ProfessionalSubtleText
        )

        if (mode == "BUY") {
            val gnfVal = gnfAmountText.toLongOrNull() ?: 0L
            val calculatedCrypto = if (gnfVal > 0) gnfVal.toDouble() / selectedCrypto.exchangeRateGnf else 0.0

            OutlinedTextField(
                value = gnfAmountText,
                onValueChange = { gnfAmountText = it },
                label = { Text("Montant en GNF à convertir") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                trailingIcon = { Text("GNF", fontWeight = FontWeight.Bold, color = ProfessionalSubtleText, modifier = Modifier.padding(end = 12.dp)) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ProfessionalBlue,
                    unfocusedBorderColor = ProfessionalBorder
                )
            )

            Text(
                text = "Vous recevrez environ : ${String.format(Locale.US, "%.4f", calculatedCrypto)} ${selectedCrypto.symbol}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = ProfessionalBlue
            )
        } else {
            val cryptoVal = cryptoAmountText.toDoubleOrNull() ?: 0.0
            val calculatedGnf = (cryptoVal * selectedCrypto.exchangeRateGnf).toLong()

            OutlinedTextField(
                value = cryptoAmountText,
                onValueChange = { cryptoAmountText = it },
                label = { Text("Quantité de ${selectedCrypto.symbol} à vendre") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                trailingIcon = { Text(selectedCrypto.symbol, fontWeight = FontWeight.Bold, color = ProfessionalSubtleText, modifier = Modifier.padding(end = 12.dp)) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD97706),
                    unfocusedBorderColor = ProfessionalBorder
                )
            )

            Text(
                text = "Solde dispo : ${String.format(Locale.US, "%.4f", currentAssetBalance)} ${selectedCrypto.symbol} | Vous recevrez : ${formatter.format(calculatedGnf)} GNF",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD97706)
            )
        }

        // PIN Input
        OutlinedTextField(
            value = pin,
            onValueChange = { if (it.length <= 4) pin = it },
            label = { Text("Code PIN secret (ex: 1234)") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalSubtleText) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfessionalBlue,
                unfocusedBorderColor = ProfessionalBorder
            )
        )

        if (feedbackMessage != null) {
            Text(
                text = feedbackMessage ?: "",
                fontSize = 12.sp,
                color = if (isSuccess) Color(0xFF15803D) else Color(0xFFDC2626),
                fontWeight = FontWeight.SemiBold
            )
        }

        Button(
            onClick = {
                if (mode == "BUY") {
                    val gnfVal = gnfAmountText.toLongOrNull() ?: 0L
                    val success = onBuyCrypto(selectedCrypto, gnfVal, pin)
                    if (success) {
                        isSuccess = true
                        feedbackMessage = "Achat simulé réussi !"
                        pin = ""
                    } else {
                        isSuccess = false
                        feedbackMessage = "Échec de l'achat (vérifiez votre solde GNF et votre code PIN)."
                    }
                } else {
                    val cryptoVal = cryptoAmountText.toDoubleOrNull() ?: 0.0
                    val success = onSellCrypto(selectedCrypto, cryptoVal, pin)
                    if (success) {
                        isSuccess = true
                        feedbackMessage = "Vente simulée réussie !"
                        pin = ""
                    } else {
                        isSuccess = false
                        feedbackMessage = "Échec de la vente (vérifiez votre solde ${selectedCrypto.symbol} et votre code PIN)."
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (mode == "BUY") ProfessionalBlue else Color(0xFFD97706)
            )
        ) {
            Text(
                text = if (mode == "BUY") "Confirmer l'achat (Simulation)" else "Confirmer la vente (Simulation)",
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun CryptoSendView(
    balances: List<CryptoAssetBalance>,
    onSendCrypto: (crypto: CryptoCurrency, cryptoAmount: Double, targetAddress: String, network: String, pin: String) -> Boolean
) {
    var selectedCrypto by remember { mutableStateOf(CryptoCurrency.USDT) }
    var targetAddress by remember { mutableStateOf("") }
    var cryptoAmountText by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var isSuccess by remember { mutableStateOf(false) }

    val currentAssetBalance = balances.firstOrNull { it.crypto == selectedCrypto }?.balance ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Sélectionnez l'actif à envoyer :", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CryptoCurrency.values().forEach { crypto ->
                val isSelected = selectedCrypto == crypto
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedCrypto = crypto; feedbackMessage = null },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) Color(crypto.iconColorHex).copy(alpha = 0.15f) else ProfessionalSurfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) Color(crypto.iconColorHex) else Color.Transparent
                    )
                ) {
                    Text(
                        text = crypto.symbol,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color(crypto.iconColorHex) else ProfessionalBodyText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }

        Text(
            text = "Solde disponible : ${String.format(Locale.US, "%.4f", currentAssetBalance)} ${selectedCrypto.symbol} (${selectedCrypto.network})",
            fontSize = 12.sp,
            color = ProfessionalBlue,
            fontWeight = FontWeight.SemiBold
        )

        OutlinedTextField(
            value = targetAddress,
            onValueChange = { targetAddress = it },
            label = { Text("Adresse destinataire (${selectedCrypto.network})") },
            placeholder = { Text("ex: 0x... ou bc1... ou TYk...") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfessionalBlue,
                unfocusedBorderColor = ProfessionalBorder
            )
        )

        OutlinedTextField(
            value = cryptoAmountText,
            onValueChange = { cryptoAmountText = it },
            label = { Text("Montant (${selectedCrypto.symbol})") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            trailingIcon = {
                Text(
                    text = "MAX",
                    color = ProfessionalBlue,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .clickable { cryptoAmountText = String.format(Locale.US, "%.4f", currentAssetBalance) }
                        .padding(end = 12.dp)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfessionalBlue,
                unfocusedBorderColor = ProfessionalBorder
            )
        )

        OutlinedTextField(
            value = pin,
            onValueChange = { if (it.length <= 4) pin = it },
            label = { Text("Code PIN secret") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalSubtleText) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfessionalBlue,
                unfocusedBorderColor = ProfessionalBorder
            )
        )

        if (feedbackMessage != null) {
            Text(
                text = feedbackMessage ?: "",
                fontSize = 12.sp,
                color = if (isSuccess) Color(0xFF15803D) else Color(0xFFDC2626),
                fontWeight = FontWeight.SemiBold
            )
        }

        Button(
            onClick = {
                val amount = cryptoAmountText.toDoubleOrNull() ?: 0.0
                val success = onSendCrypto(selectedCrypto, amount, targetAddress, selectedCrypto.network, pin)
                if (success) {
                    isSuccess = true
                    feedbackMessage = "Envoi fictif de ${selectedCrypto.symbol} validé !"
                    targetAddress = ""
                    cryptoAmountText = ""
                    pin = ""
                } else {
                    isSuccess = false
                    feedbackMessage = "Échec du transfert (vérifiez l'adresse, le solde et le PIN)."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
        ) {
            Icon(imageVector = Icons.Default.Send, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Envoyer ${selectedCrypto.symbol} (Simulation)", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CryptoReceiveView(
    balances: List<CryptoAssetBalance>,
    onReceiveSimulated: (crypto: CryptoCurrency, cryptoAmount: Double) -> Boolean
) {
    var selectedCrypto by remember { mutableStateOf(CryptoCurrency.BTC) }
    val clipboardManager = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    var testDepositFeedback by remember { mutableStateOf<String?>(null) }

    val currentAsset = balances.firstOrNull { it.crypto == selectedCrypto }
    val address = currentAsset?.depositAddress ?: "bc1q9v8huxg8z7y8z9w9l0n7a4d6k3p5x2q1m4gn"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CryptoCurrency.values().forEach { crypto ->
                val isSelected = selectedCrypto == crypto
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedCrypto = crypto; copied = false; testDepositFeedback = null },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) Color(crypto.iconColorHex).copy(alpha = 0.15f) else ProfessionalSurfaceVariant,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) Color(crypto.iconColorHex) else Color.Transparent
                    )
                ) {
                    Text(
                        text = crypto.symbol,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color(crypto.iconColorHex) else ProfessionalBodyText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }

        // Mock QR Code Box
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
            modifier = Modifier.padding(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Generates a mock matrix QR pattern
                Box(
                    modifier = Modifier
                        .size(130.dp)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        repeat(10) { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                repeat(10) { col ->
                                    val isFilled = ((row * 7 + col * 13 + selectedCrypto.ordinal * 17) % 3) != 0
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(RoundedCornerShape(1.dp))
                                            .background(if (isFilled) Color(0xFF0F172A) else Color.White)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Réseau : ${selectedCrypto.network}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64748B)
                )
            }
        }

        // Address copy box
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalSurfaceVariant),
            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = address,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    color = ProfessionalNavyText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        clipboardManager.setText(AnnotatedString(address))
                        copied = true
                    },
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = if (copied) Icons.Default.Check else Icons.Default.ContentCopy,
                        contentDescription = "Copier",
                        tint = if (copied) Color(0xFF15803D) else ProfessionalBlue,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        if (testDepositFeedback != null) {
            Text(
                text = testDepositFeedback ?: "",
                fontSize = 12.sp,
                color = Color(0xFF15803D),
                fontWeight = FontWeight.Bold
            )
        }

        // Test deposit button for easy simulation
        OutlinedButton(
            onClick = {
                val testAmount = when (selectedCrypto) {
                    CryptoCurrency.BTC -> 0.01
                    CryptoCurrency.ETH -> 0.15
                    CryptoCurrency.USDT -> 100.0
                    CryptoCurrency.BNB -> 0.5
                    CryptoCurrency.SOL -> 2.0
                }
                val success = onReceiveSimulated(selectedCrypto, testAmount)
                if (success) {
                    testDepositFeedback = "Dépôt simulé de $testAmount ${selectedCrypto.symbol} reçu !"
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(imageVector = Icons.Default.ArrowDownward, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Simuler une réception test (+)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CryptoHistoryView(
    transactions: List<CryptoTransaction>
) {
    if (transactions.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(30.dp))
            Icon(imageVector = Icons.Default.History, contentDescription = null, tint = ProfessionalSubtleText, modifier = Modifier.size(40.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text("Aucune transaction crypto", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
            Text("Vos opérations d'achat, vente et transfert crypto s'afficheront ici.", fontSize = 12.sp, color = ProfessionalSubtleText, textAlign = TextAlign.Center)
        }
    } else {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(transactions) { tx ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val (icon, bg, color) = when (tx.type) {
                                CryptoTxType.BUY, CryptoTxType.RECEIVE -> Triple(Icons.Default.ArrowDownward, Color(0xFFDCFCE7), Color(0xFF15803D))
                                CryptoTxType.SELL, CryptoTxType.SEND -> Triple(Icons.Default.ArrowUpward, Color(0xFFFEE2E2), Color(0xFFDC2626))
                            }
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(bg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Column {
                                Text(
                                    text = tx.type.label,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                                Text(
                                    text = "${tx.formattedDate} • ${tx.destinationOrSender.take(18)}...",
                                    fontSize = 11.sp,
                                    color = ProfessionalSubtleText
                                )
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = tx.formattedCryptoAmount,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (tx.type == CryptoTxType.BUY || tx.type == CryptoTxType.RECEIVE) Color(0xFF15803D) else Color(0xFFDC2626)
                            )
                            Text(
                                text = "≈ ${tx.formattedGnf}",
                                fontSize = 11.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }
                }
            }
        }
    }
}
