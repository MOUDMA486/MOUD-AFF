package com.example.ui.components

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocalAtm
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.calculateSimulatedFee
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
fun WithdrawalDialog(
    userBalanceGnf: Long,
    onDismiss: () -> Unit,
    onConfirmWithdrawal: (agentCode: String, agentLocation: String, amountGnf: Long, pin: String) -> Boolean
) {
    val sampleAgents = listOf(
        "Kiosque Kaloum Port (AG-KAL-01)",
        "Agence Madina Grand Marché (AG-MAD-04)",
        "Point Agréé Kipé Centre (AG-KIP-12)",
        "Kiosque Matam Lido (AG-MAT-08)",
        "Guichet Bancaire Conakry (AG-BNK-02)"
    )

    var selectedLocation by remember { mutableStateOf(sampleAgents.first()) }
    var agentCodeInput by remember { mutableStateOf("AG-KAL-01") }
    var amountText by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var step by remember { mutableIntStateOf(1) } // 1: Input, 2: Confirmation
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
    val amountLong = amountText.toLongOrNull() ?: 0L
    val simulatedFee = calculateSimulatedFee(amountLong)
    val totalDebited = amountLong + simulatedFee

    BackHandler {
        if (step == 2) step = 1 else onDismiss()
    }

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
                        if (step == 2) {
                            IconButton(onClick = { step = 1 }, modifier = Modifier.size(32.dp)) {
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = ProfessionalNavyText)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                        }

                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE0E7FF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalAtm,
                                contentDescription = null,
                                tint = Color(0xFF4F46E5),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (step == 1) "Retrait d'espèces" else "Confirmation Retrait",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "En agence ou point agréé (Démo)",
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
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Fermer", tint = ProfessionalNavyText, modifier = Modifier.size(18.dp))
                    }
                }

                if (step == 1) {
                    // Balance indicator
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = ProfessionalContainerBlue)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Solde disponible :", fontSize = 12.sp, color = ProfessionalNavyText)
                            Text("${formatter.format(userBalanceGnf)} GNF", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ProfessionalBlue)
                        }
                    }

                    // Agent location picker
                    Text(text = "Sélectionnez le point de retrait :", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        sampleAgents.take(3).forEach { agent ->
                            val isSelected = selectedLocation == agent
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedLocation = agent
                                        agentCodeInput = agent.substringAfter("(").substringBefore(")")
                                    },
                                shape = RoundedCornerShape(10.dp),
                                color = if (isSelected) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) ProfessionalBlue else ProfessionalBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = if (isSelected) ProfessionalBlue else ProfessionalSubtleText,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = agent,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) ProfessionalNavyText else ProfessionalBodyText
                                    )
                                }
                            }
                        }
                    }

                    // Code Agent field
                    OutlinedTextField(
                        value = agentCodeInput,
                        onValueChange = { agentCodeInput = it; errorMessage = null },
                        label = { Text("Code de l'agent / Kiosque") },
                        leadingIcon = { Icon(imageVector = Icons.Default.Storefront, contentDescription = null, tint = ProfessionalSubtleText) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    // Amount input
                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it; errorMessage = null },
                        label = { Text("Montant à retirer (GNF)") },
                        placeholder = { Text("ex: 200000") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = { Text("GNF", fontWeight = FontWeight.Bold, color = ProfessionalSubtleText, modifier = Modifier.padding(end = 12.dp)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    // Quick amounts
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(100000L, 250000L, 500000L, 1000000L).forEach { quickVal ->
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { amountText = quickVal.toString() },
                                shape = RoundedCornerShape(8.dp),
                                color = ProfessionalSurfaceVariant,
                                border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                            ) {
                                Text(
                                    text = "${quickVal / 1000}k",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText,
                                    modifier = Modifier.padding(vertical = 6.dp),
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                )
                            }
                        }
                    }

                    if (amountLong > 0) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = CardDefaults.cardColors(containerColor = ProfessionalSurfaceVariant)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "Frais de retrait simulés : ${formatter.format(simulatedFee)} GNF",
                                    fontSize = 11.sp,
                                    color = ProfessionalSubtleText
                                )
                                Text(
                                    text = "Total débité : ${formatter.format(totalDebited)} GNF",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                            }
                        }
                    }

                    if (errorMessage != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.ErrorOutline, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = errorMessage ?: "", color = Color(0xFFDC2626), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    Button(
                        onClick = {
                            if (amountLong <= 0) {
                                errorMessage = "Veuillez saisir un montant supérieur à 0 GNF."
                                return@Button
                            }
                            if (totalDebited > userBalanceGnf) {
                                errorMessage = "Solde fictif insuffisant pour couvrir le montant et les frais."
                                return@Button
                            }
                            errorMessage = null
                            step = 2
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5))
                    ) {
                        Text("Continuer vers la validation", fontWeight = FontWeight.Bold)
                    }
                } else {
                    // STEP 2: Summary + PIN
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = ProfessionalSurfaceVariant),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Point de retrait", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(selectedLocation.take(20) + "..", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Code Agent", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(agentCodeInput, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Montant Retiré", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text("${formatter.format(amountLong)} GNF", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Frais de simulation", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text("${formatter.format(simulatedFee)} GNF", fontSize = 12.sp, color = ProfessionalSubtleText)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Total Débité", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                                Text("${formatter.format(totalDebited)} GNF", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF4F46E5))
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFFEF3C7)
                    ) {
                        Text(
                            text = "⚠️ MODE DÉMO — RETRAIT D'ESPÈCES FICTIF",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB45309),
                            modifier = Modifier.padding(10.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }

                    OutlinedTextField(
                        value = pin,
                        onValueChange = { if (it.length <= 4) { pin = it; errorMessage = null } },
                        label = { Text("Code PIN secret pour autoriser le retrait") },
                        placeholder = { Text("ex: 1234") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalSubtleText) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF4F46E5),
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    if (errorMessage != null) {
                        Text(text = errorMessage ?: "", color = Color(0xFFDC2626), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { step = 1 },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Modifier")
                        }

                        Button(
                            onClick = {
                                val success = onConfirmWithdrawal(agentCodeInput, selectedLocation, amountLong, pin)
                                if (!success) {
                                    errorMessage = "Code PIN incorrect ou solde insuffisant."
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5))
                        ) {
                            Text("Valider le retrait", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
