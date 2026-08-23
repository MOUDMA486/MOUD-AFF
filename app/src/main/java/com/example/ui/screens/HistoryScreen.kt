package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.OperatorType
import com.example.model.Transaction
import com.example.model.TransactionType
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HistoryScreen(
    transactions: List<Transaction>,
    selectedFilter: String,
    onFilterChanged: (String) -> Unit,
    onSelectTransaction: (Transaction) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedPeriod by remember { mutableStateOf("TOUT") }
    var selectedOperatorFilter by remember { mutableStateOf("TOUS OPÉRATEURS") }

    val filterTabs = listOf("TOUT", "ENVOIS", "RÉCEPTIONS", "RECHARGES", "FACTURES")
    val periodTabs = listOf("TOUTE PÉRIODE", "AUJOURD'HUI", "CE MOIS")
    val operatorTabs = listOf("TOUS OPÉRATEURS", "MOUD DIRECT", "ORANGE", "MTN", "MOOV")

    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    val filteredTransactions = transactions.filter { tx ->
        val matchesType = when (selectedFilter) {
            "ENVOIS" -> tx.type == TransactionType.SEND
            "RÉCEPTIONS" -> tx.type == TransactionType.RECEIVE
            "RECHARGES" -> tx.type == TransactionType.DEPOSIT
            "FACTURES" -> tx.type == TransactionType.BILL_PAYMENT
            else -> true
        }

        val matchesOperator = when (selectedOperatorFilter) {
            "MOUD DIRECT" -> tx.operator == OperatorType.MOUD_DIRECT
            "ORANGE" -> tx.operator == OperatorType.ORANGE_MONEY
            "MTN" -> tx.operator == OperatorType.MTN_MOMO
            "MOOV" -> tx.operator == OperatorType.MOOV_MONEY
            else -> true
        }

        val matchesSearch = if (searchQuery.isBlank()) true else {
            val q = searchQuery.trim().lowercase()
            tx.recipientName.lowercase().contains(q) ||
                    tx.senderName.lowercase().contains(q) ||
                    tx.recipientPhone.contains(q) ||
                    tx.referenceCode.lowercase().contains(q) ||
                    tx.note.lowercase().contains(q)
        }

        matchesType && matchesOperator && matchesSearch
    }

    val totalVolumeGnf = filteredTransactions.sumOf { it.amountGnf }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(18.dp))

        // Title Header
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
                        imageVector = Icons.Default.History,
                        contentDescription = null,
                        tint = ProfessionalBlue,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Historique & Reçus",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfessionalNavyText
                    )
                    Text(
                        text = "${filteredTransactions.size} opération(s) trouvée(s)",
                        fontSize = 11.sp,
                        color = ProfessionalSubtleText
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFFEF3C7),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A))
            ) {
                Text(
                    text = "MODE DÉMO",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFB45309),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("history_search_input"),
            placeholder = { Text("Rechercher par nom, numéro, référence ou motif...", fontSize = 12.sp, color = ProfessionalSubtleText) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = ProfessionalBlue,
                    modifier = Modifier.size(18.dp)
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Effacer recherche",
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfessionalBlue,
                unfocusedBorderColor = ProfessionalBorder,
                focusedTextColor = ProfessionalNavyText,
                unfocusedTextColor = ProfessionalNavyText,
                focusedContainerColor = ProfessionalCardBg,
                unfocusedContainerColor = ProfessionalCardBg
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Type Filter Tabs
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(filterTabs) { tab ->
                val isSelected = tab == selectedFilter
                Surface(
                    onClick = { onFilterChanged(tab) },
                    shape = RoundedCornerShape(16.dp),
                    color = if (isSelected) ProfessionalBlue else ProfessionalCardBg,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) ProfessionalBlue else ProfessionalBorder
                    ),
                    modifier = Modifier.testTag("filter_tab_$tab")
                ) {
                    Text(
                        text = tab,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else ProfessionalSubtleText,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Operator Filter chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(operatorTabs) { opTab ->
                val isSelected = opTab == selectedOperatorFilter
                Surface(
                    onClick = { selectedOperatorFilter = opTab },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) ProfessionalContainerBlue else Color.Transparent,
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) ProfessionalBlue else ProfessionalBorder.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = opTab,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) ProfessionalBlue else ProfessionalSubtleText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Volume summary banner
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = ProfessionalContainerBlue,
            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Volume filtré :",
                    fontSize = 11.sp,
                    color = ProfessionalBodyText,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${formatter.format(totalVolumeGnf)} GNF",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Transactions List
        if (filteredTransactions.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = ProfessionalCardBg,
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                    modifier = Modifier.padding(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = ProfessionalSubtleText.copy(alpha = 0.5f),
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Aucune transaction correspondante.",
                            color = ProfessionalNavyText,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Modifiez vos filtres ou effectuez un nouveau transfert simulé.",
                            color = ProfessionalSubtleText,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = {
                                searchQuery = ""
                                onFilterChanged("TOUT")
                                selectedOperatorFilter = "TOUS OPÉRATEURS"
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBlue),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ProfessionalBlue)
                        ) {
                            Text("Réinitialiser les filtres", fontSize = 11.sp)
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredTransactions) { tx ->
                    TransactionItemCard(
                        transaction = tx,
                        onClick = { onSelectTransaction(tx) }
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
