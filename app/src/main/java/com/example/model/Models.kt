package com.example.model

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Règle de tarification simulée pour le prototype MOUD AFF :
 * - 0 à 100 000 GNF -> 0 GNF
 * - 100 001 à 500 000 GNF -> 1 000 GNF
 * - 500 001 à 1 000 000 GNF -> 2 000 GNF
 * - Plus de 1 000 000 GNF -> 3 000 GNF
 */
fun calculateSimulatedFee(amountGnf: Long): Long {
    return when {
        amountGnf <= 0L -> 0L
        amountGnf <= 100_000L -> 0L
        amountGnf <= 500_000L -> 1_000L
        amountGnf <= 1_000_000L -> 2_000L
        else -> 3_000L
    }
}

enum class TransactionType(val label: String) {
    SEND("Transfert"),
    RECEIVE("Réception"),
    DEPOSIT("Recharge"),
    WITHDRAWAL("Retrait Guichet"),
    BILL_PAYMENT("Paiement Facture / Marchand"),
    CRYPTO_SWAP("Conversion Crypto")
}

enum class OperatorType(val displayName: String, val codePrefix: String) {
    MOUD_DIRECT("MOUD Direct", "MOUD"),
    ORANGE_MONEY("Orange Money Guinée", "OM-GN"),
    MTN_MOMO("MTN Mobile Money", "MTN-GN"),
    MOOV_MONEY("Moov Money", "MOOV-GN"),
    BANQUE_GUINEE("Virement Bancaire (Guinée)", "BNK-GN"),
    CRYPTO_PAY("Paiement Crypto Démo", "CRYPTO")
}

enum class CryptoCurrency(
    val symbol: String,
    val fullName: String,
    val network: String,
    val exchangeRateGnf: Double,
    val iconColorHex: Long
) {
    BTC("BTC", "Bitcoin", "Bitcoin Mainnet", 580_000_000.0, 0xFFF7931A),
    ETH("ETH", "Ethereum", "Ethereum ERC-20", 30_000_000.0, 0xFF627EEA),
    USDT("USDT", "Tether USD", "TRON TRC-20", 8_650.0, 0xFF26A17B),
    BNB("BNB", "BNB Chain", "BNB Smart Chain (BEP-20)", 5_200_000.0, 0xFFF3BA2F),
    SOL("SOL", "Solana", "Solana Mainnet", 1_450_000.0, 0xFF14F195)
}

data class CryptoAssetBalance(
    val crypto: CryptoCurrency,
    val balance: Double,
    val depositAddress: String
) {
    val estimatedGnfValue: Long
        get() = (balance * crypto.exchangeRateGnf).toLong()

    val formattedBalance: String
        get() = String.format(Locale.US, if (crypto == CryptoCurrency.USDT) "%.2f" else "%.4f", balance)

    val formattedGnfValue: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(estimatedGnfValue)} GNF"
        }
}

enum class CryptoTxType(val label: String) {
    BUY("Achat (GNF → Crypto)"),
    SELL("Vente (Crypto → GNF)"),
    SEND("Envoi Crypto"),
    RECEIVE("Réception Crypto")
}

data class CryptoTransaction(
    val id: String = UUID.randomUUID().toString(),
    val type: CryptoTxType,
    val crypto: CryptoCurrency,
    val cryptoAmount: Double,
    val gnfAmount: Long,
    val destinationOrSender: String,
    val timestamp: Long = System.currentTimeMillis(),
    val txHash: String = "0x" + UUID.randomUUID().toString().replace("-", "").take(16),
    val feeGnf: Long = 0L
) {
    val formattedCryptoAmount: String
        get() {
            val sign = if (type == CryptoTxType.BUY || type == CryptoTxType.RECEIVE) "+" else "-"
            val formatted = String.format(Locale.US, if (crypto == CryptoCurrency.USDT) "%.2f" else "%.4f", cryptoAmount)
            return "$sign$formatted ${crypto.symbol}"
        }

    val formattedGnf: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(gnfAmount)} GNF"
        }

    val formattedDate: String
        get() {
            val sdf = SimpleDateFormat("dd MMM yyyy 'à' HH:mm", Locale.FRENCH)
            return sdf.format(Date(timestamp))
        }
}

data class Transaction(
    val id: String,
    val type: TransactionType,
    val amountGnf: Long,
    val feeGnf: Long = 0L,
    val recipientName: String,
    val recipientPhone: String,
    val senderName: String,
    val operator: OperatorType,
    val timestamp: Long = System.currentTimeMillis(),
    val referenceCode: String,
    val note: String = "",
    val isSuccess: Boolean = true
) {
    val totalGnf: Long
        get() = if (type == TransactionType.SEND) amountGnf + feeGnf else amountGnf

    val formattedAmount: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            val sign = when (type) {
                TransactionType.SEND, TransactionType.BILL_PAYMENT, TransactionType.WITHDRAWAL -> "-"
                TransactionType.RECEIVE, TransactionType.DEPOSIT, TransactionType.CRYPTO_SWAP -> "+"
            }
            return "$sign${formatter.format(amountGnf)} GNF"
        }

    val formattedFee: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(feeGnf)} GNF"
        }

    val formattedTotal: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(totalGnf)} GNF"
        }

    val formattedDate: String
        get() {
            val sdf = SimpleDateFormat("dd MMM yyyy 'à' HH:mm", Locale.FRENCH)
            return sdf.format(Date(timestamp))
        }
}

data class UserAccount(
    val id: String = "MOUD-USR-78921",
    val fullName: String = "Mamoudou Bah",
    val phone: String = "624889900",
    val city: String = "Conakry (Kaloum)",
    val balanceGnf: Long = 2500000L,
    val pinCode: String = "1234",
    val isVerified: Boolean = true
) {
    val formattedPhone: String
        get() {
            val raw = phone.replace(" ", "")
            return if (raw.length == 9) {
                "+224 ${raw.substring(0, 3)} ${raw.substring(3, 5)} ${raw.substring(5, 7)} ${raw.substring(7, 9)}"
            } else {
                "+224 $raw"
            }
        }

    val formattedBalance: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(balanceGnf)} GNF"
        }
}

enum class NotificationType {
    TRANSFER,
    RECEIVE,
    DEPOSIT,
    REQUEST,
    PROFILE,
    SECURITY,
    SYSTEM
}

enum class RequestStatus(val label: String) {
    PENDING("EN ATTENTE"),
    ACCEPTED("ACCEPTÉE — SIMULATION"),
    REJECTED("REFUSÉE"),
    CANCELLED("ANNULÉE")
}

data class MoneyRequest(
    val id: String = UUID.randomUUID().toString(),
    val requesterName: String,
    val requesterPhone: String,
    val targetName: String,
    val targetPhone: String,
    val amountGnf: Long,
    val note: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val status: RequestStatus = RequestStatus.PENDING,
    val referenceCode: String = "REQ-${UUID.randomUUID().toString().take(6).uppercase()}",
    val isIncoming: Boolean = false
) {
    val formattedAmount: String
        get() {
            val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
            return "${formatter.format(amountGnf)} GNF"
        }

    val formattedDate: String
        get() {
            val sdf = SimpleDateFormat("dd MMM yyyy 'à' HH:mm", Locale.FRENCH)
            return sdf.format(Date(timestamp))
        }
}

data class FavoriteContact(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val phone: String,
    val operator: OperatorType = OperatorType.MOUD_DIRECT,
    val fakeId: String = "MOUD-${UUID.randomUUID().toString().take(5).uppercase()}",
    val initials: String = name.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("").uppercase()
)

enum class AppThemeMode(val displayName: String) {
    SYSTEM("Système"),
    LIGHT("Clair"),
    DARK("Sombre")
}

data class AppNotification(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val type: NotificationType = NotificationType.SYSTEM,
    val isRead: Boolean = false,
    val transactionId: String? = null
) {
    val formattedTime: String
        get() {
            val sdf = SimpleDateFormat("dd MMM yyyy 'à' HH:mm", Locale.FRENCH)
            return sdf.format(Date(timestamp))
        }

    val formattedDate: String
        get() = formattedTime
}

data class QuickContact(
    val id: String,
    val name: String,
    val phone: String,
    val operator: OperatorType,
    val initials: String
)

sealed class Screen {
    object Welcome : Screen()
    object Login : Screen()
    object Register : Screen()
    object MainApp : Screen()
}

enum class MainTab {
    HOME,
    HISTORY,
    SERVICES,
    PROFILE
}
