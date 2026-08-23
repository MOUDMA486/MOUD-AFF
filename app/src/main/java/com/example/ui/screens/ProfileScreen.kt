package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.UserAccount
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText

@Composable
fun ProfileScreen(
    user: UserAccount,
    unreadNotificationCount: Int = 0,
    pendingRequestsCount: Int = 0,
    onOpenEditProfile: () -> Unit,
    onOpenChangePin: () -> Unit,
    onOpenMyQr: () -> Unit,
    onOpenQrScanner: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenRequestsList: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenCryptoHub: () -> Unit = {},
    onOpenDemoExplainer: () -> Unit = {},
    onLogout: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    var isBiometricsEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Mon Profil MOUD AFF",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = ProfessionalNavyText
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Demo Mode Warning
        Surface(
            color = Color(0xFFFFFBEB),
            shape = RoundedCornerShape(10.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "MODE DÉMO — ARGENT FICTIF",
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFB45309),
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // User Identity Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(20.dp),
                    ambientColor = Color(0x08000000),
                    spotColor = Color(0x10000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(ProfessionalBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = user.fullName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString(""),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = user.fullName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = user.formattedPhone,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ProfessionalBlue
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "ID Démo : ${user.id}",
                    fontSize = 11.sp,
                    color = ProfessionalSubtleText
                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    color = ProfessionalContainerBlue,
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = ProfessionalBlue,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Compte Démo Vérifié (${user.city})",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = ProfessionalNavyText
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Advanced V3 Features: Favoris, Demandes, Stats
        Text(
            text = "Gestion & Activités V3",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ProfessionalNavyText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color(0x08000000),
                    spotColor = Color(0x0D000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                ProfileOptionRow(
                    icon = Icons.Default.Favorite,
                    title = "Mes Contacts Favoris",
                    subtitle = "Enregistrez et gérez vos contacts fréquents",
                    onClick = onOpenFavorites,
                    testTag = "profile_favorites_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.RequestQuote,
                    title = "Demandes d'argent",
                    subtitle = if (pendingRequestsCount > 0) "$pendingRequestsCount demande(s) en attente" else "Suivi des demandes reçues et envoyées",
                    badgeCount = pendingRequestsCount,
                    onClick = onOpenRequestsList,
                    testTag = "profile_requests_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.BarChart,
                    title = "Statistiques Financières",
                    subtitle = "Analyse graphique des flux et volumes",
                    onClick = onOpenStats,
                    testTag = "profile_stats_row"
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Account & QR Tools Section
        Text(
            text = "Identité & QR Code",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ProfessionalNavyText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color(0x08000000),
                    spotColor = Color(0x0D000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                ProfileOptionRow(
                    icon = Icons.Default.Edit,
                    title = "Modifier mon profil",
                    subtitle = "Nom complet et numéro guinéen",
                    onClick = onOpenEditProfile,
                    testTag = "profile_edit_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.QrCode,
                    title = "Mon QR Code personnel",
                    subtitle = "Afficher ou partager mon QR démo",
                    onClick = onOpenMyQr,
                    testTag = "profile_my_qr_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.QrCodeScanner,
                    title = "Scanner un QR Code",
                    subtitle = "Identifier un bénéficiaire pour un transfert",
                    onClick = onOpenQrScanner,
                    testTag = "profile_scan_qr_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.Notifications,
                    title = "Centre de notifications",
                    subtitle = if (unreadNotificationCount > 0) "$unreadNotificationCount notification(s) non lue(s)" else "Toutes les alertes et reçus",
                    badgeCount = unreadNotificationCount,
                    onClick = onOpenNotifications,
                    testTag = "profile_notifications_row"
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Security & Settings
        Text(
            text = "Paramètres & Sécurité",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ProfessionalNavyText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color(0x08000000),
                    spotColor = Color(0x0D000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                ProfileOptionRow(
                    icon = Icons.Default.Settings,
                    title = "Paramètres & Préférences",
                    subtitle = "Mode sombre, alertes et réinitialisation démo",
                    onClick = onOpenSettings,
                    testTag = "profile_settings_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.Lock,
                    title = "Modifier le code PIN secret",
                    subtitle = "Code à 4 chiffres de validation",
                    onClick = onOpenChangePin,
                    testTag = "profile_change_pin_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                // Biometrics switch
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Fingerprint,
                            contentDescription = null,
                            tint = ProfessionalBlue,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Empreinte digitale / Face Unlock",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "Déverrouillage rapide de l'app",
                                fontSize = 11.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    Switch(
                        checked = isBiometricsEnabled,
                        onCheckedChange = {
                            isBiometricsEnabled = it
                            onShowMessage(if (it) "Authentification biométrique activée." else "Authentification biométrique désactivée.")
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = ProfessionalBlue
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Support & Info
        Text(
            text = "Assistance & Informations",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = ProfessionalNavyText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color(0x08000000),
                    spotColor = Color(0x0D000000)
                )
                .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = ProfessionalCardBg)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                ProfileOptionRow(
                    icon = Icons.Default.HelpOutline,
                    title = "Support Client Guinée",
                    subtitle = "Contact Conakry / Assistance WhatsApp",
                    onClick = { onShowMessage("Assistance MOUD AFF : support@moudaff.gn / +224 624 00 00 00") }
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.Language,
                    title = "Langue de l'application",
                    subtitle = "Français (Options régionales)",
                    onClick = { onShowMessage("Langue actuelle : Français.") }
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.CurrencyBitcoin,
                    title = "Portefeuille Crypto Démo",
                    subtitle = "BTC, ETH, USDT, BNB, SOL (Simulation)",
                    onClick = onOpenCryptoHub,
                    testTag = "profile_crypto_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.Shield,
                    title = "À propos du Mode Démo & Sécurité",
                    subtitle = "Détails du prototype, non-détention de fonds réels",
                    onClick = onOpenDemoExplainer,
                    testTag = "profile_demo_info_row"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )

                ProfileOptionRow(
                    icon = Icons.Default.Info,
                    title = "Concepteur & Développeur",
                    subtitle = "MOUD AFF • mamoudou.bah.94064@gmail.com",
                    onClick = { onShowMessage("Développeur : mamoudou.bah.94064@gmail.com") }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Logout Button
        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("logout_button"),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFFFDF2F2),
                contentColor = ErrorRed
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, ErrorRed.copy(alpha = 0.4f)),
            shape = RoundedCornerShape(26.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Logout,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "SE DÉCONNECTER",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
private fun ProfileOptionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    testTag: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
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
                tint = ProfessionalBlue,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ProfessionalNavyText
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = ProfessionalSubtleText
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            if (badgeCount > 0) {
                Surface(
                    color = Color(0xFFDC2626),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = if (badgeCount > 9) "9+" else badgeCount.toString(),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = ProfessionalSubtleText,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
