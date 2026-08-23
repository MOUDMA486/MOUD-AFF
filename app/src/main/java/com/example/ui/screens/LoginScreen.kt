package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalBorderDark
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant
import androidx.activity.compose.BackHandler

@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onLogin: (phone: String, pin: String) -> Unit,
    onFillDemo: () -> Unit
) {
    BackHandler(onBack = onBack)

    var phone by remember { mutableStateOf("624889900") }
    var pin by remember { mutableStateOf("1234") }
    var isPinVisible by remember { mutableStateOf(false) }
    var showForgotPasswordDialog by remember { mutableStateOf(false) }
    var inlineError by remember { mutableStateOf<String?>(null) }

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(1.dp, ProfessionalBorder, CircleShape)
                        .testTag("back_button_login")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Retour",
                        tint = ProfessionalNavyText
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Brand Pill Badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(ProfessionalContainerBlue)
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_moud_aff_logo_1787328886858),
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "MOUD AFF",
                        color = ProfessionalBlue,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Title & Greeting
            Text(
                text = "Bienvenue !",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = ProfessionalNavyText,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Connectez-vous pour gérer vos transferts d'argent en Guinée.",
                fontSize = 14.sp,
                color = ProfessionalBodyText,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(26.dp))

            // Login Card with Professional Polish styling
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(24.dp),
                        ambientColor = Color(0x0D000000),
                        spotColor = Color(0x14000000)
                    )
                    .border(1.dp, ProfessionalBorder, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    // Phone number input with +224 prefix
                    Column {
                        Text(
                            text = "Numéro de téléphone (Guinée)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        OutlinedTextField(
                            value = phone,
                            onValueChange = { if (it.length <= 9) phone = it.filter { char -> char.isDigit() } },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("phone_input_login"),
                            placeholder = { Text("620 00 00 00", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(start = 12.dp, end = 6.dp)
                                ) {
                                    Text(
                                        text = "🇬🇳 +224",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = ProfessionalBlue
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .width(1.dp)
                                            .height(20.dp)
                                            .background(ProfessionalBorderDark)
                                    )
                                }
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ProfessionalBlue,
                                unfocusedBorderColor = ProfessionalBorder,
                                focusedTextColor = ProfessionalNavyText,
                                unfocusedTextColor = ProfessionalNavyText,
                                focusedContainerColor = ProfessionalSurfaceVariant,
                                unfocusedContainerColor = ProfessionalSurfaceVariant
                            )
                        )
                    }

                    // Secret PIN / Password input
                    Column {
                        Text(
                            text = "Mot de passe / Code PIN (Password)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        OutlinedTextField(
                            value = pin,
                            onValueChange = { pin = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("password_input_login"),
                            placeholder = { Text("Entrez votre mot de passe", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = ProfessionalBlue
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { isPinVisible = !isPinVisible }) {
                                    Icon(
                                        imageVector = if (isPinVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = "Afficher mot de passe",
                                        tint = ProfessionalSubtleText
                                    )
                                }
                            },
                            visualTransformation = if (isPinVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ProfessionalBlue,
                                unfocusedBorderColor = ProfessionalBorder,
                                focusedTextColor = ProfessionalNavyText,
                                unfocusedTextColor = ProfessionalNavyText,
                                focusedContainerColor = ProfessionalSurfaceVariant,
                                unfocusedContainerColor = ProfessionalSurfaceVariant
                            )
                        )
                    }

                    // Forgot Password clickable link
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = { showForgotPasswordDialog = true },
                            modifier = Modifier.testTag("forgot_password_link")
                        ) {
                            Text(
                                text = "Mot de passe oublié ? (Forgot Password?)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalBlue
                            )
                        }
                    }

                    // Inline error banner if any
                    if (inlineError != null) {
                        Surface(
                            color = Color(0xFFFEE2E2),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF87171))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = inlineError!!,
                                    fontSize = 12.sp,
                                    color = Color(0xFFB91C1C),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // Quick Demo credentials info badge
                    Surface(
                        color = ProfessionalContainerBlue,
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Compte démo : +224 624 88 99 00 | Mot de passe : 1234",
                                fontSize = 12.sp,
                                color = ProfessionalNavyText,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Submit Pill Button (Login)
                    Button(
                        onClick = {
                            val cleanPhone = phone.replace(" ", "").replace("+224", "")
                            if (cleanPhone.isBlank()) {
                                inlineError = "Veuillez renseigner votre numéro de téléphone."
                            } else if (cleanPhone.length < 9) {
                                inlineError = "Numéro incomplet. Veuillez saisir 9 chiffres après +224."
                            } else if (pin.isBlank()) {
                                inlineError = "Veuillez saisir votre mot de passe."
                            } else if (pin.length < 4) {
                                inlineError = "Le mot de passe doit comporter au moins 4 caractères."
                            } else {
                                inlineError = null
                                onLogin(cleanPhone, pin)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("submit_login_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(27.dp)
                    ) {
                        Text(
                            text = "LOGIN (SE CONNECTER)",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.8.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Quick Demo 1-Click login helper
            Surface(
                onClick = onFillDemo,
                shape = RoundedCornerShape(24.dp),
                color = ProfessionalContainerBlue,
                border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                modifier = Modifier.testTag("one_click_demo_login")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Fingerprint,
                        contentDescription = null,
                        tint = ProfessionalBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Connexion rapide au compte Démo",
                        fontSize = 13.sp,
                        color = ProfessionalBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Switch to Register
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Nouveau sur MOUD AFF ?",
                    fontSize = 14.sp,
                    color = ProfessionalBodyText
                )
                TextButton(
                    onClick = onNavigateToRegister,
                    modifier = Modifier.testTag("goto_register_button")
                ) {
                    Text(
                        text = "Créer un compte",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfessionalBlue
                    )
                }
            }
        }

        if (showForgotPasswordDialog) {
            ForgotPasswordDialog(
                initialPhone = phone,
                onDismiss = { showForgotPasswordDialog = false },
                onResetSuccess = { newPin ->
                    pin = newPin
                    showForgotPasswordDialog = false
                }
            )
        }
    }
}

@Composable
fun ForgotPasswordDialog(
    initialPhone: String,
    onDismiss: () -> Unit,
    onResetSuccess: (newPin: String) -> Unit
) {
    var step by remember { mutableStateOf(1) } // 1: Enter Phone, 2: Enter Code, 3: Set New Password
    var recoveryPhone by remember { mutableStateOf(initialPhone) }
    var code by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmNewPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var successNotice by remember { mutableStateOf<String?>(null) }

    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false)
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
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Récupération Mot de passe",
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
                    ) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                // Step 1: Request SMS code
                if (step == 1) {
                    Text(
                        text = "Entrez votre numéro de téléphone pour recevoir un code de réinitialisation sécurisé par SMS.",
                        fontSize = 13.sp,
                        color = ProfessionalBodyText,
                        lineHeight = 18.sp
                    )

                    OutlinedTextField(
                        value = recoveryPhone,
                        onValueChange = { if (it.length <= 9) recoveryPhone = it.filter { c -> c.isDigit() } },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("recovery_phone_input"),
                        placeholder = { Text("620 00 00 00", color = ProfessionalSubtleText) },
                        leadingIcon = {
                            Text(
                                text = "🇬🇳 +224",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = ProfessionalBlue,
                                modifier = Modifier.padding(start = 10.dp, end = 4.dp)
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText,
                            focusedContainerColor = ProfessionalSurfaceVariant,
                            unfocusedContainerColor = ProfessionalSurfaceVariant
                        )
                    )

                    if (errorMessage != null) {
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFDC2626),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Button(
                        onClick = {
                            if (recoveryPhone.length < 9) {
                                errorMessage = "Veuillez entrer un numéro valide (9 chiffres)."
                            } else {
                                errorMessage = null
                                successNotice = "Code SMS envoyé au +224 $recoveryPhone (Code démo : 5522)"
                                step = 2
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("send_recovery_sms_button"),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text("ENVOYER LE CODE SMS", fontWeight = FontWeight.Bold)
                    }
                }

                // Step 2: Enter Verification Code
                if (step == 2) {
                    if (successNotice != null) {
                        Surface(
                            color = ProfessionalContainerBlue,
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                        ) {
                            Text(
                                text = successNotice!!,
                                fontSize = 12.sp,
                                color = ProfessionalNavyText,
                                modifier = Modifier.padding(10.dp),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Text(
                        text = "Saisissez le code à 4 chiffres reçu par SMS :",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    OutlinedTextField(
                        value = code,
                        onValueChange = { if (it.length <= 4) code = it.filter { c -> c.isDigit() } },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("recovery_code_input"),
                        placeholder = { Text("Code démo : 5522", color = ProfessionalSubtleText) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText,
                            focusedContainerColor = ProfessionalSurfaceVariant,
                            unfocusedContainerColor = ProfessionalSurfaceVariant
                        )
                    )

                    if (errorMessage != null) {
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFDC2626),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Button(
                        onClick = {
                            if (code.length < 4) {
                                errorMessage = "Veuillez saisir le code à 4 chiffres."
                            } else {
                                errorMessage = null
                                step = 3
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("verify_recovery_code_button"),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text("VÉRIFIER LE CODE", fontWeight = FontWeight.Bold)
                    }
                }

                // Step 3: Define New Password
                if (step == 3) {
                    Text(
                        text = "Définissez votre nouveau mot de passe / code PIN :",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ProfessionalNavyText
                    )

                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("new_password_input"),
                        placeholder = { Text("Nouveau mot de passe", color = ProfessionalSubtleText) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText,
                            focusedContainerColor = ProfessionalSurfaceVariant,
                            unfocusedContainerColor = ProfessionalSurfaceVariant
                        )
                    )

                    OutlinedTextField(
                        value = confirmNewPassword,
                        onValueChange = { confirmNewPassword = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("confirm_new_password_input"),
                        placeholder = { Text("Confirmer nouveau mot de passe", color = ProfessionalSubtleText) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ProfessionalBlue,
                            unfocusedBorderColor = ProfessionalBorder,
                            focusedTextColor = ProfessionalNavyText,
                            unfocusedTextColor = ProfessionalNavyText,
                            focusedContainerColor = ProfessionalSurfaceVariant,
                            unfocusedContainerColor = ProfessionalSurfaceVariant
                        )
                    )

                    if (errorMessage != null) {
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFDC2626),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Button(
                        onClick = {
                            if (newPassword.isBlank()) {
                                errorMessage = "Le mot de passe ne peut pas être vide."
                            } else if (newPassword != confirmNewPassword) {
                                errorMessage = "Les mots de passe ne correspondent pas."
                            } else {
                                onResetSuccess(newPassword)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("save_new_password_button"),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text("ENREGISTRER LE NOUVEAU MOT DE PASSE", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

