package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WarningAmber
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.core.content.ContextCompat
import com.example.model.OperatorType
import com.example.model.QuickContact
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBlueDark
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant

data class ScannedUserData(
    val fullName: String,
    val phone: String,
    val userId: String,
    val status: String = "Compte MOUD AFF démo",
    val operator: OperatorType = OperatorType.MOUD_DIRECT
)

@Composable
fun QrScannerDialog(
    quickContacts: List<QuickContact>,
    onDismiss: () -> Unit,
    onProceedToTransfer: (phone: String, name: String, operator: OperatorType) -> Unit
) {
    BackHandler(onBack = onDismiss)
    val context = LocalContext.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    var permissionRequested by remember { mutableStateOf(false) }
    var permissionDeniedMessage by remember { mutableStateOf<String?>(null) }
    var scannedUser by remember { mutableStateOf<ScannedUserData?>(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
        permissionRequested = true
        if (!isGranted) {
            permissionDeniedMessage = "L'accès à la caméra est nécessaire pour scanner un QR code. Vous pouvez sélectionner un profil démo ci-dessous pour tester."
        } else {
            permissionDeniedMessage = null
        }
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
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
                                imageVector = Icons.Default.QrCodeScanner,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Scanner un QR Code",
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
                            .testTag("close_qr_scanner_button")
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

                if (scannedUser == null) {
                    // Scanner view finder
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF041624))
                            .border(2.dp, ProfessionalBlue, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                imageVector = if (hasCameraPermission) Icons.Default.CameraAlt else Icons.Default.WarningAmber,
                                contentDescription = null,
                                tint = if (hasCameraPermission) Color(0xFF60A5FA) else Color(0xFFFBBF24),
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (hasCameraPermission) "Visez le QR code d'un utilisateur MOUD AFF" else "Permission Caméra Requise",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                            if (!hasCameraPermission) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = permissionDeniedMessage ?: "L'accès à la caméra est nécessaire pour scanner un QR code.",
                                    color = Color(0xFFD1D5DB),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Demo QR codes picker to easily test on simulator
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Ou simuler le scan d'un profil démo :",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(quickContacts) { contact ->
                                Surface(
                                    onClick = {
                                        scannedUser = ScannedUserData(
                                            fullName = contact.name,
                                            phone = contact.phone,
                                            userId = "MOUD-USR-${(1000..9999).random()}",
                                            status = "Compte MOUD AFF démo",
                                            operator = contact.operator
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    color = ProfessionalContainerBlue,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                                    modifier = Modifier.testTag("scan_demo_contact_${contact.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(ProfessionalBlue),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = contact.initials,
                                                color = Color.White,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = contact.name.split(" ").firstOrNull() ?: contact.name,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = ProfessionalNavyText
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // SCANNED USER IDENTIFIED CARD
                    Surface(
                        color = ProfessionalContainerBlue,
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBlue),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = scannedUser!!.fullName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString(""),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp
                                )
                            }

                            Text(
                                text = scannedUser!!.fullName,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )

                            Text(
                                text = "+224 ${scannedUser!!.phone}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalBlue
                            )

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Verified,
                                    contentDescription = null,
                                    tint = Color(0xFF16A34A),
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = scannedUser!!.status,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF15803D)
                                )
                            }

                            Text(
                                text = "ID Fictif : ${scannedUser!!.userId}",
                                fontSize = 10.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    // Action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { scannedUser = null },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(24.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                        ) {
                            Text("Re-scanner", color = ProfessionalNavyText, fontSize = 12.sp)
                        }

                        Button(
                            onClick = {
                                onDismiss()
                                onProceedToTransfer(
                                    scannedUser!!.phone,
                                    scannedUser!!.fullName,
                                    scannedUser!!.operator
                                )
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .height(48.dp)
                                .testTag("send_to_scanned_user_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ProfessionalBlue,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Envoyer de l'argent",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
