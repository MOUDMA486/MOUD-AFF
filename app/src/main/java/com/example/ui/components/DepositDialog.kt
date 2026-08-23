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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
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
fun DepositDialog(
    onDismiss: () -> Unit,
    onConfirmDeposit: (amountGnf: Long, source: String) -> Unit
) {
    val amounts = listOf(100000L, 250000L, 500000L, 1000000L, 2000000L, 5000000L)
    var selectedAmount by remember { mutableStateOf(500000L) }
    var selectedSource by remember { mutableStateOf("Recharge Orange Money (Démo)") }

    val sources = listOf(
        "Recharge Orange Money (Démo)",
        "Recharge MTN MoMo (Démo)",
        "Recharge Moov Money (Démo)",
        "Virement Bancaire (Démo)",
        "Recharge Carte Bancaire (Démo)",
        "Dépôt Agence Conakry (Démo)"
    )

    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .padding(vertical = 16.dp)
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
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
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
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFEF3C7)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddCard,
                                contentDescription = null,
                                tint = Color(0xFFD97706),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Recharger le compte",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "Ajoutez des fonds de test (GNF)",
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
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Amount Selection Grid
                Text(
                    text = "Choisissez le montant à recharger :",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ProfessionalNavyText
                )

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (i in amounts.indices step 2) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val a1 = amounts[i]
                            Surface(
                                onClick = { selectedAmount = a1 },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selectedAmount == a1) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (selectedAmount == a1) ProfessionalBlue else ProfessionalBorder
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${formatter.format(a1)} GNF",
                                    color = if (selectedAmount == a1) ProfessionalBlue else ProfessionalNavyText,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp)
                                )
                            }

                            if (i + 1 < amounts.size) {
                                val a2 = amounts[i + 1]
                                Surface(
                                    onClick = { selectedAmount = a2 },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (selectedAmount == a2) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (selectedAmount == a2) ProfessionalBlue else ProfessionalBorder
                                    ),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "${formatter.format(a2)} GNF",
                                        color = if (selectedAmount == a2) ProfessionalBlue else ProfessionalNavyText,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Source selector
                Text(
                    text = "Mode de paiement démo :",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ProfessionalNavyText
                )

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    sources.forEach { source ->
                        Surface(
                            onClick = { selectedSource = source },
                            shape = RoundedCornerShape(10.dp),
                            color = if (selectedSource == source) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (selectedSource == source) ProfessionalBlue else ProfessionalBorder
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = source,
                                color = if (selectedSource == source) ProfessionalBlue else ProfessionalBodyText,
                                fontSize = 12.sp,
                                fontWeight = if (selectedSource == source) FontWeight.Bold else FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                            )
                        }
                    }
                }

                // Prototype info notice with DEMO badge
                Surface(
                    color = Color(0xFFFFFBEB),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = Color(0xFFD97706),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "MODE DÉMO — ARGENT FICTIF",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFB45309)
                            )
                        }
                        Text(
                            text = "Simulation prototype : Aucun prélèvement bancaire ou carte réelle.",
                            fontSize = 11.sp,
                            color = Color(0xFF92400E)
                        )
                    }
                }

                // Confirm button
                Button(
                    onClick = { onConfirmDeposit(selectedAmount, selectedSource) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("confirm_deposit_button"),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfessionalBlue,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "RECHARGER (+${formatter.format(selectedAmount)} GNF)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}
