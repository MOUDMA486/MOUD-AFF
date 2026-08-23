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
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.ErrorRed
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onRegister: (fullName: String, phone: String, city: String, pin: String) -> Unit
) {
    BackHandler(onBack = onBack)

    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var selectedCity by remember { mutableStateOf("Conakry") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var isConfirmPasswordVisible by remember { mutableStateOf(false) }
    var isCityExpanded by remember { mutableStateOf(false) }
    var termsAccepted by remember { mutableStateOf(true) }
    var validationError by remember { mutableStateOf<String?>(null) }

    val cities = listOf(
        "Conakry (Kaloum / Dixinn / Ratoma / Matam / Matoto)",
        "Kindia",
        "Labé",
        "Kankan",
        "Mamou",
        "Nzérékoré",
        "Boké",
        "Faranah",
        "Coyah",
        "Dubréka",
        "Kamsar"
    )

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
                        .testTag("back_button_register")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Retour",
                        tint = ProfessionalNavyText
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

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

            Spacer(modifier = Modifier.height(24.dp))

            // Title
            Text(
                text = "Créer un compte",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = ProfessionalNavyText,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Rejoignez le futur du transfert d'argent en Guinée en toute sécurité.",
                fontSize = 14.sp,
                color = ProfessionalBodyText,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Registration Form Card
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
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Full Name Input
                    Column {
                        Text(
                            text = "Prénom & Nom",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("name_input_register"),
                            placeholder = { Text("ex: Mamoudou Bah", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = ProfessionalBlue
                                )
                            },
                            singleLine = true,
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

                    // Phone Number Input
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
                            onValueChange = { if (it.length <= 9) phone = it.filter { c -> c.isDigit() } },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("phone_input_register"),
                            placeholder = { Text("620 12 34 56", color = ProfessionalSubtleText) },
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

                    // City Selector Dropdown
                    Column {
                        Text(
                            text = "Ville / Région en Guinée",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        ExposedDropdownMenuBox(
                            expanded = isCityExpanded,
                            onExpandedChange = { isCityExpanded = !isCityExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedCity,
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = isCityExpanded)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = ProfessionalBlue
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .testTag("city_dropdown_register"),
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

                            ExposedDropdownMenu(
                                expanded = isCityExpanded,
                                onDismissRequest = { isCityExpanded = false },
                                modifier = Modifier.background(ProfessionalCardBg)
                            ) {
                                cities.forEach { city ->
                                    DropdownMenuItem(
                                        text = { Text(city, color = ProfessionalNavyText) },
                                        onClick = {
                                            selectedCity = city
                                            isCityExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Password Input
                    Column {
                        Text(
                            text = "Mot de passe (Password)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = {
                                password = it
                                validationError = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("password_input_register"),
                            placeholder = { Text("Créez votre mot de passe", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = ProfessionalBlue
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = "Afficher mot de passe",
                                        tint = ProfessionalSubtleText
                                    )
                                }
                            },
                            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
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

                    // Confirm Password Input
                    Column {
                        Text(
                            text = "Confirmer le mot de passe (Confirm Password)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = {
                                confirmPassword = it
                                validationError = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("confirm_password_input_register"),
                            placeholder = { Text("Retapez votre mot de passe", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = ProfessionalBlue
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = { isConfirmPasswordVisible = !isConfirmPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isConfirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = "Afficher mot de passe",
                                        tint = ProfessionalSubtleText
                                    )
                                }
                            },
                            visualTransformation = if (isConfirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = if (confirmPassword.isNotEmpty() && password != confirmPassword) ErrorRed else ProfessionalBlue,
                                unfocusedBorderColor = ProfessionalBorder,
                                focusedTextColor = ProfessionalNavyText,
                                unfocusedTextColor = ProfessionalNavyText,
                                focusedContainerColor = ProfessionalSurfaceVariant,
                                unfocusedContainerColor = ProfessionalSurfaceVariant
                            )
                        )
                        if (confirmPassword.isNotEmpty() && password != confirmPassword) {
                            Text(
                                text = "⚠️ Les mots de passe ne correspondent pas.",
                                color = ErrorRed,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                            )
                        }
                    }

                    // Validation error notice banner
                    if (validationError != null) {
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
                                    text = validationError!!,
                                    fontSize = 12.sp,
                                    color = Color(0xFFB91C1C),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // Prototype Notice badge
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
                                    imageVector = Icons.Default.Security,
                                    contentDescription = null,
                                    tint = Color(0xFFD97706),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "MODE DÉMO — ARGENT FICTIF",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFB45309)
                                )
                            }
                            Text(
                                text = "Solde de 1 000 000 GNF de démonstration offert pour tester l'application MOUD AFF.",
                                fontSize = 11.sp,
                                color = Color(0xFF92400E)
                            )
                        }
                    }

                    // Terms Checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = termsAccepted,
                            onCheckedChange = { termsAccepted = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = ProfessionalBlue,
                                uncheckedColor = ProfessionalSubtleText,
                                checkmarkColor = Color.White
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "J'accepte les conditions d'utilisation du prototype MOUD AFF Guinée.",
                            fontSize = 12.sp,
                            color = ProfessionalBodyText,
                            lineHeight = 16.sp
                        )
                    }

                    // Create Account Button
                    Button(
                        onClick = {
                            val cleanPhone = phone.replace(" ", "").replace("+224", "")
                            if (fullName.isBlank()) {
                                validationError = "Veuillez renseigner votre nom complet."
                            } else if (cleanPhone.isBlank()) {
                                validationError = "Veuillez renseigner votre numéro de téléphone."
                            } else if (cleanPhone.length < 9) {
                                validationError = "Numéro guinéen invalide (9 chiffres requis après +224)."
                            } else if (password.isBlank()) {
                                validationError = "Veuillez choisir un mot de passe."
                            } else if (password.length < 4) {
                                validationError = "Le mot de passe doit comporter au moins 4 caractères."
                            } else if (confirmPassword.isBlank()) {
                                validationError = "Veuillez confirmer votre mot de passe."
                            } else if (password != confirmPassword) {
                                validationError = "Les mots de passe ne correspondent pas."
                            } else {
                                validationError = null
                                onRegister(fullName, cleanPhone, selectedCity, password)
                            }
                        },
                        enabled = termsAccepted,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("submit_register_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White,
                            disabledContainerColor = Color(0xFFE1E2EC),
                            disabledContentColor = ProfessionalSubtleText
                        ),
                        shape = RoundedCornerShape(27.dp)
                    ) {
                        Text(
                            text = "CRÉER MON COMPTE",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.8.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Switch to Login
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Vous avez déjà un compte ?",
                    fontSize = 14.sp,
                    color = ProfessionalBodyText
                )
                TextButton(
                    onClick = onNavigateToLogin,
                    modifier = Modifier.testTag("goto_login_from_register_button")
                ) {
                    Text(
                        text = "Se connecter",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfessionalBlue
                    )
                }
            }
        }
    }
}
