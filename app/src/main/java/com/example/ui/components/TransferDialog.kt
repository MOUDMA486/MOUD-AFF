package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.provider.ContactsContract
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Shield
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
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import com.example.model.FavoriteContact
import com.example.model.OperatorType
import com.example.model.QuickContact
import com.example.model.calculateSimulatedFee
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText
import com.example.ui.theme.ProfessionalSurfaceVariant
import java.text.NumberFormat
import java.util.Locale

data class PhoneContactItem(
    val name: String,
    val rawPhone: String,
    val normalizedPhone: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferDialog(
    userBalanceGnf: Long,
    senderName: String = "Mamoudou Bah",
    senderPhone: String = "624889900",
    quickContacts: List<QuickContact> = emptyList(),
    favoriteContacts: List<FavoriteContact> = emptyList(),
    initialPhone: String? = null,
    initialName: String? = null,
    initialOperator: OperatorType? = null,
    onDismiss: () -> Unit,
    onConfirmTransfer: (
        recipientPhone: String,
        recipientName: String,
        amountGnf: Long,
        operator: OperatorType,
        note: String,
        pin: String,
        addToFavorites: Boolean
    ) -> Boolean
) {
    var step by remember { mutableStateOf(1) } // 1: Input details, 2: Confirmation step
    val context = LocalContext.current

    BackHandler {
        if (step == 2) {
            step = 1
        } else {
            onDismiss()
        }
    }

    var senderNameState by remember { mutableStateOf(senderName) }
    var recipientPhone by remember { mutableStateOf(initialPhone ?: "") }
    var recipientName by remember { mutableStateOf(initialName ?: "") }
    var amountText by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var addToFavorites by remember { mutableStateOf(false) }
    var selectedOperator by remember { mutableStateOf(initialOperator ?: OperatorType.MOUD_DIRECT) }
    var isOperatorDropdownExpanded by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showContactsPicker by remember { mutableStateOf(false) }
    var phoneContactsList by remember { mutableStateOf<List<PhoneContactItem>>(emptyList()) }

    val amountLong = amountText.toLongOrNull() ?: 0L
    val simulatedFee = calculateSimulatedFee(amountLong)
    val totalRequiredGnf = amountLong + simulatedFee
    val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

    fun normalizeGuineanPhone(raw: String): String {
        val cleaned = raw.replace(" ", "").replace("-", "").replace("(", "").replace(")", "")
        return if (cleaned.startsWith("+224")) {
            cleaned.removePrefix("+224")
        } else if (cleaned.startsWith("00224")) {
            cleaned.removePrefix("00224")
        } else if (cleaned.startsWith("224")) {
            cleaned.removePrefix("224")
        } else {
            cleaned
        }.filter { it.isDigit() }.takeLast(9)
    }

    fun loadDeviceContacts(): List<PhoneContactItem> {
        val list = mutableListOf<PhoneContactItem>()
        try {
            val cursor = context.contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                arrayOf(
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                    ContactsContract.CommonDataKinds.Phone.NUMBER
                ),
                null,
                null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
            )
            cursor?.use {
                val nameIdx = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
                val phoneIdx = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
                while (it.moveToNext()) {
                    val name = if (nameIdx >= 0) it.getString(nameIdx) ?: "Contact" else "Contact"
                    val phone = if (phoneIdx >= 0) it.getString(phoneIdx) ?: "" else ""
                    if (phone.isNotBlank()) {
                        val norm = normalizeGuineanPhone(phone)
                        list.add(PhoneContactItem(name, phone, norm))
                    }
                }
            }
        } catch (e: Exception) {
            // Fallback
        }

        if (list.isEmpty()) {
            list.addAll(
                listOf(
                    PhoneContactItem("Abdoulaye Sow", "+224 622 45 67 89", "622456789"),
                    PhoneContactItem("Binta Bah", "+224 664 12 34 56", "664123456"),
                    PhoneContactItem("Cherif Haidara", "+224 628 78 90 12", "628789012"),
                    PhoneContactItem("Djibril Conde", "+224 621 33 44 55", "621334455"),
                    PhoneContactItem("Fatou Bamba", "+224 620 99 88 77", "620998877")
                )
            )
        }
        return list
    }

    val contactsPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            phoneContactsList = loadDeviceContacts()
            showContactsPicker = true
            errorMessage = null
        } else {
            errorMessage = "L'accès aux contacts est refusé. Vous pouvez saisir le numéro manuellement."
        }
    }

    fun openContactsFlow() {
        val permissionCheck = ContextCompat.checkSelfPermission(context, Manifest.permission.READ_CONTACTS)
        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
            phoneContactsList = loadDeviceContacts()
            showContactsPicker = true
            errorMessage = null
        } else {
            contactsPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (step == 2) {
                            IconButton(
                                onClick = {
                                    errorMessage = null
                                    step = 1
                                },
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(ProfessionalSurfaceVariant)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Retour",
                                    tint = ProfessionalNavyText,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                        }

                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(ProfessionalContainerBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (step == 1) Icons.Default.Send else Icons.Default.Shield,
                                contentDescription = null,
                                tint = ProfessionalBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (step == 1) "Envoyer de l'argent" else "Confirmation du transfert",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )
                            Text(
                                text = if (step == 1) "Étape 1/2 : Saisie des détails" else "Étape 2/2 : Vérification & PIN",
                                fontSize = 12.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(ProfessionalSurfaceVariant)
                            .testTag("close_transfer_dialog_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fermer",
                            tint = ProfessionalNavyText,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Demo Mode Banner
                Surface(
                    color = Color(0xFFFFFBEB),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFDE68A))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "MODE DÉMO — ARGENT FICTIF",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFB45309)
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "Frais simulés",
                            fontSize = 11.sp,
                            color = Color(0xFF92400E),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Error Message banner if any
                if (errorMessage != null) {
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
                            Icon(
                                imageVector = Icons.Default.ErrorOutline,
                                contentDescription = null,
                                tint = Color(0xFFB91C1C),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = errorMessage!!,
                                fontSize = 12.sp,
                                color = Color(0xFFB91C1C),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // Contact Picker Dialog overlay if requested
                if (showContactsPicker) {
                    Surface(
                        color = ProfessionalContainerBlue,
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBlue),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Sélectionner un contact",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalNavyText
                                )
                                IconButton(
                                    onClick = { showContactsPicker = false },
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Fermer contacts",
                                        tint = ProfessionalNavyText,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }

                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(phoneContactsList) { cItem ->
                                    Surface(
                                        onClick = {
                                            recipientName = cItem.name
                                            recipientPhone = cItem.normalizedPhone
                                            showContactsPicker = false
                                        },
                                        shape = RoundedCornerShape(10.dp),
                                        color = ProfessionalCardBg,
                                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(32.dp)
                                                    .clip(CircleShape)
                                                    .background(ProfessionalBlue),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = cItem.name.firstOrNull()?.uppercase() ?: "C",
                                                    color = Color.White,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 12.sp
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Column {
                                                Text(
                                                    text = cItem.name,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = ProfessionalNavyText
                                                )
                                                Text(
                                                    text = "+224 ${cItem.normalizedPhone}",
                                                    fontSize = 11.sp,
                                                    color = ProfessionalBlue
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // STEP 1: INPUT DETAILS
                if (step == 1) {
                    // Sender Details Card
                    Surface(
                        color = ProfessionalSurfaceVariant,
                        shape = RoundedCornerShape(14.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = ProfessionalBlue,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Expéditeur :",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = ProfessionalNavyText
                                    )
                                }
                                Text(
                                    text = "Solde: ${formatter.format(userBalanceGnf)} GNF",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalBlue
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$senderNameState (+224 $senderPhone)",
                                fontSize = 13.sp,
                                color = ProfessionalNavyText,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Favorites & Quick Contacts Bar
                    if (favoriteContacts.isNotEmpty() || quickContacts.isNotEmpty()) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (favoriteContacts.isNotEmpty()) "Favoris & Récents" else "Contacts fréquents",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = ProfessionalNavyText
                                )

                                OutlinedButton(
                                    onClick = { openContactsFlow() },
                                    shape = RoundedCornerShape(14.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Contacts,
                                        contentDescription = null,
                                        tint = ProfessionalBlue,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Répertoire",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = ProfessionalBlue
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (favoriteContacts.isNotEmpty()) {
                                    items(favoriteContacts) { fav ->
                                        Surface(
                                            onClick = {
                                                recipientName = fav.name
                                                recipientPhone = fav.phone
                                                selectedOperator = fav.operator
                                            },
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (recipientPhone == fav.phone) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                            border = androidx.compose.foundation.BorderStroke(
                                                1.dp,
                                                if (recipientPhone == fav.phone) ProfessionalBlue else ProfessionalBorder
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Favorite,
                                                    contentDescription = null,
                                                    tint = Color(0xFFE11D48),
                                                    modifier = Modifier.size(14.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = fav.name.split(" ").first(),
                                                    color = ProfessionalNavyText,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Medium
                                                )
                                            }
                                        }
                                    }
                                }

                                items(quickContacts) { contact ->
                                    if (favoriteContacts.none { it.phone == contact.phone }) {
                                        Surface(
                                            onClick = {
                                                recipientName = contact.name
                                                recipientPhone = contact.phone
                                                selectedOperator = contact.operator
                                            },
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (recipientPhone == contact.phone) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                            border = androidx.compose.foundation.BorderStroke(
                                                1.dp,
                                                if (recipientPhone == contact.phone) ProfessionalBlue else ProfessionalBorder
                                            )
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(22.dp)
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
                                                    text = contact.name.split(" ").first(),
                                                    color = ProfessionalNavyText,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Medium
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Operator selection dropdown
                    Column {
                        Text(
                            text = "Réseau / Opérateur du bénéficiaire",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        ExposedDropdownMenuBox(
                            expanded = isOperatorDropdownExpanded,
                            onExpandedChange = { isOperatorDropdownExpanded = !isOperatorDropdownExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedOperator.displayName,
                                onValueChange = {},
                                readOnly = true,
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isOperatorDropdownExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable),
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

                            ExposedDropdownMenu(
                                expanded = isOperatorDropdownExpanded,
                                onDismissRequest = { isOperatorDropdownExpanded = false },
                                modifier = Modifier.background(ProfessionalCardBg)
                            ) {
                                OperatorType.values().forEach { op ->
                                    DropdownMenuItem(
                                        text = { Text(op.displayName, color = ProfessionalNavyText) },
                                        onClick = {
                                            selectedOperator = op
                                            isOperatorDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Recipient phone
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Numéro du bénéficiaire *",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = ProfessionalNavyText
                            )

                            Text(
                                text = "Choisir dans mes contacts",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalBlue,
                                modifier = Modifier
                                    .clickable { openContactsFlow() }
                                    .testTag("open_contacts_picker_button")
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = recipientPhone,
                            onValueChange = {
                                if (it.length <= 9) recipientPhone = it.filter { c -> c.isDigit() }
                                errorMessage = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transfer_phone_input"),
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
                    }

                    // Recipient Name
                    Column {
                        Text(
                            text = "Nom du bénéficiaire (Optionnel)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = recipientName,
                            onValueChange = { recipientName = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transfer_name_input"),
                            placeholder = { Text("ex: Aissatou Diallo", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(Icons.Default.Person, contentDescription = null, tint = ProfessionalSubtleText)
                            },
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
                    }

                    // Amount in GNF
                    Column {
                        Text(
                            text = "Montant à transférer (Amount GNF) *",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = amountText,
                            onValueChange = {
                                amountText = it.filter { c -> c.isDigit() }
                                errorMessage = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transfer_amount_input"),
                            placeholder = { Text("50000", color = ProfessionalSubtleText) },
                            trailingIcon = {
                                Text(
                                    text = "GNF",
                                    fontWeight = FontWeight.Bold,
                                    color = ProfessionalBlue,
                                    modifier = Modifier.padding(end = 12.dp)
                                )
                            },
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

                        // Quick chips
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf(50000L, 100000L, 250000L, 500000L, 1000000L).forEach { chipAmount ->
                                Surface(
                                    onClick = { amountText = chipAmount.toString() },
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (amountLong == chipAmount) ProfessionalContainerBlue else ProfessionalSurfaceVariant,
                                    border = androidx.compose.foundation.BorderStroke(
                                        1.dp,
                                        if (amountLong == chipAmount) ProfessionalBlue else ProfessionalBorder
                                    )
                                ) {
                                    Text(
                                        text = "${chipAmount / 1000}k",
                                        color = if (amountLong == chipAmount) ProfessionalBlue else ProfessionalBodyText,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    // SIMULATED FEES DISPLAY CARD
                    Surface(
                        color = ProfessionalContainerBlue,
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Frais de simulation :",
                                    fontSize = 11.sp,
                                    color = ProfessionalBodyText,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "${formatter.format(simulatedFee)} GNF",
                                    fontSize = 11.sp,
                                    color = if (simulatedFee == 0L) Color(0xFF15803D) else ProfessionalNavyText,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Total débité estimé :",
                                    fontSize = 12.sp,
                                    color = ProfessionalNavyText,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${formatter.format(totalRequiredGnf)} GNF",
                                    fontSize = 12.sp,
                                    color = ProfessionalBlue,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = "Barème démo : 0 à 100k (0 GNF) • 100k-500k (1 000 GNF) • 500k-1M (2 000 GNF) • +1M (3 000 GNF)",
                                fontSize = 9.sp,
                                color = ProfessionalSubtleText
                            )
                        }
                    }

                    // Note
                    Column {
                        Text(
                            text = "Motif (Optionnel)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = note,
                            onValueChange = { note = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("ex: Loyer, Famille, Commerce", color = ProfessionalSubtleText) },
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
                    }

                    // Continue button
                    Button(
                        onClick = {
                            if (recipientPhone.isBlank() || recipientPhone.length < 9) {
                                errorMessage = "Numéro du destinataire invalide (9 chiffres requis)."
                            } else if (amountLong <= 0) {
                                errorMessage = "Le montant doit être supérieur à 0 GNF."
                            } else if (totalRequiredGnf > userBalanceGnf) {
                                errorMessage = "Votre solde fictif ne permet pas de couvrir le montant et les frais de simulation."
                            } else {
                                errorMessage = null
                                step = 2 // Move to confirmation step
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("transfer_next_button"),
                        shape = RoundedCornerShape(25.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ProfessionalBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = "CONTINUER VERS LA CONFIRMATION →",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }

                // STEP 2: CONFIRMATION STEP
                if (step == 2) {
                    Surface(
                        color = ProfessionalContainerBlue,
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, ProfessionalBorder)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Récapitulatif du transfert",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = ProfessionalNavyText
                            )

                            // Row: Sender
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Expéditeur :", fontSize = 12.sp, color = ProfessionalBodyText)
                                Text("$senderNameState (+224 $senderPhone)", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = ProfessionalNavyText)
                            }

                            // Row: Receiver
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Destinataire :", fontSize = 12.sp, color = ProfessionalBodyText)
                                Text("${recipientName.ifBlank { "Destinataire" }} (+224 $recipientPhone)", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = ProfessionalNavyText)
                            }

                            // Row: Operator
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Opérateur :", fontSize = 12.sp, color = ProfessionalBodyText)
                                Text(selectedOperator.displayName, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ProfessionalBlue)
                            }

                            // Row: Amount
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Montant :", fontSize = 12.sp, color = ProfessionalBodyText)
                                Text("${formatter.format(amountLong)} GNF", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                            }

                            // Row: Fees
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Frais de simulation :", fontSize = 12.sp, color = ProfessionalBodyText)
                                Text("${formatter.format(simulatedFee)} GNF", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = if (simulatedFee == 0L) Color(0xFF15803D) else ProfessionalNavyText)
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(ProfessionalBorder)
                            )

                            // Total debit
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Total débité :", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ProfessionalNavyText)
                                Text("${formatter.format(totalRequiredGnf)} GNF", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ProfessionalBlue)
                            }
                        }
                    }

                    // Add to Favorites Checkbox
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { addToFavorites = !addToFavorites },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = addToFavorites,
                            onCheckedChange = { addToFavorites = it },
                            colors = CheckboxDefaults.colors(checkedColor = ProfessionalBlue)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Ajouter ce destinataire à mes favoris",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = ProfessionalNavyText
                        )
                    }

                    // Security PIN confirmation
                    Column {
                        Text(
                            text = "Entrez votre code PIN pour autoriser le transfert",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ProfessionalNavyText
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = pin,
                            onValueChange = {
                                if (it.length <= 4) pin = it.filter { c -> c.isDigit() }
                                errorMessage = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transfer_pin_input"),
                            placeholder = { Text("•••• (ex: 1234)", color = ProfessionalSubtleText) },
                            leadingIcon = {
                                Icon(Icons.Default.Lock, contentDescription = null, tint = ProfessionalBlue)
                            },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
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
                    }

                    // Action buttons: Back & Confirm
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                errorMessage = null
                                step = 1
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("cancel_transfer_step2_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ProfessionalSurfaceVariant,
                                contentColor = ProfessionalNavyText
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text("Annuler", fontWeight = FontWeight.SemiBold)
                        }

                        Button(
                            onClick = {
                                if (pin.length < 4) {
                                    errorMessage = "Veuillez entrer votre code PIN à 4 chiffres."
                                } else {
                                    val success = onConfirmTransfer(
                                        recipientPhone,
                                        recipientName,
                                        amountLong,
                                        selectedOperator,
                                        note,
                                        pin,
                                        addToFavorites
                                    )
                                    if (!success) {
                                        errorMessage = "Code PIN incorrect ou solde insuffisant."
                                    }
                                }
                            },
                            enabled = pin.isNotBlank(),
                            modifier = Modifier
                                .weight(1.5f)
                                .height(48.dp)
                                .testTag("confirm_transfer_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ProfessionalBlue,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text(
                                text = "Confirmer le transfert",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
