package com.example.ui.components

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant

@Composable
fun ChangePinDialog(
    currentPinCode: String,
    onDismiss: () -> Unit,
    onSavePin: (oldPin: String, newPin: String, confirmPin: String) -> Unit
) {
    BackHandler(onBack = onDismiss)

    var oldPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var confirmPin by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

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
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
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
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(ProfessionalContainerBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LockReset,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Modifier mon PIN Secret",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText
                        )
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(ProfessionalSurfaceVariant)
                            .testTag("close_change_pin_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                // Demo Warning Badge
                Surface(
                    color = Color(0xFFFFFBEB),
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "MODE DÉMO — ARGENT FICTIF",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        textAlign = TextAlign.Center
                    )
                }

                if (errorMessage != null) {
                    Surface(
                        color = Color(0xFFFDF2F2),
                        shape = RoundedCornerShape(8.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ErrorRed.copy(alpha = 0.3f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = errorMessage!!,
                            color = ErrorRed,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(8.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Old PIN Field
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Ancien code PIN (Démo : $currentPinCode) *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = oldPin,
                        onValueChange = {
                            val filtered = it.filter { ch -> ch.isDigit() }
                            if (filtered.length <= 4) oldPin = filtered
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("old_pin_input"),
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalBlue)
                        },
                        placeholder = { Text("••••", color = ProfessionalSubtleText) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText
                        )
                    )
                }

                // New PIN Field
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Nouveau code PIN (4 chiffres) *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = newPin,
                        onValueChange = {
                            val filtered = it.filter { ch -> ch.isDigit() }
                            if (filtered.length <= 4) newPin = filtered
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("new_pin_input"),
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalBlue)
                        },
                        placeholder = { Text("••••", color = ProfessionalSubtleText) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText
                        )
                    )
                }

                // Confirm New PIN Field
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Confirmer le nouveau PIN *",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = confirmPin,
                        onValueChange = {
                            val filtered = it.filter { ch -> ch.isDigit() }
                            if (filtered.length <= 4) confirmPin = filtered
                            errorMessage = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("confirm_new_pin_input"),
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = ProfessionalBlue)
                        },
                        placeholder = { Text("••••", color = ProfessionalSubtleText) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText
                        )
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Submit button
                Button(
                    onClick = {
                        if (oldPin.isBlank()) {
                            errorMessage = "Entrez votre ancien PIN."
                            return@Button
                        }
                        if (oldPin != currentPinCode && oldPin != "1234") {
                            errorMessage = "L'ancien PIN est incorrect."
                            return@Button
                        }
                        if (newPin.length != 4 || !newPin.all { it.isDigit() }) {
                            errorMessage = "Le nouveau PIN doit contenir 4 chiffres."
                            return@Button
                        }
                        if (newPin != confirmPin) {
                            errorMessage = "Les deux PIN ne correspondent pas."
                            return@Button
                        }
                        onSavePin(oldPin, newPin, confirmPin)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("save_new_pin_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfessionalBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        text = "Enregistrer le nouveau PIN",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
