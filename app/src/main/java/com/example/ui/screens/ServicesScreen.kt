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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.LocalAtm
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ProfessionalBackground
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBodyText
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText

data class GuineaServiceItem(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val icon: ImageVector,
    val iconBgColor: Color
)

@Composable
fun ServicesScreen(
    onOpenBillPayment: (String?) -> Unit,
    onOpenCryptoHub: () -> Unit,
    onOpenWithdrawal: () -> Unit,
    onOpenTransfer: () -> Unit
) {
    val services = listOf(
        GuineaServiceItem("crypto", "Portefeuille Crypto Démo", "BTC, ETH, USDT, BNB, SOL • Swaps & simulations", "CRYPTO", Icons.Default.CurrencyBitcoin, Color(0xFFF7931A)),
        GuineaServiceItem("edg", "Électricité de Guinée (EDG)", "Achat de crédit Kourant & règlement de facture", "FACTURE", Icons.Default.ElectricBolt, Color(0xFFD97706)),
        GuineaServiceItem("seg", "Société des Eaux de Guinée (SEG)", "Règlement des factures d'eau potable", "FACTURE", Icons.Default.WaterDrop, Color(0xFF0284C7)),
        GuineaServiceItem("canal", "Canal+ Guinée", "Réabonnement bouquets TV et formules", "FACTURE", Icons.Default.Tv, Color(0xFFDC2626)),
        GuineaServiceItem("atm", "Retrait d'espèces en Kiosque / Agence", "Retrait en point agréé Kaloum, Madina, Kipé", "CASH", Icons.Default.LocalAtm, Color(0xFF4F46E5)),
        GuineaServiceItem("orange_momo", "Orange Money / Pass Internet", "Recharge crédit, forfaits voix & data", "TÉLÉCOM", Icons.Default.PhoneAndroid, Color(0xFFFF7900)),
        GuineaServiceItem("mtn_momo", "MTN Mobile Money Guinée", "Achat pass MTN et forfaits", "TÉLÉCOM", Icons.Default.PhoneAndroid, Color(0xFFCA8A04)),
        GuineaServiceItem("school", "Frais de Scolarité / Universités", "UGANC, Kofi Annan, Sonfonia, Écoles", "ÉDUCATION", Icons.Default.School, Color(0xFF16A34A)),
        GuineaServiceItem("merchant", "Paiement Marchand Kaloum / Madina", "Règlement direct par code ou QR marchand", "COMMERCE", Icons.Default.Store, ProfessionalBlue),
        GuineaServiceItem("bank", "Virement Bancaire National", "Transfert vers Ecobank, Société Générale, Vista Bank", "BANQUE", Icons.Default.AccountBalance, Color(0xFF4F46E5))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Services & Moyens de paiement",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalNavyText
                )
                Text(
                    text = "Factures, Télécoms, Crypto & Retraits en Guinée",
                    fontSize = 12.sp,
                    color = ProfessionalSubtleText
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(services) { service ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            when (service.id) {
                                "crypto" -> onOpenCryptoHub()
                                "atm" -> onOpenWithdrawal()
                                "bank" -> onOpenTransfer()
                                else -> onOpenBillPayment(service.title)
                            }
                        }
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
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(service.iconBgColor.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = service.icon,
                                    contentDescription = null,
                                    tint = service.iconBgColor,
                                    modifier = Modifier.size(22.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = service.title,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = ProfessionalNavyText
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = service.description,
                                    fontSize = 11.sp,
                                    color = ProfessionalSubtleText,
                                    maxLines = 1
                                )
                            }
                        }

                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = ProfessionalSubtleText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
