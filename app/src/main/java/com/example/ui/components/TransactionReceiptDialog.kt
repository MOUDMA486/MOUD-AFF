package com.example.ui.components

import android.content.Intent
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.Transaction
import com.example.model.TransactionType
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant

@Composable
fun TransactionReceiptDialog(
    transaction: Transaction,
    onDismiss: () -> Unit,
    onNavigateToHistory: (() -> Unit)? = null
) {
    val context = LocalContext.current

    fun shareReceipt() {
        val shareText = buildString {
            append("=== REÇU DE TRANSACTION MOUD AFF (SIMULATION) ===\n")
            append("Réf: ${transaction.referenceCode}\n")
            append("Date: ${transaction.formattedDate}\n")
            append("Type: ${transaction.type.label}\n")
            append("Opérateur: ${transaction.operator.displayName}\n")
            append("Destinataire: ${transaction.recipientName} (+224 ${transaction.recipientPhone})\n")
            append("Expéditeur: ${transaction.senderName}\n")
            append("Montant: ${transaction.formattedAmount}\n")
            append("Frais simulés: ${transaction.formattedFee}\n")
            append("Total: ${transaction.formattedTotal}\n")
            if (transaction.note.isNotBlank()) {
                append("Motif: ${transaction.note}\n")
            }
            append("Statut: TRANSACTION SIMULÉE RÉUSSIE (PROTOTYPE MOUD AFF GUINÉE)\n")
        }

        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Partager le reçu MOUD AFF")
        context.startActivity(shareIntent)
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
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header with close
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
                                imageVector = Icons.Default.ReceiptLong,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Reçu de Transaction",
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
                            .testTag("close_receipt_dialog_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                // Demo Mode Badge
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

                // Status Badge
                Surface(
                    color = Color(0xFFDCFCE7),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF86EFAC))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF16A34A),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Transaction Simulée Réussie",
                            color = Color(0xFF15803D),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Big Amount
                Text(
                    text = transaction.formattedAmount,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = when (transaction.type) {
                        TransactionType.SEND, TransactionType.BILL_PAYMENT, TransactionType.WITHDRAWAL -> Color(0xFFDC2626)
                        TransactionType.RECEIVE, TransactionType.DEPOSIT, TransactionType.CRYPTO_SWAP -> Color(0xFF16A34A)
                    },
                    textAlign = TextAlign.Center
                )

                // Details List Card
                Surface(
                    color = ProfessionalSurfaceVariant,
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ReceiptRow("Référence", transaction.referenceCode, isHighlight = true)
                        ReceiptRow("Date & Heure", transaction.formattedDate)
                        ReceiptRow("Type", when (transaction.type) {
                            TransactionType.SEND -> "Envoi d'argent"
                            TransactionType.RECEIVE -> "Réception d'argent"
                            TransactionType.DEPOSIT -> "Recharge de compte"
                            TransactionType.BILL_PAYMENT -> "Paiement de facture"
                            TransactionType.WITHDRAWAL -> "Retrait d'espèces"
                            TransactionType.CRYPTO_SWAP -> "Opération Crypto Démo"
                        })
                        ReceiptRow("Opérateur", transaction.operator.displayName)
                        ReceiptRow("Destinataire", transaction.recipientName)
                        ReceiptRow("Numéro", "+224 ${transaction.recipientPhone}")
                        ReceiptRow("Expéditeur", transaction.senderName)
                        if (transaction.note.isNotBlank()) {
                            ReceiptRow("Motif", transaction.note)
                        }
                        ReceiptRow("Montant", transaction.formattedAmount)
                        ReceiptRow("Frais de simulation", transaction.formattedFee)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(ProfessionalBorder)
                        )
                        ReceiptRow("Total débité", transaction.formattedTotal, isHighlight = true)
                    }
                }

                // Share Button
                OutlinedButton(
                    onClick = { shareReceipt() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("receipt_share_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBlue)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Partager",
                            tint = ProfessionalBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Partager le reçu",
                            color = ProfessionalBlue,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Action Buttons: Historique & Fermer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (onNavigateToHistory != null) {
                        Button(
                            onClick = onNavigateToHistory,
                            modifier = Modifier
                                .weight(1.2f)
                                .height(46.dp)
                                .testTag("receipt_to_history_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ProfessionalContainerBlue,
                                contentColor = ProfessionalBlue
                            )
                        ) {
                            Text("Historique", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("close_receipt_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Fermer", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun SuccessDialog(
    transaction: Transaction,
    onDismiss: () -> Unit,
    onViewReceipt: () -> Unit,
    onNavigateToHistory: (() -> Unit)? = null
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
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
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFDCFCE7)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF16A34A),
                        modifier = Modifier.size(36.dp)
                    )
                }

                Text(
                    text = "Opération Simulée Réussie !",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Votre transfert fictif de ${transaction.formattedAmount} vers ${transaction.recipientName} a été exécuté avec succès.",
                    fontSize = 13.sp,
                    color = ProfessionalBodyText,
                    textAlign = TextAlign.Center
                )

                Surface(
                    color = Color(0xFFFFFBEB),
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "MODE DÉMO — AUCUN RETRAIT BANCAIRE RÉEL",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(6.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onViewReceipt,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("success_view_receipt_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalContainerBlue,
                            contentColor = ProfessionalBlue
                        )
                    ) {
                        Text("Voir reçu", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("success_dismiss_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Terminer", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ReceiptRow(
    label: String,
    value: String,
    isHighlight: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = if (isHighlight) ProfessionalNavyText else ProfessionalSubtleText,
            fontWeight = if (isHighlight) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            fontSize = if (isHighlight) 13.sp else 12.sp,
            color = if (isHighlight) ProfessionalBlue else ProfessionalNavyText,
            fontWeight = if (isHighlight) FontWeight.Bold else FontWeight.Medium
        )
    }
}
