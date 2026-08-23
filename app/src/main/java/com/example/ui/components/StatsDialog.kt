package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.MoneyRequest
import com.example.model.OperatorType
import com.example.model.Transaction
import com.example.model.TransactionType
import com.example.model.UserAccount
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBlueDark
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import java.text.NumberFormat
import java.util.Locale

@Composable
fun StatsDialog(
    user: UserAccount,
    transactions: List<Transaction>,
    requests: List<MoneyRequest>,
    onDismiss: () -> Unit
) {
    var selectedPeriod by remember { mutableStateOf("TOUT") }
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    val now = System.currentTimeMillis()
    val dayMillis = 86400000L

    val filteredTransactions = transactions.filter { tx ->
        when (selectedPeriod) {
            "AUJOURD'HUI" -> (now - tx.timestamp) <= dayMillis
            "CETTE SEMAINE" -> (now - tx.timestamp) <= (dayMillis * 7)
            "CE MOIS" -> (now - tx.timestamp) <= (dayMillis * 30)
            else -> true
        }
    }

    val totalSent = filteredTransactions.filter { it.type == TransactionType.SEND || it.type == TransactionType.BILL_PAYMENT }.sumOf { it.amountGnf }
    val totalReceived = filteredTransactions.filter { it.type == TransactionType.RECEIVE || it.type == TransactionType.DEPOSIT }.sumOf { it.amountGnf }
    val totalFees = filteredTransactions.filter { it.type == TransactionType.SEND }.sumOf { it.feeGnf }

    val sendCount = filteredTransactions.count { it.type == TransactionType.SEND || it.type == TransactionType.BILL_PAYMENT }
    val receiveCount = filteredTransactions.count { it.type == TransactionType.RECEIVE || it.type == TransactionType.DEPOSIT }
    val totalTxCount = filteredTransactions.size

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .height(650.dp)
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(24.dp),
                    ambientColor = Color(0x20000000),
                    spotColor = Color(0x30000000)
                ),
            shape = RoundedCornerShape(24.dp),
            color = ProfessionalCardBg
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(ProfessionalContainerBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.QueryStats,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Statistiques Démo",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "Analyse des flux fictifs MOUD AFF",
                                fontSize = 11.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFF1F5F9))
                            .testTag("stats_dialog_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Demo Notice Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFFFFBEB),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "STATISTIQUES DE DÉMONSTRATION — MODE DÉMO — ARGENT FICTIF",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Period Selector
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val periods = listOf("TOUT", "CE MOIS", "CETTE SEMAINE", "AUJOURD'HUI")
                    items(periods) { period ->
                        Surface(
                            onClick = { selectedPeriod = period },
                            shape = RoundedCornerShape(12.dp),
                            color = if (selectedPeriod == period) ProfessionalBlue else Color(0xFFF1F5F9),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (selectedPeriod == period) ProfessionalBlue else ProfessionalBorder
                            )
                        ) {
                            Text(
                                text = period,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (selectedPeriod == period) Color.White else ProfessionalNavyText,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Balance summary card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(6.dp, RoundedCornerShape(18.dp)),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(ProfessionalBlueDark, ProfessionalBlue)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Column {
                            Text(
                                text = "Solde Démo Actuel",
                                fontSize = 12.sp,
                                color = Color(0xFFABC7FF)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = user.formattedBalance,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Financial Cards: Total Sent / Total Received
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMetricCard(
                        title = "Total Sorties",
                        amount = "${formatter.format(totalSent)} GNF",
                        count = "$sendCount opération(s)",
                        icon = Icons.Default.ArrowUpward,
                        iconColor = Color(0xFFDC2626),
                        backgroundColor = Color(0xFFFEF2F2),
                        modifier = Modifier.weight(1f)
                    )

                    StatMetricCard(
                        title = "Total Entrées",
                        amount = "${formatter.format(totalReceived)} GNF",
                        count = "$receiveCount opération(s)",
                        icon = Icons.Default.ArrowDownward,
                        iconColor = Color(0xFF16A34A),
                        backgroundColor = Color(0xFFF0FDF4),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Fees and volume metrics
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMetricCard(
                        title = "Frais Simulés",
                        amount = "${formatter.format(totalFees)} GNF",
                        count = "Tarif démo",
                        icon = Icons.Default.Savings,
                        iconColor = Color(0xFFD97706),
                        backgroundColor = Color(0xFFFFFBEB),
                        modifier = Modifier.weight(1f)
                    )

                    StatMetricCard(
                        title = "Demandes Actives",
                        amount = "${requests.count { it.status.name == "PENDING" }}",
                        count = "${requests.size} totale(s)",
                        icon = Icons.Default.ReceiptLong,
                        iconColor = ProfessionalBlue,
                        backgroundColor = ProfessionalContainerBlue,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Operator Distribution Breakdown
                Text(
                    text = "Répartition par Opérateur en Guinée",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText
                )

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OperatorProgressRow(
                            operatorName = "MOUD Direct",
                            count = filteredTransactions.count { it.operator == OperatorType.MOUD_DIRECT },
                            total = totalTxCount,
                            color = ProfessionalBlue
                        )

                        OperatorProgressRow(
                            operatorName = "Orange Money Guinée",
                            count = filteredTransactions.count { it.operator == OperatorType.ORANGE_MONEY },
                            total = totalTxCount,
                            color = Color(0xFFEA580C)
                        )

                        OperatorProgressRow(
                            operatorName = "MTN Mobile Money",
                            count = filteredTransactions.count { it.operator == OperatorType.MTN_MOMO },
                            total = totalTxCount,
                            color = Color(0xFFCA8A04)
                        )

                        OperatorProgressRow(
                            operatorName = "Moov Money Guinée",
                            count = filteredTransactions.count { it.operator == OperatorType.MOOV_MONEY },
                            total = totalTxCount,
                            color = Color(0xFF0284C7)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMetricCard(
    title: String,
    amount: String,
    count: String,
    icon: ImageVector,
    iconColor: Color,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = title, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = ProfessionalSubtleText)
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(backgroundColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(14.dp))
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = amount,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = ProfessionalNavyText,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = count,
                fontSize = 10.sp,
                color = ProfessionalSubtleText
            )
        }
    }
}

@Composable
private fun OperatorProgressRow(
    operatorName: String,
    count: Int,
    total: Int,
    color: Color
) {
    val fraction = if (total > 0) count.toFloat() / total.toFloat() else 0f
    val percentage = (fraction * 100).toInt()

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = operatorName, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = ProfessionalNavyText)
            Text(text = "$count tx ($percentage%)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = color)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = color,
            trackColor = Color(0xFFF1F5F9)
        )
    }
}
