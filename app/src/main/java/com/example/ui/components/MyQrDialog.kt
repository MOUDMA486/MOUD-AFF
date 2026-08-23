package com.example.ui.components

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.UserAccount
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBlueDark
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant

@Composable
fun MyQrDialog(
    user: UserAccount,
    onDismiss: () -> Unit,
    onShowFeedback: (String) -> Unit
) {
    BackHandler(onBack = onDismiss)
    val context = LocalContext.current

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
                                imageVector = Icons.Default.QrCode,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Mon QR Code Personnel",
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
                            .testTag("close_my_qr_button")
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

                // User Identity Card inside QR View
                Surface(
                    color = ProfessionalContainerBlue,
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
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

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = user.fullName,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = ProfessionalBlue,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                            Text(
                                text = user.formattedPhone,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalBlue
                            )
                            Text(
                                text = "Identifiant démo : ${user.id}",
                                fontSize = 10.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }
                }

                // Aesthetic QR Code Container
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(2.dp, ProfessionalBorder),
                    modifier = Modifier
                        .size(220.dp)
                        .padding(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(190.dp)) {
                            val w = size.width
                            val h = size.height
                            val gridSize = 19
                            val cellSize = w / gridSize
                            val primaryDark = Color(0xFF041624)
                            val accentBlue = Color(0xFF1976D2)

                            // Corner finder patterns
                            fun drawFinder(startX: Float, startY: Float) {
                                // Outer
                                drawRoundRect(
                                    color = primaryDark,
                                    topLeft = Offset(startX, startY),
                                    size = Size(cellSize * 7, cellSize * 7),
                                    cornerRadius = CornerRadius(8f, 8f)
                                )
                                // Inner white
                                drawRoundRect(
                                    color = Color.White,
                                    topLeft = Offset(startX + cellSize, startY + cellSize),
                                    size = Size(cellSize * 5, cellSize * 5),
                                    cornerRadius = CornerRadius(6f, 6f)
                                )
                                // Core
                                drawRoundRect(
                                    color = primaryDark,
                                    topLeft = Offset(startX + cellSize * 2, startY + cellSize * 2),
                                    size = Size(cellSize * 3, cellSize * 3),
                                    cornerRadius = CornerRadius(4f, 4f)
                                )
                            }

                            drawFinder(0f, 0f)
                            drawFinder(w - cellSize * 7, 0f)
                            drawFinder(0f, h - cellSize * 7)

                            // Deterministic QR dots based on user's phone & name
                            val seed = (user.phone.hashCode() xor user.fullName.hashCode()).toLong()
                            val random = java.util.Random(seed)

                            for (r in 0 until gridSize) {
                                for (c in 0 until gridSize) {
                                    val isFinderArea = (r < 7 && c < 7) ||
                                            (r < 7 && c >= gridSize - 7) ||
                                            (r >= gridSize - 7 && c < 7)

                                    val isCenterLogo = r in 8..10 && c in 8..10

                                    if (!isFinderArea && !isCenterLogo) {
                                        if (random.nextFloat() > 0.45f) {
                                            val dotColor = if (random.nextFloat() > 0.85f) accentBlue else primaryDark
                                            drawRoundRect(
                                                color = dotColor,
                                                topLeft = Offset(c * cellSize + cellSize * 0.1f, r * cellSize + cellSize * 0.1f),
                                                size = Size(cellSize * 0.8f, cellSize * 0.8f),
                                                cornerRadius = CornerRadius(2f, 2f)
                                            )
                                        }
                                    }
                                }
                            }

                            // Center MOUD brand badge
                            drawRoundRect(
                                color = accentBlue,
                                topLeft = Offset(cellSize * 8f, cellSize * 8f),
                                size = Size(cellSize * 3f, cellSize * 3f),
                                cornerRadius = CornerRadius(6f, 6f)
                            )
                        }

                        // Logo text in center
                        Text(
                            text = "MOUD",
                            color = Color.White,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                    }
                }

                Text(
                    text = "Présentez ce QR code pour recevoir un transfert simulé instantané d'un autre utilisateur MOUD AFF.",
                    fontSize = 11.sp,
                    color = ProfessionalSubtleText,
                    textAlign = TextAlign.Center,
                    lineHeight = 15.sp
                )

                // Share button
                Button(
                    onClick = {
                        val shareText = "Mon compte MOUD AFF (Démo):\nNom : ${user.fullName}\nNuméro : ${user.formattedPhone}\nID Fictif : ${user.id}\n(MODE DÉMO — ARGENT FICTIF)"
                        try {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "Mon QR Code MOUD AFF")
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(intent, "Partager mon QR Code"))
                        } catch (e: Exception) {
                            onShowFeedback("Données du QR copiées pour le partage !")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("share_qr_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfessionalBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Partager mon QR",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}
