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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Send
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.FavoriteContact
import com.example.model.QuickContact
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
fun RequestMoneyDialog(
    userPhone: String = "624889900",
    userName: String = "Mamoudou Bah",
    quickContacts: List<QuickContact>,
    favoriteContacts: List<FavoriteContact>,
    initialPhone: String? = null,
    initialName: String? = null,
    onDismiss: () -> Unit,
    onConfirmRequest: (targetPhone: String, targetName: String, amountGnf: Long, note: String) -> Boolean
) {
    var step by remember { mutableStateOf(1) } // 1: Form, 2: Confirmation Summary
    var targetPhone by remember { mutableStateOf(initialPhone ?: "") }
    var targetName by remember { mutableStateOf(initialName ?: "") }
    var amountText by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val amountLong = amountText.toLongOrNull() ?: 0L
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    BackHandler {
        if (step == 2) {
            step = 1
        } else {
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .padding(vertical = 24.dp)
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
                    .padding(22.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (step == 2) {
                            IconButton(
                                onClick = { step = 1 },
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalContainerBlue)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Retour",
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalContainerBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.RequestQuote,
                                    contentDescription = null,
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                        }

                        Text(
                            text = if (step == 1) "Demander de l'argent" else "Confirmer la demande",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFF1F5F9))
                            .testTag("request_money_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Demo Warning Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFFFFBEB),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "MODE DÉMO — DEMANDE 100% FICTIVE (AUCUN SMS RÉEL)",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (step == 1) {
                    // STEP 1: FORM INPUT

                    // Favorites / Quick Contacts selector
                    if (favoriteContacts.isNotEmpty() || quickContacts.isNotEmpty()) {
                        Text(
                            text = "Sélection rapide d'un contact :",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalSubtleText
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            val displayContacts = if (favoriteContacts.isNotEmpty()) {
                                favoriteContacts.map { it.name to it.phone }
                            } else {
                                quickContacts.map { it.name to it.phone }
                            }

                            items(displayContacts) { (name, phone) ->
                                Surface(
                                    onClick = {
                                        targetName = name
                                        targetPhone = phone
                                        errorMessage = null
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (targetPhone == phone) ProfessionalContainerBlue else Color(0xFFF8FAFC),
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (targetPhone == phone) ProfessionalBlue else ProfessionalBorder
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(26.dp)
                                                .clip(CircleShape)
                                                .background(ProfessionalBlue),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = name.take(1),
                                                color = Color.White,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = name.split(" ").first(),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = ProfessionalNavyText
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                    }

                    // Recipient Phone Input
                    Text(
                        text = "Numéro du contact demandé *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = targetPhone,
                        onValueChange = {
                            targetPhone = it.filter { ch -> ch.isDigit() }.take(9)
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("request_phone_input"),
                        placeholder = { Text("Ex: 622 11 22 33", color = ProfessionalSubtleText, fontSize = 13.sp) },
                        leadingIcon = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(start = 12.dp, end = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Phone,
                                    contentDescription = null,
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "+224",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Recipient Name (Optional/Automatic)
                    Text(
                        text = "Nom du contact (Optionnel)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = targetName,
                        onValueChange = { targetName = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("request_name_input"),
                        placeholder = { Text("Ex: Aissatou Diallo", color = ProfessionalSubtleText, fontSize = 13.sp) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = ProfessionalSubtleText,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Amount Input
                    Text(
                        text = "Montant demandé (GNF) *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = amountText,
                        onValueChange = {
                            amountText = it.filter { ch -> ch.isDigit() }
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("request_amount_input"),
                        placeholder = { Text("0 GNF", color = ProfessionalSubtleText, fontSize = 14.sp) },
                        trailingIcon = {
                            Text(
                                text = "GNF",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalBlue,
                                modifier = Modifier.padding(end = 12.dp)
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Quick Amount Chips
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(50000L, 100000L, 250000L, 500000L).forEach { quickVal ->
                            Surface(
                                onClick = {
                                    amountText = quickVal.toString()
                                    errorMessage = null
                                },
                                shape = RoundedCornerShape(10.dp),
                                color = if (amountLong == quickVal) ProfessionalContainerBlue else Color(0xFFF1F5F9),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (amountLong == quickVal) ProfessionalBlue else Color.Transparent
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "${quickVal / 1000}k",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (amountLong == quickVal) ProfessionalBlue else ProfessionalNavyText,
                                    modifier = Modifier.padding(vertical = 6.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Note / Reason
                    Text(
                        text = "Motif de la demande",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = note,
                        onValueChange = { note = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("request_note_input"),
                        placeholder = { Text("Ex: Remboursement déjeuner, tontine...", color = ProfessionalSubtleText, fontSize = 13.sp) },
                        maxLines = 2,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = Color(0xFFDC2626),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = errorMessage!!,
                                color = Color(0xFFDC2626),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Next Button
                    Button(
                        onClick = {
                            val clean = targetPhone.replace(" ", "")
                            if (clean.length < 9) {
                                errorMessage = "Veuillez entrer un numéro guinéen valide à 9 chiffres."
                                return@Button
                            }
                            if (amountLong <= 0) {
                                errorMessage = "Veuillez entrer un montant supérieur à 0 GNF."
                                return@Button
                            }
                            errorMessage = null
                            step = 2
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("request_next_step_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                    ) {
                        Text(
                            text = "VÉRIFIER LA DEMANDE",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                } else {
                    // STEP 2: SUMMARY CONFIRMATION
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAFC))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Destinataire", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(
                                    text = targetName.ifBlank { "Contact (+224 $targetPhone)" },
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Numéro", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(
                                    text = "+224 $targetPhone",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = ProfessionalBlue
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Montant demandé", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(
                                    text = "${formatter.format(amountLong)} GNF",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF0F766E)
                                )
                            }

                            if (note.isNotBlank()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "Motif", fontSize = 12.sp, color = ProfessionalSubtleText)
                                    Text(
                                        text = note,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = ProfessionalNavyText
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Statut initial", fontSize = 12.sp, color = ProfessionalSubtleText)
                                Text(
                                    text = "EN ATTENTE",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFB45309)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { step = 1 },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = "MODIFIER",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Button(
                            onClick = {
                                val success = onConfirmRequest(targetPhone, targetName, amountLong, note)
                                if (success) {
                                    onDismiss()
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("request_confirm_final_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Send,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "ENVOYER",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
