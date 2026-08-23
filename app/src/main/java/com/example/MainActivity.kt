package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import com.example.model.MainTab
import com.example.model.Screen
import com.example.ui.components.AppBottomBar
import com.example.ui.components.BillPaymentDialog
import com.example.ui.components.ChangePinDialog
import com.example.ui.components.CryptoHubDialog
import com.example.ui.components.DemoExplainerDialog
import com.example.ui.components.DepositDialog
import com.example.ui.components.EditProfileDialog
import com.example.ui.components.FavoritesDialog
import com.example.ui.components.MyQrDialog
import com.example.ui.components.NotificationCenterDialog
import com.example.ui.components.QrScannerDialog
import com.example.ui.components.ReceiveDialog
import com.example.ui.components.RequestMoneyDialog
import com.example.ui.components.RequestsListDialog
import com.example.ui.components.SettingsDialog
import com.example.ui.components.StatsDialog
import com.example.ui.components.SuccessDialog
import com.example.ui.components.TransactionReceiptDialog
import com.example.ui.components.TransferDialog
import com.example.ui.components.WithdrawalDialog
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.MoudAffViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MoudAffViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MoudAffApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MoudAffApp(viewModel: MoudAffViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    // Show feedback messages
    LaunchedEffect(uiState.userFeedbackMessage) {
        uiState.userFeedbackMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearFeedback()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF041624))) {
        AnimatedContent(
            targetState = uiState.currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "ScreenTransition"
        ) { screen ->
            when (screen) {
                is Screen.Welcome -> {
                    WelcomeScreen(
                        onNavigateToLogin = { viewModel.navigateTo(Screen.Login) },
                        onNavigateToRegister = { viewModel.navigateTo(Screen.Register) },
                        onQuickDemoEnter = {
                            viewModel.login("624889900", "1234")
                        }
                    )
                }

                is Screen.Login -> {
                    LoginScreen(
                        onBack = { viewModel.navigateTo(Screen.Welcome) },
                        onNavigateToRegister = { viewModel.navigateTo(Screen.Register) },
                        onLogin = { phone, pin ->
                            viewModel.login(phone, pin)
                        },
                        onFillDemo = {
                            viewModel.login("624889900", "1234")
                        }
                    )
                }

                is Screen.Register -> {
                    RegisterScreen(
                        onBack = { viewModel.navigateTo(Screen.Welcome) },
                        onNavigateToLogin = { viewModel.navigateTo(Screen.Login) },
                        onRegister = { name, phone, city, pin ->
                            viewModel.register(name, phone, city, pin)
                        }
                    )
                }

                is Screen.MainApp -> {
                    androidx.activity.compose.BackHandler(enabled = uiState.currentTab != MainTab.HOME) {
                        viewModel.setTab(MainTab.HOME)
                    }

                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = Color(0xFF041624),
                        bottomBar = {
                            AppBottomBar(
                                currentTab = uiState.currentTab,
                                onTabSelected = { viewModel.setTab(it) }
                            )
                        },
                        snackbarHost = {
                            SnackbarHost(hostState = snackbarHostState)
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            when (uiState.currentTab) {
                                MainTab.HOME -> {
                                    DashboardScreen(
                                        user = uiState.user,
                                        isBalanceVisible = uiState.isBalanceVisible,
                                        unreadNotificationCount = uiState.unreadNotificationCount,
                                        pendingRequestsCount = uiState.pendingRequestsCount,
                                        recentTransactions = uiState.transactions,
                                        quickContacts = uiState.quickContacts,
                                        favoriteContacts = uiState.favoriteContacts,
                                        totalSentGnf = uiState.totalSentGnf,
                                        totalReceivedGnf = uiState.totalReceivedGnf,
                                        totalCryptoGnf = uiState.totalCryptoGnf,
                                        onToggleBalance = { viewModel.toggleBalanceVisibility() },
                                        onOpenTransfer = { viewModel.openTransferSheet() },
                                        onOpenReceive = { viewModel.openReceiveSheet() },
                                        onOpenRequestMoney = { viewModel.openRequestMoneyDialog() },
                                        onOpenRequestsList = { viewModel.openRequestsListDialog() },
                                        onOpenFavorites = { viewModel.openFavoritesDialog() },
                                        onOpenStats = { viewModel.openStatsDialog() },
                                        onOpenHistory = { viewModel.setTab(MainTab.HISTORY) },
                                        onOpenNotifications = { viewModel.openNotificationCenter() },
                                        onOpenMyQr = { viewModel.openMyQrDialog() },
                                        onOpenQrScanner = { viewModel.openQrScanner() },
                                        onOpenProfile = { viewModel.setTab(MainTab.PROFILE) },
                                        onOpenCryptoHub = { viewModel.openCryptoHub() },
                                        onOpenBillPayment = { viewModel.openBillPayment() },
                                        onOpenWithdrawal = { viewModel.openWithdrawal() },
                                        onOpenDemoExplainer = { viewModel.openDemoExplainer() },
                                        onSelectTransaction = { tx -> viewModel.selectTransaction(tx) },
                                        onSelectQuickContact = { contact ->
                                            viewModel.openTransferWithContact(contact.phone, contact.name, contact.operator)
                                        }
                                    )
                                }

                                MainTab.HISTORY -> {
                                    HistoryScreen(
                                        transactions = uiState.transactions,
                                        selectedFilter = uiState.selectedFilter,
                                        onFilterChanged = { viewModel.setFilter(it) },
                                        onSelectTransaction = { tx -> viewModel.selectTransaction(tx) }
                                    )
                                }

                                MainTab.SERVICES -> {
                                    ServicesScreen(
                                        onOpenBillPayment = { defaultBiller ->
                                            viewModel.openBillPayment(defaultBiller)
                                        },
                                        onOpenCryptoHub = { viewModel.openCryptoHub() },
                                        onOpenWithdrawal = { viewModel.openWithdrawal() },
                                        onOpenTransfer = { viewModel.openTransferSheet() }
                                    )
                                }

                                MainTab.PROFILE -> {
                                    ProfileScreen(
                                        user = uiState.user,
                                        unreadNotificationCount = uiState.unreadNotificationCount,
                                        pendingRequestsCount = uiState.pendingRequestsCount,
                                        onOpenEditProfile = { viewModel.openEditProfileDialog() },
                                        onOpenChangePin = { viewModel.openChangePinDialog() },
                                        onOpenMyQr = { viewModel.openMyQrDialog() },
                                        onOpenQrScanner = { viewModel.openQrScanner() },
                                        onOpenNotifications = { viewModel.openNotificationCenter() },
                                        onOpenFavorites = { viewModel.openFavoritesDialog() },
                                        onOpenRequestsList = { viewModel.openRequestsListDialog() },
                                        onOpenStats = { viewModel.openStatsDialog() },
                                        onOpenSettings = { viewModel.openSettingsDialog() },
                                        onOpenCryptoHub = { viewModel.openCryptoHub() },
                                        onOpenDemoExplainer = { viewModel.openDemoExplainer() },
                                        onLogout = { viewModel.logout() },
                                        onShowMessage = { msg -> viewModel.showFeedback(msg) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- Dialogs and Modals ---

        if (uiState.showTransferSheet) {
            TransferDialog(
                userBalanceGnf = uiState.user.balanceGnf,
                senderName = uiState.user.fullName,
                senderPhone = uiState.user.phone,
                quickContacts = uiState.quickContacts,
                favoriteContacts = uiState.favoriteContacts,
                initialPhone = uiState.prefilledTransferPhone,
                initialName = uiState.prefilledTransferName,
                initialOperator = uiState.prefilledTransferOperator,
                onDismiss = { viewModel.closeTransferSheet() },
                onConfirmTransfer = { phone, name, amount, operator, note, pin, addToFavorites ->
                    viewModel.sendMoney(phone, name, amount, operator, note, pin, addToFavorites)
                }
            )
        }

        if (uiState.showReceiveSheet) {
            ReceiveDialog(
                user = uiState.user,
                onDismiss = { viewModel.closeReceiveSheet() },
                onCopyNumber = {
                    clipboardManager.setText(AnnotatedString(uiState.user.formattedPhone))
                    Toast.makeText(context, "Numéro copié : ${uiState.user.formattedPhone}", Toast.LENGTH_SHORT).show()
                }
            )
        }

        if (uiState.showDepositSheet) {
            DepositDialog(
                onDismiss = { viewModel.closeDepositSheet() },
                onConfirmDeposit = { amount, source ->
                    viewModel.depositMoney(amount, source)
                }
            )
        }

        if (uiState.showRequestMoneyDialog) {
            RequestMoneyDialog(
                userPhone = uiState.user.phone,
                userName = uiState.user.fullName,
                quickContacts = uiState.quickContacts,
                favoriteContacts = uiState.favoriteContacts,
                initialPhone = uiState.prefilledRequestPhone,
                initialName = uiState.prefilledRequestName,
                onDismiss = { viewModel.closeRequestMoneyDialog() },
                onConfirmRequest = { phone, name, amount, note ->
                    viewModel.createMoneyRequest(phone, name, amount, note)
                }
            )
        }

        if (uiState.showRequestsListDialog) {
            RequestsListDialog(
                requests = uiState.moneyRequests,
                onDismiss = { viewModel.closeRequestsListDialog() },
                onOpenNewRequest = {
                    viewModel.closeRequestsListDialog()
                    viewModel.openRequestMoneyDialog()
                },
                onAcceptRequest = { reqId ->
                    viewModel.simulateAcceptMoneyRequest(reqId)
                },
                onRejectRequest = { reqId ->
                    viewModel.simulateRejectMoneyRequest(reqId)
                },
                onCancelRequest = { reqId ->
                    viewModel.cancelMoneyRequest(reqId)
                }
            )
        }

        if (uiState.showFavoritesDialog) {
            FavoritesDialog(
                favorites = uiState.favoriteContacts,
                onDismiss = { viewModel.closeFavoritesDialog() },
                onSendToFavorite = { fav ->
                    viewModel.closeFavoritesDialog()
                    viewModel.openTransferWithContact(fav.phone, fav.name, fav.operator)
                },
                onRequestFromFavorite = { fav ->
                    viewModel.closeFavoritesDialog()
                    viewModel.openRequestMoneyDialog(fav.phone, fav.name)
                },
                onAddFavorite = { name, phone, operator ->
                    viewModel.addFavorite(name, phone, operator)
                },
                onRemoveFavorite = { favId ->
                    viewModel.removeFavorite(favId)
                }
            )
        }

        if (uiState.showStatsDialog) {
            StatsDialog(
                user = uiState.user,
                transactions = uiState.transactions,
                requests = uiState.moneyRequests,
                onDismiss = { viewModel.closeStatsDialog() }
            )
        }

        if (uiState.showSettingsDialog) {
            SettingsDialog(
                user = uiState.user,
                currentTheme = uiState.themeMode,
                onDismiss = { viewModel.closeSettingsDialog() },
                onOpenEditProfile = {
                    viewModel.closeSettingsDialog()
                    viewModel.openEditProfileDialog()
                },
                onOpenChangePin = {
                    viewModel.closeSettingsDialog()
                    viewModel.openChangePinDialog()
                },
                onThemeSelected = { mode ->
                    viewModel.setThemeMode(mode)
                },
                onResetDemoWallet = {
                    viewModel.resetDemoWallet()
                },
                onClearNotifications = {
                    viewModel.clearAllNotifications()
                },
                onShowFeedback = { msg ->
                    viewModel.showFeedback(msg)
                }
            )
        }

        if (uiState.showNotificationCenter) {
            NotificationCenterDialog(
                notifications = uiState.notifications,
                onDismiss = { viewModel.closeNotificationCenter() },
                onMarkAllAsRead = { viewModel.markAllNotificationsAsRead() },
                onClearAll = { viewModel.clearAllNotifications() },
                onNotificationClick = { notifId ->
                    viewModel.markNotificationAsRead(notifId)
                    val notif = uiState.notifications.firstOrNull { it.id == notifId }
                    if (notif?.transactionId != null) {
                        val relatedTx = uiState.transactions.firstOrNull { it.id == notif.transactionId }
                        if (relatedTx != null) {
                            viewModel.closeNotificationCenter()
                            viewModel.selectTransaction(relatedTx)
                        }
                    }
                }
            )
        }

        if (uiState.showMyQrDialog) {
            MyQrDialog(
                user = uiState.user,
                onDismiss = { viewModel.closeMyQrDialog() },
                onShowFeedback = { msg -> viewModel.showFeedback(msg) }
            )
        }

        if (uiState.showQrScannerDialog) {
            QrScannerDialog(
                quickContacts = uiState.quickContacts,
                onDismiss = { viewModel.closeQrScanner() },
                onProceedToTransfer = { phone, name, operator ->
                    viewModel.closeQrScanner()
                    viewModel.openTransferWithContact(phone, name, operator)
                }
            )
        }

        if (uiState.showEditProfileDialog) {
            EditProfileDialog(
                user = uiState.user,
                onDismiss = { viewModel.closeEditProfile() },
                onSave = { name, phone ->
                    viewModel.updateProfile(name, phone)
                }
            )
        }

        if (uiState.showChangePinDialog) {
            ChangePinDialog(
                currentPinCode = uiState.user.pinCode,
                onDismiss = { viewModel.closeChangePin() },
                onSavePin = { oldPin, newPin, confirmPin ->
                    viewModel.changePin(oldPin, newPin, confirmPin)
                }
            )
        }

        if (uiState.selectedTransaction != null) {
            TransactionReceiptDialog(
                transaction = uiState.selectedTransaction!!,
                onDismiss = { viewModel.selectTransaction(null) },
                onNavigateToHistory = {
                    viewModel.selectTransaction(null)
                    viewModel.setTab(MainTab.HISTORY)
                }
            )
        }

        if (uiState.showCryptoHubDialog) {
            CryptoHubDialog(
                userBalanceGnf = uiState.user.balanceGnf,
                cryptoBalances = uiState.cryptoBalances,
                cryptoTransactions = uiState.cryptoTransactions,
                onDismiss = { viewModel.closeCryptoHub() },
                onBuyCrypto = { crypto, amountGnf, pin ->
                    viewModel.buyCrypto(crypto, amountGnf, pin)
                },
                onSellCrypto = { crypto, cryptoAmount, pin ->
                    viewModel.sellCrypto(crypto, cryptoAmount, pin)
                },
                onSendCrypto = { crypto, cryptoAmount, address, network, pin ->
                    viewModel.sendCrypto(crypto, cryptoAmount, address, network, pin)
                },
                onReceiveSimulated = { crypto, cryptoAmount ->
                    viewModel.receiveSimulatedCrypto(crypto, cryptoAmount)
                }
            )
        }

        if (uiState.showBillPaymentDialog) {
            BillPaymentDialog(
                userBalanceGnf = uiState.user.balanceGnf,
                prefilledService = uiState.prefilledBillService,
                onDismiss = { viewModel.closeBillPayment() },
                onConfirmPayment = { service, customerRef, amount, note, pin ->
                    viewModel.payBill(service, customerRef, amount, note, pin)
                }
            )
        }

        if (uiState.showWithdrawalDialog) {
            WithdrawalDialog(
                userBalanceGnf = uiState.user.balanceGnf,
                onDismiss = { viewModel.closeWithdrawal() },
                onConfirmWithdrawal = { code, location, amount, pin ->
                    viewModel.withdrawCash(code, location, amount, pin)
                }
            )
        }

        if (uiState.showDemoExplainerDialog) {
            DemoExplainerDialog(
                onDismiss = { viewModel.closeDemoExplainer() },
                onResetDemoWallet = {
                    viewModel.resetDemoWallet()
                    viewModel.closeDemoExplainer()
                }
            )
        }

        if (uiState.showSuccessDialog && uiState.lastCompletedTransaction != null) {
            SuccessDialog(
                transaction = uiState.lastCompletedTransaction!!,
                onDismiss = { viewModel.closeSuccessDialog() },
                onViewReceipt = {
                    val tx = uiState.lastCompletedTransaction
                    viewModel.closeSuccessDialog()
                    viewModel.selectTransaction(tx)
                },
                onNavigateToHistory = {
                    viewModel.closeSuccessDialog()
                    viewModel.setTab(MainTab.HISTORY)
                }
            )
        }
    }
}
