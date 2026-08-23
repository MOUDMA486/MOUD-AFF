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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Wifi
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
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

data class BillPartner(
    val id: String,
    val name: String,
    val category: String,
    val icon: ImageVector,
    val color: Color,
    val placeholderRef: String
)

@Composable
fun BillPaymentDialog(
    userBalanceGnf: Long,
    prefilledService: String? = null,
    onDismiss: () -> Unit,
    onConfirmPayment: (serviceName: String, customerRef: String, amountGnf: Long, note: String, pin: String) -> Boolean
) {
    val partners = listOf(
        BillPartner("edg", "EDG (Électricité de Guinée)", "Énergie", Icons.Default.Bolt, Color(0xFFF59E0B), "N° de compteur (11 chiffres)"),
        BillPartner("seg", "SEG (Société des Eaux)", "Eau", Icons.Default.WaterDrop, Color(0xFF0284C7), "N° de police d'abonné"),
        BillPartner("canal", "Canal+ Guinée", "TV & Média", Icons.Default.Tv, Color(0xFFDC2626), "N° de carte décodeur"),
        BillPartner("orange_data", "Pass Internet Orange", "Télécom", Icons.Default.Wifi, Color(0xFFFF7900), "Numéro de ligne (62X)"),
        BillPartner("mtn_data", "Pass Internet MTN", "Télécom", Icons.Default.Wifi, Color(0xFFFFCC00), "Numéro de ligne (66X)"),
        BillPartner("school", "Frais Université / École", "Éducation", Icons.Default.School, Color(0xFF16A34A), "Matricule étudiant"),
        BillPartner("merchant", "Paiement Marchand Kaloum", "Commerce", Icons.Default.ShoppingCart, Color(0xFF7C3AED), "Code marchand (ex: MCH-88)")
    )

    var selectedPartner by remember {
        mutableStateOf(
            partners.firstOrNull { it.name.contains(prefilledService ?: "", ignoreCase = true) } ?: partners.first()
        )
    }

    var step by remember { mutableIntStateOf(1) } // 1: Form, 2: Confirmation
    var customerRef by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
    val amountLong = amountText.toLongOrNull() ?: 0L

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
                            IconButton(
                                onClick = { step = 1 },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = ProfessionalNavyText)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                        }

                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(selectedPartner.color.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.ReceiptLong,
                                contentDescription = null,
                                tint = selectedPartner.color,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (step == 1) "Paiement de Factures" else "Confirmation Facture",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "Services & Marchands Démo",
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

                if (step == 1) {
                    // Partner selector chips
                    Text(text = "Sélectionnez le service :", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(partners) { partner ->
                            val isSelected = selectedPartner.id == partner.id
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) partner.color.copy(alpha = 0.15f) else ProfessionalSurfaceVariant,
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) partner.color else Color.Transparent
                                ),
                                modifier = Modifier.clickable { selectedPartner = partner }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = partner.icon,
                                        contentDescription = null,
                                        tint = partner.color,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = partner.name.take(15) + if (partner.name.length > 15) ".." else "",
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) ProfessionalNavyText else ProfessionalBodyText
                                    )
                                }
                            }
                        }
                    }

                    // Balance reminder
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

                    // Input: Customer Reference
                    OutlinedTextField(
                        value = customerRef,
                        onValueChange = { customerRef = it; errorMessage = null },
                        label = { Text("Référence / Identifiant") },
                        placeholder = { Text(selectedPartner.placeholderRef) },
                        leadingIcon = { Icon(imageVector = Icons.Default.ConfirmationNumber, contentDescription = null, tint = ProfessionalSubtleText) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    // Input: Amount
                    OutlinedTextField(
                        value = amountText,
                        onValueChange = { amountText = it; errorMessage = null },
                        label = { Text("Montant en GNF") },
                        placeholder = { Text("ex: 150000") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = { Text("GNF", fontWeight = FontWeight.Bold, color = ProfessionalSubtleText, modifier = Modifier.padding(end = 12.dp)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    // Quick amount shortcuts
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(50000L, 100000L, 200000L, 500000L).forEach { quickVal ->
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

                    // Optional Note
                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it },
                        label = { Text("Motif / Mois concerné (optionnel)") },
                        placeholder = { Text("ex: Facture du mois d'Août") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder
                        )
                    )

                    if (errorMessage != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.ErrorOutline, contentDescription = null, tint = Color(0xFFDC2626), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = errorMessage ?: "", color = Color(0xFFDC2626), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    Button(
                        onClick = {
                            if (customerRef.isBlank()) {
                                errorMessage = "Veuillez saisir votre référence client."
                                return@Button
                            }
                            if (amountLong <= 0) {
                                errorMessage = "Veuillez entrer un montant supérieur à 0."
                                return@Button
                            }
                            if (amountLong > userBalanceGnf) {
                                errorMessage = "Solde fictif insuffisant (${formatter.format(userBalanceGnf)} GNF)."
                                return@Button
                            }
                            errorMessage = null
                            step = 2
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                    ) {
                        Text("Continuer vers la confirmation", fontWeight = FontWeight.Bold)
                    }
                } else {
                    // STEP 2: Confirmation with PIN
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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Service", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(selectedPartner.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Référence", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(customerRef, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Montant Facture", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text("${formatter.format(amountLong)} GNF", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = ProfessionalBlue)
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Frais simulés", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text("0 GNF (Gratuit)", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF15803D))
                            }
                        }
                    }

                    // Demo Mode Warning
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0xFFFEF3C7)
                    ) {
                        Text(
                            text = "⚡ MODE DÉMO — RÈGLEMENT SIMULÉ — AUCUN DÉBIT RÉEL",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB45309),
                            modifier = Modifier.padding(10.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }

                    // PIN Code
                    OutlinedTextField(
                        value = pin,
                        onValueChange = { if (it.length <= 4) { pin = it; errorMessage = null } },
                        label = { Text("Code PIN secret de validation") },
                        placeholder = { Text("ex: 1234") },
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
                                val success = onConfirmPayment(selectedPartner.name, customerRef, amountLong, note, pin)
                                if (!success) {
                                    errorMessage = "Code PIN incorrect ou solde insuffisant."
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                        ) {
                            Text("Payer la facture", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
