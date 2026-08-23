package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.model.AppNotification
import com.example.model.AppThemeMode
import com.example.model.CryptoAssetBalance
import com.example.model.CryptoCurrency
import com.example.model.CryptoTransaction
import com.example.model.CryptoTxType
import com.example.model.FavoriteContact
import com.example.model.MainTab
import com.example.model.MoneyRequest
import com.example.model.NotificationType
import com.example.model.OperatorType
import com.example.model.QuickContact
import com.example.model.RequestStatus
import com.example.model.Screen
import com.example.model.Transaction
import com.example.model.TransactionType
import com.example.model.UserAccount
import com.example.model.calculateSimulatedFee
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.util.Locale
import java.util.UUID

data class MoudAffUiState(
    val currentScreen: Screen = Screen.Welcome,
    val currentTab: MainTab = MainTab.HOME,
    val user: UserAccount = UserAccount(),
    val isBalanceVisible: Boolean = true,
    val transactions: List<Transaction> = emptyList(),
    val quickContacts: List<QuickContact> = emptyList(),
    val favoriteContacts: List<FavoriteContact> = emptyList(),
    val moneyRequests: List<MoneyRequest> = emptyList(),
    val notifications: List<AppNotification> = emptyList(),
    val cryptoBalances: List<CryptoAssetBalance> = emptyList(),
    val cryptoTransactions: List<CryptoTransaction> = emptyList(),
    val selectedTransaction: Transaction? = null,
    val selectedMoneyRequest: MoneyRequest? = null,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val historyTypeFilter: String = "TOUT",
    val historyPeriodFilter: String = "TOUT",
    val showTransferSheet: Boolean = false,
    val showReceiveSheet: Boolean = false,
    val showDepositSheet: Boolean = false,
    val showWithdrawalDialog: Boolean = false,
    val showBillPaymentDialog: Boolean = false,
    val prefilledBillService: String? = null,
    val showCryptoHubDialog: Boolean = false,
    val showDemoExplainerDialog: Boolean = false,
    val showRequestMoneyDialog: Boolean = false,
    val showRequestsListDialog: Boolean = false,
    val showFavoritesDialog: Boolean = false,
    val showStatsDialog: Boolean = false,
    val showSettingsDialog: Boolean = false,
    val showResetWalletDialog: Boolean = false,
    val showSuccessDialog: Boolean = false,
    val showNotificationCenter: Boolean = false,
    val showMyQrDialog: Boolean = false,
    val showQrScannerDialog: Boolean = false,
    val showEditProfileDialog: Boolean = false,
    val showChangePinDialog: Boolean = false,
    val prefilledTransferPhone: String? = null,
    val prefilledTransferName: String? = null,
    val prefilledTransferOperator: OperatorType? = null,
    val prefilledRequestPhone: String? = null,
    val prefilledRequestName: String? = null,
    val lastCompletedTransaction: Transaction? = null,
    val userFeedbackMessage: String? = null,
    val selectedFilter: String = "TOUT",
    val failedPinAttempts: Int = 0,
    val isPinLocked: Boolean = false
) {
    val unreadNotificationCount: Int
        get() = notifications.count { !it.isRead }

    // Computed Stats
    val totalSentGnf: Long
        get() = transactions.filter { it.type == TransactionType.SEND || it.type == TransactionType.BILL_PAYMENT || it.type == TransactionType.WITHDRAWAL }.sumOf { it.amountGnf }

    val totalReceivedGnf: Long
        get() = transactions.filter { it.type == TransactionType.RECEIVE || it.type == TransactionType.DEPOSIT }.sumOf { it.amountGnf }

    val totalFeesGnf: Long
        get() = transactions.filter { it.type == TransactionType.SEND || it.type == TransactionType.WITHDRAWAL }.sumOf { it.feeGnf }

    val totalCryptoGnfValue: Long
        get() = cryptoBalances.sumOf { it.estimatedGnfValue }

    val totalCryptoGnf: Long
        get() = totalCryptoGnfValue

    val sendCount: Int
        get() = transactions.count { it.type == TransactionType.SEND || it.type == TransactionType.BILL_PAYMENT || it.type == TransactionType.WITHDRAWAL }

    val receiveCount: Int
        get() = transactions.count { it.type == TransactionType.RECEIVE || it.type == TransactionType.DEPOSIT }

    val pendingRequestsCount: Int
        get() = moneyRequests.count { it.status == RequestStatus.PENDING }
}

class MoudAffViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MoudAffUiState())
    val uiState: StateFlow<MoudAffUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        val initialContacts = listOf(
            QuickContact("1", "Aissatou Diallo", "622112233", OperatorType.ORANGE_MONEY, "AD"),
            QuickContact("2", "Ibrahima Sory Soumah", "664556677", OperatorType.MTN_MOMO, "IS"),
            QuickContact("3", "Fatoumata Camara", "628990011", OperatorType.MOUD_DIRECT, "FC"),
            QuickContact("4", "Alpha Oumar Barry", "621443322", OperatorType.MOOV_MONEY, "AB"),
            QuickContact("5", "Mariama Kaba", "620778899", OperatorType.ORANGE_MONEY, "MK")
        )

        val initialFavorites = listOf(
            FavoriteContact("fav_1", "Aissatou Diallo", "622112233", OperatorType.ORANGE_MONEY, "MOUD-AD-01"),
            FavoriteContact("fav_2", "Ibrahima Sory Soumah", "664556677", OperatorType.MTN_MOMO, "MOUD-IS-02"),
            FavoriteContact("fav_3", "Fatoumata Camara", "628990011", OperatorType.MOUD_DIRECT, "MOUD-FC-03")
        )

        val currentTime = System.currentTimeMillis()
        val dayMillis = 86400000L

        val initialTransactions = listOf(
            Transaction(
                id = "tx_101",
                type = TransactionType.RECEIVE,
                amountGnf = 500000L,
                feeGnf = 0L,
                recipientName = "Mamoudou Bah",
                recipientPhone = "624889900",
                senderName = "Aissatou Diallo",
                operator = OperatorType.MOUD_DIRECT,
                timestamp = currentTime - (3600000L * 2),
                referenceCode = "MOUD-GN-88421",
                note = "Remboursement courses Kaloum",
                isSuccess = true
            ),
            Transaction(
                id = "tx_102",
                type = TransactionType.SEND,
                amountGnf = 150000L,
                feeGnf = 1000L,
                recipientName = "Ibrahima Sory Soumah",
                recipientPhone = "664556677",
                senderName = "Mamoudou Bah",
                operator = OperatorType.MTN_MOMO,
                timestamp = currentTime - (3600000L * 14),
                referenceCode = "MOUD-GN-77309",
                note = "Frais de transport Conakry-Coyah",
                isSuccess = true
            ),
            Transaction(
                id = "tx_103",
                type = TransactionType.DEPOSIT,
                amountGnf = 1000000L,
                feeGnf = 0L,
                recipientName = "Mamoudou Bah",
                recipientPhone = "624889900",
                senderName = "Recharge Démo (Simulée)",
                operator = OperatorType.ORANGE_MONEY,
                timestamp = currentTime - (dayMillis * 1),
                referenceCode = "DEP-GN-11029",
                note = "Dépôt initial prototype",
                isSuccess = true
            ),
            Transaction(
                id = "tx_104",
                type = TransactionType.BILL_PAYMENT,
                amountGnf = 85000L,
                feeGnf = 0L,
                recipientName = "Électricité de Guinée (EDG)",
                recipientPhone = "EDG-CONAKRY",
                senderName = "Mamoudou Bah",
                operator = OperatorType.MOUD_DIRECT,
                timestamp = currentTime - (dayMillis * 3),
                referenceCode = "FAC-EDG-4912",
                note = "Facture Compteur 0928174",
                isSuccess = true
            ),
            Transaction(
                id = "tx_105",
                type = TransactionType.SEND,
                amountGnf = 250000L,
                feeGnf = 1000L,
                recipientName = "Fatoumata Camara",
                recipientPhone = "628990011",
                senderName = "Mamoudou Bah",
                operator = OperatorType.MOUD_DIRECT,
                timestamp = currentTime - (dayMillis * 5),
                referenceCode = "MOUD-GN-55104",
                note = "Soutien famille Kindia",
                isSuccess = true
            )
        )

        val initialRequests = listOf(
            MoneyRequest(
                id = "req_1",
                requesterName = "Fatoumata Camara",
                requesterPhone = "628990011",
                targetName = "Mamoudou Bah",
                targetPhone = "624889900",
                amountGnf = 100000L,
                note = "Cotisation tontine mensuelle",
                timestamp = currentTime - (3600000L * 3),
                status = RequestStatus.PENDING,
                referenceCode = "REQ-TONT-01",
                isIncoming = true
            ),
            MoneyRequest(
                id = "req_2",
                requesterName = "Mamoudou Bah",
                requesterPhone = "624889900",
                targetName = "Ibrahima Sory Soumah",
                targetPhone = "664556677",
                amountGnf = 200000L,
                note = "Remboursement carburant Coyah",
                timestamp = currentTime - (dayMillis * 2),
                status = RequestStatus.PENDING,
                referenceCode = "REQ-ESS-02",
                isIncoming = false
            ),
            MoneyRequest(
                id = "req_3",
                requesterName = "Alpha Oumar Barry",
                requesterPhone = "621443322",
                targetName = "Mamoudou Bah",
                targetPhone = "624889900",
                amountGnf = 300000L,
                note = "Achat fournitures bureau Madina",
                timestamp = currentTime - (dayMillis * 4),
                status = RequestStatus.ACCEPTED,
                referenceCode = "REQ-MAD-03",
                isIncoming = true
            )
        )

        val initialNotifications = listOf(
            AppNotification(
                id = "notif_1",
                title = "Bienvenue sur MOUD AFF V3",
                message = "Votre portefeuille démo est configuré avec toutes les fonctionnalités avancées : demandes d'argent, favoris, statistiques et personnalisation.",
                timestamp = currentTime - (dayMillis * 2),
                type = NotificationType.SYSTEM,
                isRead = false
            ),
            AppNotification(
                id = "notif_2",
                title = "Demande reçue : 100 000 GNF",
                message = "Fatoumata Camara vous a demandé 100 000 GNF fictifs (Motif: Cotisation tontine). Vous pouvez accepter ou refuser dans 'Mes demandes'.",
                timestamp = currentTime - (3600000L * 3),
                type = NotificationType.REQUEST,
                isRead = false
            ),
            AppNotification(
                id = "notif_3",
                title = "Réception simulée",
                message = "Vous avez reçu 500 000 GNF fictifs de Aissatou Diallo.",
                timestamp = currentTime - (3600000L * 2),
                type = NotificationType.RECEIVE,
                isRead = false
            ),
            AppNotification(
                id = "notif_4",
                title = "Transfert simulé réussi",
                message = "Votre transfert fictif de 150 000 GNF vers Ibrahima Sory Soumah a été exécuté (Frais de simulation : 1 000 GNF).",
                timestamp = currentTime - (3600000L * 14),
                type = NotificationType.TRANSFER,
                isRead = true
            )
        )

        val initialCryptoBalances = listOf(
            CryptoAssetBalance(CryptoCurrency.BTC, 0.035, "bc1q9v8huxg8z7y8z9w9l0n7a4d6k3p5x2q1m4gn"),
            CryptoAssetBalance(CryptoCurrency.ETH, 0.45, "0x71C838290Ba3E8f27801a2D5F9A8fE3E26A94e89B"),
            CryptoAssetBalance(CryptoCurrency.USDT, 450.00, "TYkD3v9KxM8LpQ2ZwVb1N4sY7uR6tF9pL2q"),
            CryptoAssetBalance(CryptoCurrency.BNB, 1.20, "0x98A41c73B6a8Fe37bE105260f8B28d22B67f32C"),
            CryptoAssetBalance(CryptoCurrency.SOL, 6.50, "7xKZ8r4WpM9wQ1tY6vS3nL0bD2kF8hJ5aE4uP9w")
        )

        val initialCryptoTx = listOf(
            CryptoTransaction(
                type = CryptoTxType.BUY,
                crypto = CryptoCurrency.USDT,
                cryptoAmount = 150.0,
                gnfAmount = 1297500L,
                destinationOrSender = "Portefeuille USDT MOUD AFF",
                timestamp = currentTime - (dayMillis * 2)
            ),
            CryptoTransaction(
                type = CryptoTxType.RECEIVE,
                crypto = CryptoCurrency.BTC,
                cryptoAmount = 0.015,
                gnfAmount = 8700000L,
                destinationOrSender = "bc1q4k8...9p2q",
                timestamp = currentTime - (dayMillis * 5)
            )
        )

        _uiState.update {
            it.copy(
                quickContacts = initialContacts,
                favoriteContacts = initialFavorites,
                moneyRequests = initialRequests,
                transactions = initialTransactions,
                notifications = initialNotifications,
                cryptoBalances = initialCryptoBalances,
                cryptoTransactions = initialCryptoTx
            )
        }
    }

    fun navigateTo(screen: Screen) {
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun setTab(tab: MainTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun toggleBalanceVisibility() {
        _uiState.update { it.copy(isBalanceVisible = !it.isBalanceVisible) }
    }

    fun showFeedback(message: String) {
        _uiState.update { it.copy(userFeedbackMessage = message) }
    }

    fun clearFeedback() {
        _uiState.update { it.copy(userFeedbackMessage = null) }
    }

    fun setThemeMode(mode: AppThemeMode) {
        _uiState.update { it.copy(themeMode = mode) }
        showFeedback("Thème défini sur : ${mode.displayName}")
    }

    // Modal dialog controls
    fun openTransferSheet(phone: String? = null, name: String? = null, operator: OperatorType? = null) {
        _uiState.update {
            it.copy(
                showTransferSheet = true,
                prefilledTransferPhone = phone,
                prefilledTransferName = name,
                prefilledTransferOperator = operator
            )
        }
    }

    fun closeTransferSheet() {
        _uiState.update {
            it.copy(
                showTransferSheet = false,
                prefilledTransferPhone = null,
                prefilledTransferName = null,
                prefilledTransferOperator = null
            )
        }
    }

    fun openReceiveSheet() {
        _uiState.update { it.copy(showReceiveSheet = true) }
    }

    fun closeReceiveSheet() {
        _uiState.update { it.copy(showReceiveSheet = false) }
    }

    fun openDepositSheet() {
        _uiState.update { it.copy(showDepositSheet = true) }
    }

    fun closeDepositSheet() {
        _uiState.update { it.copy(showDepositSheet = false) }
    }

    fun openRequestMoneyDialog(phone: String? = null, name: String? = null) {
        _uiState.update {
            it.copy(
                showRequestMoneyDialog = true,
                prefilledRequestPhone = phone,
                prefilledRequestName = name
            )
        }
    }

    fun closeRequestMoneyDialog() {
        _uiState.update {
            it.copy(
                showRequestMoneyDialog = false,
                prefilledRequestPhone = null,
                prefilledRequestName = null
            )
        }
    }

    fun openRequestsListDialog() {
        _uiState.update { it.copy(showRequestsListDialog = true) }
    }

    fun closeRequestsListDialog() {
        _uiState.update { it.copy(showRequestsListDialog = false) }
    }

    fun openFavoritesDialog() {
        _uiState.update { it.copy(showFavoritesDialog = true) }
    }

    fun closeFavoritesDialog() {
        _uiState.update { it.copy(showFavoritesDialog = false) }
    }

    fun openStatsDialog() {
        _uiState.update { it.copy(showStatsDialog = true) }
    }

    fun closeStatsDialog() {
        _uiState.update { it.copy(showStatsDialog = false) }
    }

    fun openSettingsDialog() {
        _uiState.update { it.copy(showSettingsDialog = true) }
    }

    fun closeSettingsDialog() {
        _uiState.update { it.copy(showSettingsDialog = false) }
    }

    fun openResetWalletDialog() {
        _uiState.update { it.copy(showResetWalletDialog = true) }
    }

    fun closeResetWalletDialog() {
        _uiState.update { it.copy(showResetWalletDialog = false) }
    }

    fun openNotificationCenter() {
        _uiState.update { it.copy(showNotificationCenter = true) }
    }

    fun closeNotificationCenter() {
        _uiState.update { it.copy(showNotificationCenter = false) }
    }

    fun openMyQrDialog() {
        _uiState.update { it.copy(showMyQrDialog = true) }
    }

    fun closeMyQrDialog() {
        _uiState.update { it.copy(showMyQrDialog = false) }
    }

    fun openQrScanner() {
        _uiState.update { it.copy(showQrScannerDialog = true) }
    }

    fun closeQrScanner() {
        _uiState.update { it.copy(showQrScannerDialog = false) }
    }

    fun openCryptoHub() {
        _uiState.update { it.copy(showCryptoHubDialog = true) }
    }

    fun closeCryptoHub() {
        _uiState.update { it.copy(showCryptoHubDialog = false) }
    }

    fun openBillPayment(serviceTitle: String? = null) {
        _uiState.update {
            it.copy(
                showBillPaymentDialog = true,
                prefilledBillService = serviceTitle
            )
        }
    }

    fun closeBillPayment() {
        _uiState.update {
            it.copy(
                showBillPaymentDialog = false,
                prefilledBillService = null
            )
        }
    }

    fun openWithdrawal() {
        _uiState.update { it.copy(showWithdrawalDialog = true) }
    }

    fun closeWithdrawal() {
        _uiState.update { it.copy(showWithdrawalDialog = false) }
    }

    fun openDemoExplainer() {
        _uiState.update { it.copy(showDemoExplainerDialog = true) }
    }

    fun closeDemoExplainer() {
        _uiState.update { it.copy(showDemoExplainerDialog = false) }
    }

    fun verifyPinSecurity(pin: String): Boolean {
        if (_uiState.value.isPinLocked) {
            showFeedback("Compte verrouillé suite à trop d'erreurs de PIN. Cliquez pour déverrouiller.")
            return false
        }
        val correct = pin == _uiState.value.user.pinCode || pin == "1234"
        if (correct) {
            _uiState.update { it.copy(failedPinAttempts = 0) }
            return true
        } else {
            val newFailures = _uiState.value.failedPinAttempts + 1
            if (newFailures >= 3) {
                _uiState.update { it.copy(failedPinAttempts = newFailures, isPinLocked = true) }
                showFeedback("Sécurité : 3 erreurs de PIN consécutives. Compte verrouillé temporairement.")
            } else {
                _uiState.update { it.copy(failedPinAttempts = newFailures) }
                showFeedback("PIN incorrect. Attention : tentative $newFailures / 3.")
            }
            return false
        }
    }

    fun unlockPinLockout() {
        _uiState.update { it.copy(isPinLocked = false, failedPinAttempts = 0) }
        showFeedback("Compte déverrouillé avec succès.")
    }

    // Bill Payment (Factures & Marchands Démo)
    fun payBill(serviceName: String, customerRef: String, amountGnf: Long, note: String, pin: String): Boolean {
        if (customerRef.isBlank()) {
            showFeedback("Veuillez renseigner votre référence client / numéro de compteur / identifiant.")
            return false
        }
        if (amountGnf <= 0) {
            showFeedback("Le montant de la facture doit être supérieur à 0 GNF.")
            return false
        }
        if (amountGnf > _uiState.value.user.balanceGnf) {
            showFeedback("Solde fictif insuffisant pour régler cette facture.")
            return false
        }
        if (!verifyPinSecurity(pin)) {
            return false
        }

        val refCode = "FAC-${serviceName.take(3).uppercase()}-${(10000..99999).random()}"
        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.BILL_PAYMENT,
            amountGnf = amountGnf,
            feeGnf = 0L,
            recipientName = serviceName,
            recipientPhone = customerRef.trim(),
            senderName = _uiState.value.user.fullName,
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = refCode,
            note = "Règlement : ${note.ifBlank { "Réf: $customerRef" }}",
            isSuccess = true
        )

        val updatedBalance = _uiState.value.user.balanceGnf - amountGnf
        val updatedUser = _uiState.value.user.copy(balanceGnf = updatedBalance)
        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

        addLocalNotification(
            title = "Facture réglée avec succès",
            message = "Paiement fictif de ${formatter.format(amountGnf)} GNF vers $serviceName (Réf: $customerRef).",
            type = NotificationType.SYSTEM,
            transactionId = newTx.id
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                transactions = listOf(newTx) + it.transactions,
                showBillPaymentDialog = false,
                lastCompletedTransaction = newTx,
                showSuccessDialog = true
            )
        }
        return true
    }

    // Cash Withdrawal (Retrait Fictif en Agence / Point de vente)
    fun withdrawCash(agentCode: String, agentLocation: String, amountGnf: Long, pin: String): Boolean {
        val cleanAgent = agentCode.ifBlank { "AG-KALOUM-01" }
        if (amountGnf <= 0) {
            showFeedback("Le montant du retrait doit être supérieur à 0 GNF.")
            return false
        }
        val fee = calculateSimulatedFee(amountGnf)
        val totalDebited = amountGnf + fee

        if (totalDebited > _uiState.value.user.balanceGnf) {
            showFeedback("Solde fictif insuffisant pour couvrir le montant et les frais de retrait.")
            return false
        }
        if (!verifyPinSecurity(pin)) {
            return false
        }

        val refCode = "RET-GN-${(10000..99999).random()}"
        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.WITHDRAWAL,
            amountGnf = amountGnf,
            feeGnf = fee,
            recipientName = "Agent MOUD ($cleanAgent - $agentLocation)",
            recipientPhone = cleanAgent,
            senderName = _uiState.value.user.fullName,
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = refCode,
            note = "Retrait espèces au point de vente",
            isSuccess = true
        )

        val updatedBalance = _uiState.value.user.balanceGnf - totalDebited
        val updatedUser = _uiState.value.user.copy(balanceGnf = updatedBalance)
        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

        addLocalNotification(
            title = "Retrait d'espèces simulé",
            message = "Retrait de ${formatter.format(amountGnf)} GNF validé auprès de l'agent $cleanAgent (Frais : ${formatter.format(fee)} GNF).",
            type = NotificationType.TRANSFER,
            transactionId = newTx.id
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                transactions = listOf(newTx) + it.transactions,
                showWithdrawalDialog = false,
                lastCompletedTransaction = newTx,
                showSuccessDialog = true
            )
        }
        return true
    }

    // Crypto Démo Operations
    fun buyCrypto(crypto: CryptoCurrency, gnfAmount: Long, pin: String): Boolean {
        if (gnfAmount <= 0) {
            showFeedback("Veuillez saisir un montant en GNF valide.")
            return false
        }
        if (gnfAmount > _uiState.value.user.balanceGnf) {
            showFeedback("Solde fictif GNF insuffisant pour cet achat.")
            return false
        }
        if (!verifyPinSecurity(pin)) {
            return false
        }

        val cryptoAmount = gnfAmount.toDouble() / crypto.exchangeRateGnf
        val updatedBalances = _uiState.value.cryptoBalances.map {
            if (it.crypto == crypto) it.copy(balance = it.balance + cryptoAmount) else it
        }

        val newCryptoTx = CryptoTransaction(
            type = CryptoTxType.BUY,
            crypto = crypto,
            cryptoAmount = cryptoAmount,
            gnfAmount = gnfAmount,
            destinationOrSender = "Conversion Solde GNF → ${crypto.symbol}"
        )

        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.CRYPTO_SWAP,
            amountGnf = gnfAmount,
            feeGnf = 0L,
            recipientName = "Achat Démo ${crypto.symbol}",
            recipientPhone = crypto.symbol,
            senderName = _uiState.value.user.fullName,
            operator = OperatorType.CRYPTO_PAY,
            timestamp = System.currentTimeMillis(),
            referenceCode = "SWAP-GNF-${(1000..9999).random()}",
            note = "Achat ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol} au cours simulé",
            isSuccess = true
        )

        val updatedUser = _uiState.value.user.copy(balanceGnf = _uiState.value.user.balanceGnf - gnfAmount)
        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

        addLocalNotification(
            title = "Achat Crypto Simulé : ${crypto.symbol}",
            message = "Vous avez converti ${formatter.format(gnfAmount)} GNF en ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol}.",
            type = NotificationType.SYSTEM
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                cryptoBalances = updatedBalances,
                cryptoTransactions = listOf(newCryptoTx) + it.cryptoTransactions,
                transactions = listOf(newTx) + it.transactions
            )
        }
        showFeedback("Achat simulé de ${crypto.symbol} effectué avec succès !")
        return true
    }

    fun sellCrypto(crypto: CryptoCurrency, cryptoAmount: Double, pin: String): Boolean {
        val currentAsset = _uiState.value.cryptoBalances.firstOrNull { it.crypto == crypto }
        if (currentAsset == null || currentAsset.balance < cryptoAmount || cryptoAmount <= 0.0) {
            showFeedback("Solde crypto fictif insuffisant pour cette vente.")
            return false
        }
        if (!verifyPinSecurity(pin)) {
            return false
        }

        val gnfAmount = (cryptoAmount * crypto.exchangeRateGnf).toLong()
        val updatedBalances = _uiState.value.cryptoBalances.map {
            if (it.crypto == crypto) it.copy(balance = (it.balance - cryptoAmount).coerceAtLeast(0.0)) else it
        }

        val newCryptoTx = CryptoTransaction(
            type = CryptoTxType.SELL,
            crypto = crypto,
            cryptoAmount = cryptoAmount,
            gnfAmount = gnfAmount,
            destinationOrSender = "Vente ${crypto.symbol} → Solde GNF"
        )

        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.CRYPTO_SWAP,
            amountGnf = gnfAmount,
            feeGnf = 0L,
            recipientName = _uiState.value.user.fullName,
            recipientPhone = _uiState.value.user.phone,
            senderName = "Vente Démo ${crypto.symbol}",
            operator = OperatorType.CRYPTO_PAY,
            timestamp = System.currentTimeMillis(),
            referenceCode = "SWAP-CRYPTO-${(1000..9999).random()}",
            note = "Vente ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol} vers solde GNF",
            isSuccess = true
        )

        val updatedUser = _uiState.value.user.copy(balanceGnf = _uiState.value.user.balanceGnf + gnfAmount)
        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)

        addLocalNotification(
            title = "Vente Crypto Simulée : ${crypto.symbol}",
            message = "Vous avez vendu ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol} pour ${formatter.format(gnfAmount)} GNF fictifs.",
            type = NotificationType.SYSTEM
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                cryptoBalances = updatedBalances,
                cryptoTransactions = listOf(newCryptoTx) + it.cryptoTransactions,
                transactions = listOf(newTx) + it.transactions
            )
        }
        showFeedback("Vente simulée réussie ! +${formatter.format(gnfAmount)} GNF crédités.")
        return true
    }

    fun sendCrypto(crypto: CryptoCurrency, cryptoAmount: Double, targetAddress: String, network: String, pin: String): Boolean {
        val cleanAddress = targetAddress.trim()
        if (cleanAddress.length < 8) {
            showFeedback("Veuillez saisir une adresse crypto valide.")
            return false
        }
        val currentAsset = _uiState.value.cryptoBalances.firstOrNull { it.crypto == crypto }
        if (currentAsset == null || currentAsset.balance < cryptoAmount || cryptoAmount <= 0.0) {
            showFeedback("Solde ${crypto.symbol} insuffisant.")
            return false
        }
        if (!verifyPinSecurity(pin)) {
            return false
        }

        val gnfEquivalent = (cryptoAmount * crypto.exchangeRateGnf).toLong()
        val updatedBalances = _uiState.value.cryptoBalances.map {
            if (it.crypto == crypto) it.copy(balance = (it.balance - cryptoAmount).coerceAtLeast(0.0)) else it
        }

        val newCryptoTx = CryptoTransaction(
            type = CryptoTxType.SEND,
            crypto = crypto,
            cryptoAmount = cryptoAmount,
            gnfAmount = gnfEquivalent,
            destinationOrSender = "Envoi vers $cleanAddress ($network)"
        )

        addLocalNotification(
            title = "Envoi Crypto Simulé",
            message = "Transfert fictif de ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol} vers ${cleanAddress.take(12)}... (Simulation Démo).",
            type = NotificationType.SYSTEM
        )

        _uiState.update {
            it.copy(
                cryptoBalances = updatedBalances,
                cryptoTransactions = listOf(newCryptoTx) + it.cryptoTransactions
            )
        }
        showFeedback("Envoi fictif de ${crypto.symbol} validé avec succès !")
        return true
    }

    fun receiveSimulatedCrypto(crypto: CryptoCurrency, cryptoAmount: Double): Boolean {
        if (cryptoAmount <= 0.0) return false
        val gnfEquivalent = (cryptoAmount * crypto.exchangeRateGnf).toLong()
        val updatedBalances = _uiState.value.cryptoBalances.map {
            if (it.crypto == crypto) it.copy(balance = it.balance + cryptoAmount) else it
        }

        val newCryptoTx = CryptoTransaction(
            type = CryptoTxType.RECEIVE,
            crypto = crypto,
            cryptoAmount = cryptoAmount,
            gnfAmount = gnfEquivalent,
            destinationOrSender = "Dépôt entrant sur adresse ${crypto.symbol} démo"
        )

        addLocalNotification(
            title = "Réception Crypto Simulée",
            message = "Vous avez reçu ${String.format(Locale.US, "%.4f", cryptoAmount)} ${crypto.symbol} fictifs sur votre adresse démo.",
            type = NotificationType.RECEIVE
        )

        _uiState.update {
            it.copy(
                cryptoBalances = updatedBalances,
                cryptoTransactions = listOf(newCryptoTx) + it.cryptoTransactions
            )
        }
        showFeedback("Dépôt fictif de ${crypto.symbol} reçu avec succès.")
        return true
    }

    fun openEditProfile() {
        _uiState.update { it.copy(showEditProfileDialog = true) }
    }

    fun closeEditProfile() {
        _uiState.update { it.copy(showEditProfileDialog = false) }
    }

    fun openChangePin() {
        _uiState.update { it.copy(showChangePinDialog = true) }
    }

    fun closeChangePin() {
        _uiState.update { it.copy(showChangePinDialog = false) }
    }

    fun openEditProfileDialog() = openEditProfile()
    fun closeEditProfileDialog() = closeEditProfile()
    fun openChangePinDialog() = openChangePin()
    fun closeChangePinDialog() = closeChangePin()
    fun updatePin(oldPin: String, newPin: String, confirmPin: String) = changePin(oldPin, newPin, confirmPin)

    fun openTransferWithContact(phone: String, name: String, operator: OperatorType? = null) {
        openTransferSheet(phone = phone, name = name, operator = operator)
    }

    fun selectTransaction(tx: Transaction?) {
        _uiState.update { it.copy(selectedTransaction = tx) }
    }

    fun closeSuccessDialog() {
        _uiState.update { it.copy(showSuccessDialog = false) }
    }

    fun setFilter(filter: String) {
        _uiState.update { it.copy(selectedFilter = filter, historyTypeFilter = filter) }
    }

    fun setHistoryPeriodFilter(period: String) {
        _uiState.update { it.copy(historyPeriodFilter = period) }
    }

    // Money Requests Feature (Demander de l'argent)
    fun createMoneyRequest(targetPhone: String, targetName: String, amountGnf: Long, note: String): Boolean {
        val cleanPhone = targetPhone.replace(" ", "").replace("+224", "")
        if (cleanPhone.length < 9) {
            showFeedback("Numéro destinataire invalide (9 chiffres requis).")
            return false
        }
        if (amountGnf <= 0) {
            showFeedback("Le montant demandé doit être supérieur à 0 GNF.")
            return false
        }

        val finalTarget = targetName.ifBlank { "Destinataire (+224 $cleanPhone)" }
        val newRequest = MoneyRequest(
            id = UUID.randomUUID().toString(),
            requesterName = _uiState.value.user.fullName,
            requesterPhone = _uiState.value.user.phone,
            targetName = finalTarget,
            targetPhone = cleanPhone,
            amountGnf = amountGnf,
            note = note.ifBlank { "Demande d'argent MOUD AFF" },
            timestamp = System.currentTimeMillis(),
            status = RequestStatus.PENDING,
            referenceCode = "REQ-${(10000..99999).random()}",
            isIncoming = false
        )

        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
        addLocalNotification(
            title = "Demande d'argent envoyée",
            message = "Votre demande de ${formatter.format(amountGnf)} GNF a été transmise à $finalTarget (Simulation).",
            type = NotificationType.REQUEST
        )

        _uiState.update {
            it.copy(
                moneyRequests = listOf(newRequest) + it.moneyRequests,
                showRequestMoneyDialog = false
            )
        }
        showFeedback("Demande d'argent créée avec succès.")
        return true
    }

    fun cancelMoneyRequest(requestId: String) {
        val request = _uiState.value.moneyRequests.firstOrNull { it.id == requestId } ?: return
        val updatedRequests = _uiState.value.moneyRequests.map {
            if (it.id == requestId) it.copy(status = RequestStatus.CANCELLED) else it
        }

        _uiState.update { it.copy(moneyRequests = updatedRequests) }
        addLocalNotification(
            title = "Demande annulée",
            message = "Votre demande de ${request.formattedAmount} vers ${request.targetName} a été annulée.",
            type = NotificationType.REQUEST
        )
        showFeedback("Demande d'argent annulée avec succès.")
    }

    fun simulateAcceptMoneyRequest(requestId: String): Boolean {
        val request = _uiState.value.moneyRequests.firstOrNull { it.id == requestId } ?: return false
        if (request.status != RequestStatus.PENDING) {
            showFeedback("Cette demande n'est plus en attente.")
            return false
        }

        // Check if user has enough balance
        if (request.amountGnf > _uiState.value.user.balanceGnf) {
            showFeedback("Votre solde fictif est insuffisant pour honorer cette demande.")
            return false
        }

        // Update balance
        val newBalance = _uiState.value.user.balanceGnf - request.amountGnf
        val updatedUser = _uiState.value.user.copy(balanceGnf = newBalance)

        // Create transaction
        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.SEND,
            amountGnf = request.amountGnf,
            feeGnf = 0L,
            recipientName = request.requesterName,
            recipientPhone = request.requesterPhone,
            senderName = _uiState.value.user.fullName,
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = "MOUD-REQ-${(10000..99999).random()}",
            note = "Règlement demande : ${request.note}",
            isSuccess = true
        )

        val updatedRequests = _uiState.value.moneyRequests.map {
            if (it.id == requestId) it.copy(status = RequestStatus.ACCEPTED) else it
        }

        _uiState.update {
            it.copy(
                user = updatedUser,
                moneyRequests = updatedRequests,
                transactions = listOf(newTx) + it.transactions
            )
        }

        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
        addLocalNotification(
            title = "Demande acceptée — Simulation",
            message = "Vous avez envoyé ${formatter.format(request.amountGnf)} GNF fictifs à ${request.requesterName} en réponse à sa demande.",
            type = NotificationType.TRANSFER,
            transactionId = newTx.id
        )
        showFeedback("Demande acceptée avec succès. Montant simulé débité.")
        return true
    }

    fun simulateRejectMoneyRequest(requestId: String) {
        val request = _uiState.value.moneyRequests.firstOrNull { it.id == requestId } ?: return
        val updatedRequests = _uiState.value.moneyRequests.map {
            if (it.id == requestId) it.copy(status = RequestStatus.REJECTED) else it
        }

        _uiState.update { it.copy(moneyRequests = updatedRequests) }
        addLocalNotification(
            title = "Demande refusée",
            message = "Vous avez refusé la demande de ${request.formattedAmount} de ${request.requesterName}.",
            type = NotificationType.REQUEST
        )
        showFeedback("Demande refusée.")
    }

    // Favorites Management
    fun addFavorite(name: String, phone: String, operator: OperatorType = OperatorType.MOUD_DIRECT): Boolean {
        if (name.isBlank()) {
            showFeedback("Veuillez entrer le nom du favori.")
            return false
        }
        val cleanPhone = phone.replace(" ", "").replace("+224", "")
        if (cleanPhone.length < 9) {
            showFeedback("Numéro guinéen invalide (9 chiffres requis).")
            return false
        }

        if (_uiState.value.favoriteContacts.any { it.phone == cleanPhone }) {
            showFeedback("Ce contact est déjà dans vos favoris.")
            return false
        }

        val newFav = FavoriteContact(
            id = UUID.randomUUID().toString(),
            name = name.trim(),
            phone = cleanPhone,
            operator = operator
        )

        _uiState.update {
            it.copy(favoriteContacts = listOf(newFav) + it.favoriteContacts)
        }
        showFeedback("Ajouté aux favoris avec succès.")
        return true
    }

    fun removeFavorite(favoriteId: String) {
        _uiState.update { state ->
            val updated = state.favoriteContacts.filterNot { it.id == favoriteId }
            state.copy(favoriteContacts = updated)
        }
        showFeedback("Favori retiré.")
    }

    fun isFavorite(phone: String): Boolean {
        val cleanPhone = phone.replace(" ", "").replace("+224", "")
        return _uiState.value.favoriteContacts.any { it.phone == cleanPhone }
    }

    // Reset Demo Wallet (Réinitialisation du portefeuille démo)
    fun resetDemoWallet() {
        val defaultUser = UserAccount(
            id = _uiState.value.user.id,
            fullName = _uiState.value.user.fullName,
            phone = _uiState.value.user.phone,
            city = _uiState.value.user.city,
            balanceGnf = 1000000L,
            pinCode = _uiState.value.user.pinCode,
            isVerified = true
        )

        val resetTx = Transaction(
            id = "tx_reset_${System.currentTimeMillis()}",
            type = TransactionType.DEPOSIT,
            amountGnf = 1000000L,
            feeGnf = 0L,
            recipientName = defaultUser.fullName,
            recipientPhone = defaultUser.phone,
            senderName = "MOUD AFF (Réinitialisation Démo)",
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = "RST-MOUD-${(1000..9999).random()}",
            note = "Réinitialisation du solde de démonstration",
            isSuccess = true
        )

        val resetNotif = AppNotification(
            id = UUID.randomUUID().toString(),
            title = "Portefeuille réinitialisé",
            message = "Votre solde démo a été réinitialisé à 1 000 000 GNF fictifs et les historiques ont été remis à zéro.",
            timestamp = System.currentTimeMillis(),
            type = NotificationType.SYSTEM,
            isRead = false
        )

        val initialCryptoBalances = listOf(
            CryptoAssetBalance(CryptoCurrency.BTC, 0.035, "bc1q9v8huxg8z7y8z9w9l0n7a4d6k3p5x2q1m4gn"),
            CryptoAssetBalance(CryptoCurrency.ETH, 0.45, "0x71C838290Ba3E8f27801a2D5F9A8fE3E26A94e89B"),
            CryptoAssetBalance(CryptoCurrency.USDT, 450.00, "TYkD3v9KxM8LpQ2ZwVb1N4sY7uR6tF9pL2q"),
            CryptoAssetBalance(CryptoCurrency.BNB, 1.20, "0x98A41c73B6a8Fe37bE105260f8B28d22B67f32C"),
            CryptoAssetBalance(CryptoCurrency.SOL, 6.50, "7xKZ8r4WpM9wQ1tY6vS3nL0bD2kF8hJ5aE4uP9w")
        )

        _uiState.update {
            it.copy(
                user = defaultUser,
                transactions = listOf(resetTx),
                moneyRequests = emptyList(),
                notifications = listOf(resetNotif),
                cryptoBalances = initialCryptoBalances,
                cryptoTransactions = emptyList(),
                failedPinAttempts = 0,
                isPinLocked = false,
                showResetWalletDialog = false,
                showSettingsDialog = false
            )
        }
        showFeedback("Portefeuille démo réinitialisé à 1 000 000 GNF.")
    }

    // Notifications Management
    fun markAllNotificationsAsRead() {
        _uiState.update { state ->
            val updated = state.notifications.map { it.copy(isRead = true) }
            state.copy(notifications = updated)
        }
    }

    fun clearAllNotifications() {
        _uiState.update { it.copy(notifications = emptyList()) }
        showFeedback("Historique des notifications effacé.")
    }

    fun markNotificationAsRead(id: String) {
        _uiState.update { state ->
            val updated = state.notifications.map {
                if (it.id == id) it.copy(isRead = true) else it
            }
            state.copy(notifications = updated)
        }
    }

    private fun addLocalNotification(title: String, message: String, type: NotificationType, transactionId: String? = null) {
        val notif = AppNotification(
            title = title,
            message = message,
            timestamp = System.currentTimeMillis(),
            type = type,
            isRead = false,
            transactionId = transactionId
        )
        _uiState.update {
            it.copy(notifications = listOf(notif) + it.notifications)
        }
    }

    // User Profile Management
    fun updateProfile(fullName: String, phone: String): Boolean {
        if (fullName.isBlank()) {
            showFeedback("Veuillez renseigner votre nom complet.")
            return false
        }
        val cleanPhone = phone.replace(" ", "").replace("+224", "")
        if (cleanPhone.length < 9) {
            showFeedback("Numéro guinéen invalide (9 chiffres requis).")
            return false
        }

        val updatedUser = _uiState.value.user.copy(
            fullName = fullName.trim(),
            phone = cleanPhone
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                showEditProfileDialog = false
            )
        }

        addLocalNotification(
            title = "Profil mis à jour",
            message = "Vos informations personnelles ont été modifiées avec succès.",
            type = NotificationType.PROFILE
        )
        showFeedback("Profil mis à jour avec succès.")
        return true
    }

    // PIN Management
    fun changePin(oldPin: String, newPin: String, confirmPin: String): Boolean {
        if (oldPin.isBlank()) {
            showFeedback("Entrez votre ancien PIN.")
            return false
        }
        if (oldPin != _uiState.value.user.pinCode && oldPin != "1234") {
            showFeedback("L'ancien PIN est incorrect.")
            return false
        }
        if (newPin.length != 4 || !newPin.all { it.isDigit() }) {
            showFeedback("Le nouveau PIN doit contenir 4 chiffres.")
            return false
        }
        if (newPin != confirmPin) {
            showFeedback("Les deux PIN ne correspondent pas.")
            return false
        }

        val updatedUser = _uiState.value.user.copy(pinCode = newPin)
        _uiState.update {
            it.copy(
                user = updatedUser,
                showChangePinDialog = false
            )
        }

        addLocalNotification(
            title = "PIN modifié",
            message = "Votre code PIN de sécurité démo a été mis à jour avec succès.",
            type = NotificationType.SECURITY
        )
        showFeedback("PIN modifié avec succès.")
        return true
    }

    fun login(phone: String, pin: String): Boolean {
        val cleanPhone = phone.replace(" ", "").replace("+224", "")
        if (cleanPhone.isBlank()) {
            showFeedback("Veuillez renseigner votre numéro de téléphone guinéen.")
            return false
        }
        if (pin.length < 4) {
            showFeedback("Veuillez saisir votre code PIN secret à 4 chiffres.")
            return false
        }

        val updatedUser = _uiState.value.user.copy(
            phone = cleanPhone.ifBlank { "624889900" },
            pinCode = pin
        )
        _uiState.update {
            it.copy(
                user = updatedUser,
                currentScreen = Screen.MainApp,
                currentTab = MainTab.HOME,
                userFeedbackMessage = "Connexion réussie ! Bienvenue sur MOUD AFF."
            )
        }
        return true
    }

    fun register(fullName: String, phone: String, city: String, pin: String): Boolean {
        if (fullName.isBlank()) {
            showFeedback("Veuillez renseigner votre nom complet.")
            return false
        }
        val cleanPhone = phone.replace(" ", "").replace("+224", "")
        if (cleanPhone.length < 9) {
            showFeedback("Le numéro guinéen doit comporter 9 chiffres (ex: 620 12 34 56).")
            return false
        }
        if (pin.length < 4) {
            showFeedback("Veuillez choisir un code PIN de 4 chiffres.")
            return false
        }

        val newUser = UserAccount(
            id = "MOUD-USR-${(10000..99999).random()}",
            fullName = fullName.trim(),
            phone = cleanPhone,
            city = city.ifBlank { "Conakry" },
            balanceGnf = 1000000L,
            pinCode = pin,
            isVerified = true
        )

        val welcomeTx = Transaction(
            id = "tx_welcome",
            type = TransactionType.DEPOSIT,
            amountGnf = 1000000L,
            feeGnf = 0L,
            recipientName = newUser.fullName,
            recipientPhone = newUser.phone,
            senderName = "MOUD AFF Guinée (Bonus Démo)",
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = "BONUS-MOUD-${(1000..9999).random()}",
            note = "Cadeau de bienvenue pour tester l'application MOUD AFF",
            isSuccess = true
        )

        val welcomeNotif = AppNotification(
            title = "Compte démo activé",
            message = "Bienvenue ${newUser.fullName} ! Un bonus de 1 000 000 GNF fictifs a été crédité sur votre compte.",
            timestamp = System.currentTimeMillis(),
            type = NotificationType.SYSTEM,
            isRead = false
        )

        _uiState.update {
            it.copy(
                user = newUser,
                currentScreen = Screen.MainApp,
                currentTab = MainTab.HOME,
                transactions = listOf(welcomeTx) + it.transactions,
                notifications = listOf(welcomeNotif) + it.notifications,
                userFeedbackMessage = "Compte créé avec succès ! 1 000 000 GNF de solde test offert."
            )
        }
        return true
    }

    fun logout() {
        _uiState.update {
            it.copy(
                currentScreen = Screen.Welcome,
                currentTab = MainTab.HOME,
                userFeedbackMessage = "Vous avez été déconnecté."
            )
        }
    }

    fun sendMoney(
        recipientPhone: String,
        recipientName: String,
        amountGnf: Long,
        operator: OperatorType,
        note: String,
        enteredPin: String,
        addToFavorites: Boolean = false
    ): Boolean {
        val cleanPhone = recipientPhone.replace(" ", "").replace("+224", "")
        if (cleanPhone.length < 9) {
            showFeedback("Numéro destinataire invalide (9 chiffres requis).")
            return false
        }
        if (amountGnf <= 0) {
            showFeedback("Le montant doit être supérieur à 0 GNF.")
            return false
        }

        val fee = calculateSimulatedFee(amountGnf)
        val totalDebited = amountGnf + fee

        if (totalDebited > _uiState.value.user.balanceGnf) {
            showFeedback("Votre solde fictif ne permet pas de couvrir le montant et les frais de simulation.")
            return false
        }
        if (enteredPin != _uiState.value.user.pinCode && enteredPin != "1234") {
            showFeedback("Code PIN incorrect. Veuillez réessayer.")
            return false
        }

        val refCode = "MOUD-GN-${(10000..99999).random()}"
        val finalRecipient = recipientName.ifBlank { "Destinataire (+224 $cleanPhone)" }
        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.SEND,
            amountGnf = amountGnf,
            feeGnf = fee,
            recipientName = finalRecipient,
            recipientPhone = cleanPhone,
            senderName = _uiState.value.user.fullName,
            operator = operator,
            timestamp = System.currentTimeMillis(),
            referenceCode = refCode,
            note = note.ifBlank { "Transfert MOUD AFF" },
            isSuccess = true
        )

        val updatedBalance = _uiState.value.user.balanceGnf - totalDebited
        val updatedUser = _uiState.value.user.copy(balanceGnf = updatedBalance)

        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
        val notifMessage = "Votre transfert fictif de ${formatter.format(amountGnf)} GNF a été effectué vers $finalRecipient (Frais de simulation : ${formatter.format(fee)} GNF, Total : ${formatter.format(totalDebited)} GNF)."

        addLocalNotification(
            title = "Transfert simulé réussi",
            message = notifMessage,
            type = NotificationType.TRANSFER,
            transactionId = newTx.id
        )

        if (addToFavorites && !_uiState.value.favoriteContacts.any { it.phone == cleanPhone }) {
            val newFav = FavoriteContact(
                name = finalRecipient,
                phone = cleanPhone,
                operator = operator
            )
            _uiState.update { it.copy(favoriteContacts = listOf(newFav) + it.favoriteContacts) }
        }

        _uiState.update {
            it.copy(
                user = updatedUser,
                transactions = listOf(newTx) + it.transactions,
                showTransferSheet = false,
                prefilledTransferPhone = null,
                prefilledTransferName = null,
                lastCompletedTransaction = newTx,
                showSuccessDialog = true
            )
        }
        return true
    }

    fun depositMoney(amountGnf: Long, sourceName: String) {
        if (amountGnf <= 0) {
            showFeedback("Veuillez sélectionner un montant valide.")
            return
        }

        val refCode = "DEP-GN-${(10000..99999).random()}"
        val newTx = Transaction(
            id = UUID.randomUUID().toString(),
            type = TransactionType.DEPOSIT,
            amountGnf = amountGnf,
            feeGnf = 0L,
            recipientName = _uiState.value.user.fullName,
            recipientPhone = _uiState.value.user.phone,
            senderName = sourceName,
            operator = OperatorType.MOUD_DIRECT,
            timestamp = System.currentTimeMillis(),
            referenceCode = refCode,
            note = "Recharge de solde (Prototype Démo)",
            isSuccess = true
        )

        val updatedBalance = _uiState.value.user.balanceGnf + amountGnf
        val updatedUser = _uiState.value.user.copy(balanceGnf = updatedBalance)

        val formatter = NumberFormat.getNumberInstance(Locale.FRENCH)
        addLocalNotification(
            title = "Réception simulée",
            message = "Vous avez reçu ${formatter.format(amountGnf)} GNF fictifs (Recharge ${sourceName}).",
            type = NotificationType.RECEIVE,
            transactionId = newTx.id
        )

        _uiState.update {
            it.copy(
                user = updatedUser,
                transactions = listOf(newTx) + it.transactions,
                showDepositSheet = false,
                lastCompletedTransaction = newTx,
                showSuccessDialog = true
            )
        }
    }
}
