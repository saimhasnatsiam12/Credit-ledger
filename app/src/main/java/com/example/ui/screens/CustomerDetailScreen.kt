package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.CustomerSummary
import com.example.data.local.TransactionEntity
import com.example.data.local.TransactionType
import com.example.ui.components.AddOrEditCustomerDialog
import com.example.ui.components.ConfirmDeleteDialog
import com.example.ui.components.GlassBackdrop
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassTopBarSurface
import com.example.ui.components.TransactionEntryDialog
import com.example.ui.theme.CreditRed
import com.example.ui.theme.CreditRedContainer
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.MintContainer
import com.example.ui.theme.OnCreditRedContainer
import com.example.ui.theme.OnMintContainer
import com.example.ui.theme.PaymentGreen
import com.example.ui.theme.PaymentGreenContainer
import com.example.ui.theme.WhatsAppDisabledContainer
import com.example.ui.theme.WhatsAppDisabledText
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.CustomerDetailViewModel
import com.example.util.AppLanguage
import com.example.util.BanglaFormatters
import com.example.util.LocalAppLanguage
import com.example.util.LocalAppResources
import com.example.util.appString
import kotlinx.coroutines.launch

@Composable
fun CustomerDetailScreen(
    viewModel: CustomerDetailViewModel,
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val language = LocalAppLanguage.current
    val appResources = LocalAppResources.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var pendingEntryType by remember { mutableStateOf<TransactionType?>(null) }
    var showEditCustomerDialog by remember { mutableStateOf(false) }
    var showDeleteCustomerConfirm by remember { mutableStateOf(false) }
    var transactionToDelete by remember { mutableStateOf<TransactionEntity?>(null) }

    GlassBackdrop {
        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                GlassTopBarSurface {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = appString(R.string.cd_navigate_back),
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = appString(R.string.detail_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        ) { innerPadding ->
            val customer = uiState.customer
            if (customer == null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                )
                return@Scaffold
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxSize()
                        .navigationBarsPadding(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        CustomerBalanceCard(
                            customer = customer,
                            language = language,
                            onCallClick = {
                                if (!openPhoneDialer(context, customer.phone)) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            appResources.getString(R.string.msg_dialer_error)
                                        )
                                    }
                                }
                            },
                            onEditClick = { showEditCustomerDialog = true },
                            onDeleteClick = { showDeleteCustomerConfirm = true }
                        )
                    }

                    item {
                        val hasDue = customer.totalDue > 0L
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(
                                onClick = {
                                    val message = BanglaFormatters.buildWhatsAppReminderMessage(
                                        customerName = customer.name,
                                        dueAmount = customer.totalDue,
                                        shopName = uiState.shopName,
                                        language = language
                                    )
                                    val openedDirectly = openWhatsAppReminder(
                                        context = context,
                                        phone = customer.phone,
                                        message = message
                                    )
                                    if (!openedDirectly) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                appResources.getString(R.string.msg_whatsapp_fallback)
                                            )
                                        }
                                    }
                                },
                                enabled = hasDue,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = WhatsAppGreen.copy(alpha = 0.90f),
                                    contentColor = Color.White,
                                    disabledContainerColor = WhatsAppDisabledContainer,
                                    disabledContentColor = WhatsAppDisabledText
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.45f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .testTag("whatsapp_remind_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Chat,
                                    contentDescription = appString(R.string.action_whatsapp_remind),
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = appString(R.string.action_whatsapp_remind),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            if (!hasDue) {
                                Text(
                                    text = appString(R.string.whatsapp_no_due_hint),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkSecondary,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = { pendingEntryType = TransactionType.CREDIT },
                                shape = RoundedCornerShape(18.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CreditRed.copy(alpha = 0.90f),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.45f),
                                        shape = RoundedCornerShape(18.dp)
                                    )
                                    .testTag("add_credit_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddCircleOutline,
                                    contentDescription = appString(R.string.action_credit_given),
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = appString(R.string.action_credit_given),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }

                            Button(
                                onClick = { pendingEntryType = TransactionType.PAYMENT },
                                shape = RoundedCornerShape(18.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EmeraldPrimary.copy(alpha = 0.90f),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.45f),
                                        shape = RoundedCornerShape(18.dp)
                                    )
                                    .testTag("add_payment_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Payments,
                                    contentDescription = appString(R.string.action_payment_received),
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = appString(R.string.action_payment_received),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    item {
                        Text(
                            text = appString(R.string.history_header),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = InkPrimary,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }

                    if (uiState.transactions.isEmpty()) {
                        item {
                            EmptyHistoryCard()
                        }
                    } else {
                        items(uiState.transactions, key = { it.id }) { tx ->
                            TransactionHistoryCard(
                                transaction = tx,
                                language = language,
                                onDeleteClick = { transactionToDelete = tx }
                            )
                        }
                    }
                }
            }
        }
    }

    pendingEntryType?.let { entryType ->
        TransactionEntryDialog(
            type = entryType,
            onDismiss = { pendingEntryType = null },
            onSave = { amount, dateMillis, note ->
                viewModel.addTransaction(
                    type = entryType,
                    amount = amount,
                    transactionDate = dateMillis,
                    note = note
                )
                pendingEntryType = null
                scope.launch {
                    snackbarHostState.showSnackbar(appResources.getString(R.string.msg_entry_saved))
                }
            }
        )
    }

    val currentCustomer = uiState.customer
    if (showEditCustomerDialog && currentCustomer != null) {
        AddOrEditCustomerDialog(
            initialName = currentCustomer.name,
            initialPhone = currentCustomer.phone,
            isEditMode = true,
            onDismiss = { showEditCustomerDialog = false },
            onConfirm = { name, phone, _ ->
                showEditCustomerDialog = false
                viewModel.updateCustomer(name = name, phone = phone)
                scope.launch {
                    snackbarHostState.showSnackbar(appResources.getString(R.string.msg_customer_updated))
                }
            }
        )
    }

    if (showDeleteCustomerConfirm && currentCustomer != null) {
        ConfirmDeleteDialog(
            title = appString(R.string.confirm_delete_customer_title),
            message = appString(R.string.confirm_delete_customer_body, currentCustomer.name),
            onDismiss = { showDeleteCustomerConfirm = false },
            onConfirm = {
                showDeleteCustomerConfirm = false
                viewModel.deleteCustomer(onDeleted = onNavigateBack)
            }
        )
    }

    transactionToDelete?.let { tx ->
        ConfirmDeleteDialog(
            title = appString(R.string.confirm_delete_tx_title),
            message = appString(
                R.string.confirm_delete_tx_body,
                BanglaFormatters.formatTaka(tx.amount, language)
            ),
            onDismiss = { transactionToDelete = null },
            onConfirm = {
                viewModel.deleteTransaction(tx.id)
                transactionToDelete = null
                scope.launch {
                    snackbarHostState.showSnackbar(appResources.getString(R.string.msg_entry_deleted))
                }
            }
        )
    }
}

@Composable
private fun CustomerBalanceCard(
    customer: CustomerSummary,
    language: AppLanguage,
    onCallClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 22.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = customer.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = InkPrimary
                    )
                    Text(
                        text = BanglaFormatters.formatPhoneDisplay(customer.phone, language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = InkSecondary
                    )
                }

                val isDue = customer.totalDue > 0L
                val isAdvance = customer.totalDue < 0L
                Surface(
                    color = when {
                        isDue -> CreditRedContainer
                        else -> PaymentGreenContainer
                    },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = when {
                                isAdvance -> appString(R.string.label_current_advance)
                                else -> appString(R.string.label_current_due)
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isDue) OnCreditRedContainer else OnMintContainer
                        )
                        Text(
                            text = BanglaFormatters.formatTaka(
                                if (isAdvance) -customer.totalDue else customer.totalDue,
                                language
                            ),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isDue) CreditRed else PaymentGreen,
                            modifier = Modifier.testTag("customer_current_due_text")
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onCallClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.65f)
                    ),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.9f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("call_customer_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = appString(R.string.action_call),
                        modifier = Modifier.size(18.dp),
                        tint = EmeraldPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appString(R.string.action_call),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = EmeraldPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                OutlinedButton(
                    onClick = onEditClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.65f)
                    ),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.9f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("edit_customer_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = appString(R.string.action_edit),
                        modifier = Modifier.size(18.dp),
                        tint = InkPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appString(R.string.action_edit),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = InkPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                OutlinedButton(
                    onClick = onDeleteClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.65f)
                    ),
                    border = BorderStroke(1.dp, CreditRed.copy(alpha = 0.45f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("delete_customer_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = appString(R.string.action_delete),
                        modifier = Modifier.size(18.dp),
                        tint = CreditRed
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appString(R.string.action_delete),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = CreditRed,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
private fun TransactionHistoryCard(
    transaction: TransactionEntity,
    language: AppLanguage,
    onDeleteClick: () -> Unit
) {
    val isCredit = transaction.type == TransactionType.CREDIT
    val badgeBg = if (isCredit) CreditRedContainer else MintContainer.copy(alpha = 0.85f)
    val badgeFg = if (isCredit) CreditRed else PaymentGreen

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("transaction_card_${transaction.id}"),
        cornerRadius = 16.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = badgeBg,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = appString(
                                if (isCredit) R.string.action_credit_given
                                else R.string.action_payment_received
                            ),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = badgeFg,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = BanglaFormatters.formatBanglaDate(transaction.transactionDate, language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkSecondary
                    )
                }

                Text(
                    text = transaction.note.ifBlank { appString(R.string.label_no_note) },
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (transaction.note.isBlank()) InkSecondary else InkPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = BanglaFormatters.formatTaka(transaction.amount, language),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = badgeFg
            )

            IconButton(
                onClick = onDeleteClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("delete_tx_${transaction.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = appString(R.string.cd_delete_transaction),
                    tint = InkSecondary
                )
            }
        }
    }
}

@Composable
private fun EmptyHistoryCard() {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 18.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ReceiptLong,
                contentDescription = null,
                tint = EmeraldPrimary,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = appString(R.string.history_empty_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = InkPrimary
            )
            Text(
                text = appString(R.string.history_empty_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary
            )
        }
    }
}

private fun openPhoneDialer(context: Context, phone: String): Boolean {
    val cleanPhone = BanglaFormatters.normalizePhoneInput(phone)
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$cleanPhone"))
    return try {
        context.startActivity(intent)
        true
    } catch (_: ActivityNotFoundException) {
        false
    }
}

private fun openWhatsAppReminder(
    context: Context,
    phone: String,
    message: String
): Boolean {
    val url = BanglaFormatters.buildWhatsAppUrl(phone, message)
    val uri = Uri.parse(url)

    for (pkg in listOf("com.whatsapp", "com.whatsapp.w4b")) {
        val targeted = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage(pkg)
        }
        try {
            context.startActivity(targeted)
            return true
        } catch (_: ActivityNotFoundException) {
            // Try next package
        }
    }

    val genericBrowserIntent = Intent(Intent.ACTION_VIEW, uri)
    try {
        context.startActivity(genericBrowserIntent)
        return true
    } catch (_: ActivityNotFoundException) {
        // Fall through to share sheet
    }

    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    runCatching {
        context.startActivity(Intent.createChooser(shareIntent, null))
    }
    return false
}
