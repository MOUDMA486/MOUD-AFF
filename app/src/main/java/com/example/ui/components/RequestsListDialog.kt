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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.MoneyRequest
import com.example.model.RequestStatus
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.SuccessGreen

@Composable
fun RequestsListDialog(
    requests: List<MoneyRequest>,
    onDismiss: () -> Unit,
    onOpenNewRequest: () -> Unit,
    onAcceptRequest: (requestId: String) -> Unit,
    onRejectRequest: (requestId: String) -> Unit,
    onCancelRequest: (requestId: String) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("TOUT") }
    var searchQuery by remember { mutableStateOf("") }
    var requestToCancel by remember { mutableStateOf<MoneyRequest?>(null) }
    var requestToAccept by remember { mutableStateOf<MoneyRequest?>(null) }

    val filteredRequests = requests.filter { req ->
        val matchesTab = when (selectedFilter) {
            "EN ATTENTE" -> req.status == RequestStatus.PENDING
            "REÇUES" -> req.isIncoming
            "ENVOYÉES" -> !req.isIncoming
            else -> true
        }

        val matchesSearch = if (searchQuery.isBlank()) true else {
            val q = searchQuery.trim().lowercase()
            req.requesterName.lowercase().contains(q) ||
            req.targetName.lowercase().contains(q) ||
            req.requesterPhone.contains(q) ||
            req.targetPhone.contains(q) ||
            req.referenceCode.lowercase().contains(q) ||
            req.note.lowercase().contains(q) ||
            req.amountGnf.toString().contains(q) ||
            req.status.label.lowercase().contains(q)
        }

        matchesTab && matchesSearch
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .height(640.dp)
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
                                imageVector = Icons.Default.RequestQuote,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Mes Demandes d'Argent",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = "${requests.size} demande(s) enregistrée(s)",
                                fontSize = 11.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onOpenNewRequest,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(ProfessionalBlue)
                                .testTag("requests_dialog_add_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Nouvelle demande",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF1F5F9))
                                .testTag("requests_dialog_close_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Fermer",
                                tint = ProfessionalSubtleText,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("requests_search_input"),
                    placeholder = { Text("Rechercher nom, montant, statut...", color = ProfessionalSubtleText, fontSize = 12.sp) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Effacer",
                                    tint = ProfessionalSubtleText,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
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

                Spacer(modifier = Modifier.height(10.dp))

                // Filter Tabs
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val filterTabs = listOf("TOUT", "EN ATTENTE", "REÇUES", "ENVOYÉES")
                    items(filterTabs) { tab ->
                        Surface(
                            onClick = { selectedFilter = tab },
                            shape = RoundedCornerShape(12.dp),
                            color = if (selectedFilter == tab) ProfessionalBlue else Color(0xFFF1F5F9),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (selectedFilter == tab) ProfessionalBlue else ProfessionalBorder
                            )
                        ) {
                            Text(
                                text = tab,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (selectedFilter == tab) Color.White else ProfessionalNavyText,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Requests List
                if (filteredRequests.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.RequestQuote,
                                contentDescription = null,
                                tint = ProfessionalSubtleText.copy(alpha = 0.5f),
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (searchQuery.isNotEmpty()) "Aucun résultat pour '$searchQuery'" else "Aucune demande pour le moment.",
                                color = ProfessionalSubtleText,
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(filteredRequests) { req ->
                            MoneyRequestCard(
                                request = req,
                                onAccept = { requestToAccept = req },
                                onReject = { onRejectRequest(req.id) },
                                onCancel = { requestToCancel = req }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Bottom New Request Action
                Button(
                    onClick = onOpenNewRequest,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("requests_bottom_new_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ProfessionalBlue)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "FAIRE UNE NOUVELLE DEMANDE",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }

    // Cancel Request Confirmation Dialog
    if (requestToCancel != null) {
        val req = requestToCancel!!
        AlertDialog(
            onDismissRequest = { requestToCancel = null },
            title = {
                Text(text = "Annuler la demande ?", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            },
            text = {
                Text(
                    text = "Voulez-vous vraiment annuler votre demande de ${req.formattedAmount} adressée à ${req.targetName} ?",
                    fontSize = 13.sp,
                    color = ProfessionalBodyText
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onCancelRequest(req.id)
                        requestToCancel = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) {
                    Text("Oui, Annuler", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { requestToCancel = null }) {
                    Text("Non", color = ProfessionalSubtleText, fontSize = 12.sp)
                }
            }
        )
    }

    // Accept Request Simulation Confirmation Dialog
    if (requestToAccept != null) {
        val req = requestToAccept!!
        AlertDialog(
            onDismissRequest = { requestToAccept = null },
            title = {
                Text(text = "Simuler l'acceptation ?", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Vous allez honorer la demande de ${req.requesterName} pour un montant de :",
                        fontSize = 13.sp,
                        color = ProfessionalBodyText
                    )
                    Text(
                        text = req.formattedAmount,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ProfessionalBlue
                    )
                    Text(
                        text = "Motif : ${req.note.ifBlank { "Aucun motif" }}",
                        fontSize = 12.sp,
                        color = ProfessionalSubtleText
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFFFFBEB),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "MODE DÉMO — Votre solde fictif sera débité de ${req.formattedAmount}.",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB45309),
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onAcceptRequest(req.id)
                        requestToAccept = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                ) {
                    Text("Confirmer le transfert", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { requestToAccept = null }) {
                    Text("Annuler", color = ProfessionalSubtleText, fontSize = 12.sp)
                }
            }
        )
    }
}

@Composable
fun MoneyRequestCard(
    request: MoneyRequest,
    onAccept: () -> Unit,
    onReject: () -> Unit,
    onCancel: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, ProfessionalBorder, RoundedCornerShape(16.dp))
            .testTag("request_item_${request.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Row: Direction icon + Name + Amount
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(if (request.isIncoming) Color(0xFFDCFCE7) else Color(0xFFEFF6FF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (request.isIncoming) Icons.Default.CallReceived else Icons.Default.CallMade,
                            contentDescription = null,
                            tint = if (request.isIncoming) Color(0xFF15803D) else ProfessionalBlue,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (request.isIncoming) "De : ${request.requesterName}" else "Vers : ${request.targetName}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = ProfessionalNavyText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (request.isIncoming) "+224 ${request.requesterPhone}" else "+224 ${request.targetPhone}",
                            fontSize = 11.sp,
                            color = ProfessionalSubtleText
                        )
                    }
                }

                Text(
                    text = request.formattedAmount,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (request.isIncoming) Color(0xFF15803D) else ProfessionalNavyText
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Reason and reference
            if (request.note.isNotBlank()) {
                Text(
                    text = "Motif : ${request.note}",
                    fontSize = 12.sp,
                    color = ProfessionalBodyText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            // Bottom line: Date + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = request.formattedDate,
                    fontSize = 10.sp,
                    color = ProfessionalSubtleText
                )

                // Status Badge
                val (badgeBg, badgeTextColor) = when (request.status) {
                    RequestStatus.PENDING -> Color(0xFFFEF3C7) to Color(0xFFB45309)
                    RequestStatus.ACCEPTED -> Color(0xFFDCFCE7) to Color(0xFF15803D)
                    RequestStatus.REJECTED -> Color(0xFFFEE2E2) to Color(0xFFB91C1C)
                    RequestStatus.CANCELLED -> Color(0xFFF1F5F9) to Color(0xFF64748B)
                }

                Surface(
                    color = badgeBg,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = request.status.label,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = badgeTextColor,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }

            // Action Buttons for PENDING requests
            if (request.status == RequestStatus.PENDING) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(ProfessionalBorder)
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (request.isIncoming) {
                    // Accept or Refuse
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onReject,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ErrorRed)
                        ) {
                            Text(text = "Refuser", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = onAccept,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "Accepter", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }
                } else {
                    // Outgoing: Annuler
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = onCancel,
                            modifier = Modifier.height(34.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DeleteOutline,
                                contentDescription = null,
                                tint = ErrorRed,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Annuler la demande", color = ErrorRed, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}
