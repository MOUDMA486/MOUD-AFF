package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalAtm
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.FavoriteContact
import com.example.model.QuickContact
import com.example.model.Transaction
import com.example.model.TransactionType
import com.example.model.UserAccount
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBlueDark
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DashboardScreen(
    user: UserAccount,
    isBalanceVisible: Boolean,
    unreadNotificationCount: Int,
    pendingRequestsCount: Int = 0,
    recentTransactions: List<Transaction>,
    quickContacts: List<QuickContact>,
    favoriteContacts: List<FavoriteContact> = emptyList(),
    totalSentGnf: Long = 0L,
    totalReceivedGnf: Long = 0L,
    totalCryptoGnf: Long = 0L,
    onToggleBalance: () -> Unit,
    onOpenTransfer: () -> Unit,
    onOpenReceive: () -> Unit,
    onOpenRequestMoney: () -> Unit,
    onOpenRequestsList: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenMyQr: () -> Unit,
    onOpenQrScanner: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenCryptoHub: () -> Unit = {},
    onOpenBillPayment: () -> Unit = {},
    onOpenWithdrawal: () -> Unit = {},
    onOpenDemoExplainer: () -> Unit = {},
    onSelectTransaction: (Transaction) -> Unit,
    onSelectQuickContact: (QuickContact) -> Unit
) {
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(14.dp))

            // TOP USER & NOTIFICATION BAR
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Clickable Avatar and Greetings
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable { onOpenProfile() }
                        .testTag("dashboard_profile_avatar_button")
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(ProfessionalBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.fullName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString(""),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = "Bonjour 👋",
                            fontSize = 12.sp,
                            color = ProfessionalSubtleText
                        )
                        Text(
                            text = user.fullName,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // QR & Notifications action buttons
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // QR Scanner Icon Button
                    IconButton(
                        onClick = onOpenQrScanner,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(ProfessionalContainerBlue)
                            .border(1.dp, ProfessionalBorder, CircleShape)
                            .testTag("dashboard_top_scanner_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.QrCodeScanner,
                            contentDescription = "Scanner un QR",
                            tint = ProfessionalBlue,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    // Notifications with badge
                    IconButton(
                        onClick = onOpenNotifications,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(ProfessionalContainerBlue)
                            .border(1.dp, ProfessionalBorder, CircleShape)
                            .testTag("dashboard_notifications_button")
                    ) {
                        BadgedBox(
                            badge = {
                                if (unreadNotificationCount > 0) {
                                    Badge(
                                        containerColor = Color(0xFFDC2626),
                                        contentColor = Color.White
                                    ) {
                                        Text(
                                            text = if (unreadNotificationCount > 9) "9+" else unreadNotificationCount.toString(),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Centre de notifications",
                                tint = ProfessionalNavyText,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        // MAIN WALLET CARD (Executive Sapphire Gradient with Polish)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 12.dp,
                        shape = RoundedCornerShape(26.dp),
                        ambientColor = Color(0x20005AC1),
                        spotColor = Color(0x40005AC1)
                    )
                    .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(26.dp)),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    ProfessionalBlueDark,
                                    ProfessionalBlue,
                                    Color(0xFF0277FF)
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        // Card Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_moud_aff_logo_1787328886858),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Portefeuille MOUD AFF",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFFDCE8FE)
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    onClick = onOpenMyQr,
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0x33FFFFFF),
                                    modifier = Modifier.testTag("wallet_my_qr_button")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.QrCode,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Mon QR",
                                            color = Color.White,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(6.dp))

                                IconButton(
                                    onClick = onToggleBalance,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .testTag("toggle_balance_button")
                                ) {
                                    Icon(
                                        imageVector = if (isBalanceVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = "Afficher/Masquer solde",
                                        tint = Color.White.copy(alpha = 0.85f),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Balance text
                        Text(
                            text = "Solde disponible (Simulé)",
                            fontSize = 12.sp,
                            color = Color(0xFFABC7FF)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = if (isBalanceVisible) user.formattedBalance else "•••••••• GNF",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 0.5.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // In/Out mini flow summary inside wallet card
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0x24000000), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x3322C55E)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.ArrowDownward, contentDescription = null, tint = Color(0xFF86EFAC), modifier = Modifier.size(12.dp))
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Column {
                                    Text(text = "Entrées", fontSize = 9.sp, color = Color(0xFFDCE8FE))
                                    Text(text = if (isBalanceVisible) "+${formatter.format(totalReceivedGnf)}" else "•••••", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF86EFAC))
                                }
                            }

                            Box(modifier = Modifier.width(1.dp).height(24.dp).background(Color(0x33FFFFFF)))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clip(CircleShape)
                                        .background(Color(0x33EF4444)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.ArrowOutward, contentDescription = null, tint = Color(0xFFFCA5A5), modifier = Modifier.size(12.dp))
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Column {
                                    Text(text = "Sorties", fontSize = 9.sp, color = Color(0xFFDCE8FE))
                                    Text(text = if (isBalanceVisible) "-${formatter.format(totalSentGnf)}" else "•••••", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFCA5A5))
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color(0x3D000000),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x4DFFFFFF))
                            ) {
                                Text(
                                    text = "DÉMO",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFFEF3C7),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // V3 ACTIONS GRID (8 Professional Action Buttons)
        item {
            Column {
                Text(
                    text = "Opérations & Outils",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Row 1: Envoyer, Recevoir, Demander, Mon QR
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GridActionButton(
                        title = "Envoyer",
                        icon = Icons.Default.Send,
                        backgroundColor = ProfessionalBlue,
                        onClick = onOpenTransfer,
                        testTag = "dashboard_action_send"
                    )

                    GridActionButton(
                        title = "Recevoir",
                        icon = Icons.Default.ArrowDownward,
                        backgroundColor = Color(0xFF0D9488),
                        onClick = onOpenReceive,
                        testTag = "dashboard_action_receive"
                    )

                    GridActionButton(
                        title = "Demander",
                        icon = Icons.Default.RequestQuote,
                        backgroundColor = Color(0xFF0284C7),
                        badgeCount = pendingRequestsCount,
                        onClick = onOpenRequestsList,
                        testTag = "dashboard_action_request"
                    )

                    GridActionButton(
                        title = "Mon QR",
                        icon = Icons.Default.QrCode,
                        backgroundColor = Color(0xFF4338CA),
                        onClick = onOpenMyQr,
                        testTag = "dashboard_action_my_qr"
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Row 2: Scanner QR, Favoris, Historique, Statistiques
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GridActionButton(
                        title = "Scanner QR",
                        icon = Icons.Default.QrCodeScanner,
                        backgroundColor = Color(0xFF6366F1),
                        onClick = onOpenQrScanner,
                        testTag = "dashboard_action_scanner"
                    )

                    GridActionButton(
                        title = "Favoris",
                        icon = Icons.Default.Favorite,
                        backgroundColor = Color(0xFFE11D48),
                        onClick = onOpenFavorites,
                        testTag = "dashboard_action_favorites"
                    )

                    GridActionButton(
                        title = "Historique",
                        icon = Icons.Default.History,
                        backgroundColor = Color(0xFF0F766E),
                        onClick = onOpenHistory,
                        testTag = "dashboard_action_history"
                    )

                    GridActionButton(
                        title = "Statistiques",
                        icon = Icons.Default.QueryStats,
                        backgroundColor = Color(0xFFB45309),
                        onClick = onOpenStats,
                        testTag = "dashboard_action_stats"
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Row 3: Crypto, Factures, Retrait, Mode Démo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GridActionButton(
                        title = "Crypto",
                        icon = Icons.Default.CurrencyBitcoin,
                        backgroundColor = Color(0xFFF7931A),
                        onClick = onOpenCryptoHub,
                        testTag = "dashboard_action_crypto"
                    )

                    GridActionButton(
                        title = "Factures",
                        icon = Icons.Default.ReceiptLong,
                        backgroundColor = Color(0xFFD97706),
                        onClick = onOpenBillPayment,
                        testTag = "dashboard_action_bills"
                    )

                    GridActionButton(
                        title = "Retrait",
                        icon = Icons.Default.LocalAtm,
                        backgroundColor = Color(0xFF4F46E5),
                        onClick = onOpenWithdrawal,
                        testTag = "dashboard_action_withdrawal"
                    )

                    GridActionButton(
                        title = "Mode Démo",
                        icon = Icons.Default.Shield,
                        backgroundColor = Color(0xFF2563EB),
                        onClick = onOpenDemoExplainer,
                        testTag = "dashboard_action_demo_info"
                    )
                }
            }
        }

        // CRYPTO DÉMO QUICK BANNER
        if (totalCryptoGnf > 0) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenCryptoHub() }
                        .border(1.dp, Color(0xFFFDE68A), RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFF7931A).copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CurrencyBitcoin,
                                    contentDescription = null,
                                    tint = Color(0xFFF7931A),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "Actifs Crypto Démo",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF92400E)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "BTC • ETH • USDT",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFB45309)
                                    )
                                }
                                Text(
                                    text = "Valeur estimée : ≈ ${formatter.format(totalCryptoGnf)} GNF",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF78350F)
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFF7931A)
                        ) {
                            Text(
                                text = "Ouvrir",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }

        // QUICK CONTACTS / FAVORITES CAROUSEL
        if (favoriteContacts.isNotEmpty() || quickContacts.isNotEmpty()) {
            item {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Envoi rapide & Favoris",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText
                        )
                        Surface(
                            onClick = onOpenFavorites,
                            color = Color.Transparent
                        ) {
                            Text(
                                text = "Gérer",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalBlue
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        items(quickContacts) { contact ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .clickable { onSelectQuickContact(contact) }
                                    .width(68.dp)
                                    .testTag("dashboard_quick_contact_${contact.id}")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .clip(CircleShape)
                                        .background(ProfessionalContainerBlue)
                                        .border(1.5.dp, ProfessionalBlue.copy(alpha = 0.5f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = contact.initials,
                                        color = ProfessionalBlue,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = contact.name.split(" ").first(),
                                    color = ProfessionalBodyText,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // RECENT TRANSACTIONS SECTION
        item {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Transactions Récentes",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfessionalNavyText
                    )

                    Surface(
                        onClick = onOpenHistory,
                        color = Color.Transparent
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Voir tout",
                                fontSize = 12.sp,
                                color = ProfessionalBlue,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (recentTransactions.isEmpty()) {
                    Surface(
                        color = ProfessionalCardBg,
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Aucune transaction pour le moment.",
                            color = ProfessionalSubtleText,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        recentTransactions.take(5).forEach { tx ->
                            TransactionItemCard(
                                transaction = tx,
                                onClick = { onSelectTransaction(tx) }
                            )
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun GridActionButton(
    title: String,
    icon: ImageVector,
    backgroundColor: Color,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    testTag: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(72.dp)
            .testTag(testTag)
    ) {
        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(18.dp),
            color = backgroundColor,
            modifier = Modifier
                .size(54.dp)
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(18.dp),
                    ambientColor = backgroundColor.copy(alpha = 0.25f),
                    spotColor = backgroundColor.copy(alpha = 0.35f)
                )
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )

                if (badgeCount > 0) {
                    Surface(
                        color = Color(0xFFDC2626),
                        shape = CircleShape,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(4.dp)
                    ) {
                        Text(
                            text = if (badgeCount > 9) "9+" else badgeCount.toString(),
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = title,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = ProfessionalNavyText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun TransactionItemCard(
    transaction: Transaction,
    onClick: () -> Unit
) {
    val (icon, iconBg, iconColor) = when (transaction.type) {
        TransactionType.SEND -> Triple(Icons.Default.ArrowOutward, Color(0xFFFEE2E2), Color(0xFFDC2626))
        TransactionType.RECEIVE -> Triple(Icons.Default.ArrowDownward, Color(0xFFDCFCE7), Color(0xFF16A34A))
        TransactionType.DEPOSIT -> Triple(Icons.Default.ArrowDownward, Color(0xFFFEF3C7), Color(0xFFD97706))
        TransactionType.BILL_PAYMENT -> Triple(Icons.Default.ArrowOutward, Color(0xFFE0E7FF), Color(0xFF4F46E5))
        TransactionType.WITHDRAWAL -> Triple(Icons.Default.LocalAtm, Color(0xFFEDE9FE), Color(0xFF7C3AED))
        TransactionType.CRYPTO_SWAP -> Triple(Icons.Default.CurrencyBitcoin, Color(0xFFFFFBEB), Color(0xFFF59E0B))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp))
            .testTag("tx_item_${transaction.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = if (transaction.type == TransactionType.RECEIVE || transaction.type == TransactionType.DEPOSIT) transaction.senderName else transaction.recipientName,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProfessionalNavyText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${transaction.operator.displayName} • ${transaction.formattedDate.split("à").first().trim()}",
                        fontSize = 11.sp,
                        color = ProfessionalSubtleText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = transaction.formattedAmount,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = when (transaction.type) {
                        TransactionType.SEND, TransactionType.BILL_PAYMENT, TransactionType.WITHDRAWAL -> Color(0xFF1E293B)
                        TransactionType.RECEIVE, TransactionType.DEPOSIT, TransactionType.CRYPTO_SWAP -> Color(0xFF16A34A)
                    }
                )
                if (transaction.feeGnf > 0) {
                    Text(
                        text = "Frais: ${transaction.formattedFee}",
                        fontSize = 10.sp,
                        color = ProfessionalSubtleText
                    )
                }
            }
        }
    }
}
