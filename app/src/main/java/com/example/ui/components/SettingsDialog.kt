package com.example.ui.components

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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.AppThemeMode
import com.example.model.UserAccount
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText

@Composable
fun SettingsDialog(
    user: UserAccount,
    currentTheme: AppThemeMode,
    onDismiss: () -> Unit,
    onOpenEditProfile: () -> Unit,
    onOpenChangePin: () -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
    onResetDemoWallet: () -> Unit,
    onClearNotifications: () -> Unit,
    onShowFeedback: (String) -> Unit
) {
    var isBiometricsEnabled by remember { mutableStateOf(true) }
    var isPushEnabled by remember { mutableStateOf(true) }
    var showResetConfirmation by remember { mutableStateOf(false) }
    var showThemeDialog by remember { mutableStateOf(false) }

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
                                imageVector = Icons.Default.Settings,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Paramètres",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "Préférences de l'application MOUD AFF",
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
                            .testTag("settings_dialog_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // SECTION 1: COMPTE
                SectionHeader("COMPTE & SÉCURITÉ")

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
                        SettingsOptionRow(
                            icon = Icons.Default.Edit,
                            title = "Modifier mon profil",
                            subtitle = "${user.fullName} (${user.formattedPhone})",
                            onClick = onOpenEditProfile
                        )

                        DividerLine()

                        SettingsOptionRow(
                            icon = Icons.Default.Lock,
                            title = "Modifier le code PIN",
                            subtitle = "Code secret à 4 chiffres",
                            onClick = onOpenChangePin
                        )

                        DividerLine()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Fingerprint,
                                    contentDescription = null,
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "Biométrie (Empreinte / Face)",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = ProfessionalNavyText
                                    )
                                    Text(
                                        text = "Déverrouillage rapide",
                                        fontSize = 10.sp,
                                        color = ProfessionalSubtleText
                                    )
                                }
                            }

                            Switch(
                                checked = isBiometricsEnabled,
                                onCheckedChange = {
                                    isBiometricsEnabled = it
                                    onShowFeedback(if (it) "Biométrie activée" else "Biométrie désactivée")
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = ProfessionalBlue
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // SECTION 2: APPLICATION
                SectionHeader("APPLICATION & PRÉFÉRENCES")

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
                        SettingsOptionRow(
                            icon = Icons.Default.DarkMode,
                            title = "Apparence / Thème",
                            subtitle = currentTheme.displayName,
                            onClick = { showThemeDialog = true }
                        )

                        DividerLine()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = null,
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "Notifications en direct",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = ProfessionalNavyText
                                    )
                                    Text(
                                        text = "Alertes de transferts et réceptions",
                                        fontSize = 10.sp,
                                        color = ProfessionalSubtleText
                                    )
                                }
                            }

                            Switch(
                                checked = isPushEnabled,
                                onCheckedChange = {
                                    isPushEnabled = it
                                    onShowFeedback(if (it) "Notifications push activées" else "Notifications push désactivées")
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = ProfessionalBlue
                                )
                            )
                        }

                        DividerLine()

                        SettingsOptionRow(
                            icon = Icons.Default.Language,
                            title = "Langue de l'application",
                            subtitle = "Français (Guinée)",
                            onClick = { onShowFeedback("Langue sélectionnée : Français") }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // SECTION 3: DONNÉES & DÉMO
                SectionHeader("GESTION DU PROTOTYPE & DÉMO")

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
                        SettingsOptionRow(
                            icon = Icons.Default.Refresh,
                            title = "Réinitialiser le portefeuille démo",
                            subtitle = "Remettre le solde à 1 000 000 GNF et effacer l'historique",
                            iconTint = ErrorRed,
                            onClick = { showResetConfirmation = true }
                        )

                        DividerLine()

                        SettingsOptionRow(
                            icon = Icons.Default.DeleteSweep,
                            title = "Effacer les notifications",
                            subtitle = "Supprimer tout l'historique des alertes",
                            onClick = onClearNotifications
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // SECTION 4: À PROPOS
                SectionHeader("À PROPOS")

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "MOUD AFF Version 3.0.0",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                        }

                        Text(
                            text = "Prototype de transfert d'argent mobile et gestion de portefeuille conçu pour la République de Guinée.",
                            fontSize = 11.sp,
                            color = ProfessionalBodyText,
                            lineHeight = 15.sp
                        )

                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFFFFBEB),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Toutes les données et opérations sont 100% fictives (aucun paiement bancaire ni réel).",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFB45309),
                                modifier = Modifier.padding(6.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }

    // Reset Demo Wallet Confirmation Dialog
    if (showResetConfirmation) {
        AlertDialog(
            onDismissRequest = { showResetConfirmation = false },
            title = {
                Text(text = "Réinitialiser le portefeuille démo ?", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            },
            text = {
                Text(
                    text = "Cette action va réinitialiser votre solde démo à 1 000 000 GNF fictifs et effacer l'ensemble des transactions et demandes enregistrées dans ce prototype.",
                    fontSize = 13.sp,
                    color = ProfessionalBodyText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetDemoWallet()
                        showResetConfirmation = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) {
                    Text("Oui, Réinitialiser", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmation = false }) {
                    Text("Annuler", color = ProfessionalSubtleText, fontSize = 12.sp)
                }
            }
        )
    }

    // Theme Selection Dialog
    if (showThemeDialog) {
        AlertDialog(
            onDismissRequest = { showThemeDialog = false },
            title = {
                Text(text = "Choisir l'apparence", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppThemeMode.values().forEach { mode ->
                        Surface(
                            onClick = {
                                onThemeSelected(mode)
                                showThemeDialog = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = if (currentTheme == mode) ProfessionalContainerBlue else Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (currentTheme == mode) ProfessionalBlue else ProfessionalBorder
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = mode.displayName,
                                    fontSize = 13.sp,
                                    fontWeight = if (currentTheme == mode) FontWeight.Bold else FontWeight.Normal,
                                    color = ProfessionalNavyText
                                )
                                if (currentTheme == mode) {
                                    Text(text = "✓", color = ProfessionalBlue, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showThemeDialog = false }) {
                    Text("Fermer", color = ProfessionalBlue, fontSize = 12.sp)
                }
            }
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = ProfessionalSubtleText,
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(bottom = 6.dp, start = 4.dp)
    )
}

@Composable
private fun DividerLine() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(ProfessionalBorder)
    )
}

@Composable
private fun SettingsOptionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    iconTint: Color = ProfessionalBlue,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ProfessionalNavyText
                )
                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    color = ProfessionalSubtleText
                )
            }
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = ProfessionalSubtleText,
            modifier = Modifier.size(16.dp)
        )
    }
}
