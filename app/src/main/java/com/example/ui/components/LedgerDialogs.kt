package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.data.local.TransactionType
import com.example.ui.theme.CreditRed
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.MintContainer
import com.example.ui.theme.OnMintContainer
import com.example.util.BanglaFormatters
import com.example.util.LocalAppLanguage
import com.example.util.appString

@Composable
fun AddOrEditCustomerDialog(
    initialName: String = "",
    initialPhone: String = "",
    isEditMode: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (name: String, phone: String, openingDue: Long?) -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var phone by remember { mutableStateOf(initialPhone) }
    var openingDueText by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var amountError by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(
            cornerRadius = 24.dp,
            alphaBoost = 0.14f,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = appString(
                        if (isEditMode) R.string.dialog_edit_customer_title
                        else R.string.dialog_add_customer_title
                    ),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = false
                    },
                    label = { Text(appString(R.string.field_customer_name)) },
                    placeholder = { Text(appString(R.string.hint_customer_name)) },
                    singleLine = true,
                    isError = nameError,
                    supportingText = if (nameError) {
                        { Text(appString(R.string.error_name_required)) }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("customer_name_input")
                )

                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        phoneError = false
                    },
                    label = { Text(appString(R.string.field_customer_phone)) },
                    placeholder = { Text(appString(R.string.hint_customer_phone)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    isError = phoneError,
                    supportingText = if (phoneError) {
                        { Text(appString(R.string.error_phone_required)) }
                    } else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("customer_phone_input")
                )

                if (!isEditMode) {
                    OutlinedTextField(
                        value = openingDueText,
                        onValueChange = {
                            openingDueText = it
                            amountError = false
                        },
                        label = { Text(appString(R.string.field_opening_due)) },
                        placeholder = { Text(appString(R.string.hint_amount)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = amountError,
                        supportingText = if (amountError) {
                            { Text(appString(R.string.error_amount_invalid)) }
                        } else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("customer_opening_due_input")
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(0.85f)
                            .height(50.dp)
                            .testTag("cancel_customer_dialog_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = appString(R.string.action_cancel),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Button(
                        onClick = {
                            val cleanName = name.trim()
                            val cleanPhone = BanglaFormatters.normalizePhoneInput(phone)
                            val digitsCount = cleanPhone.count { it.isDigit() }
                            val trimmedDue = openingDueText.trim()
                            val parsedDue = if (trimmedDue.isEmpty() || isEditMode) {
                                null
                            } else {
                                BanglaFormatters.parseTakaAmount(trimmedDue)
                            }

                            nameError = cleanName.isEmpty()
                            phoneError = digitsCount < 6
                            amountError = !isEditMode && trimmedDue.isNotEmpty() && parsedDue == null

                            if (!nameError && !phoneError && !amountError) {
                                onConfirm(cleanName, cleanPhone, parsedDue)
                            }
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1.25f)
                            .height(50.dp)
                            .testTag("save_customer_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = appString(R.string.action_save),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionEntryDialog(
    type: TransactionType,
    onDismiss: () -> Unit,
    onSave: (amount: Long, dateMillis: Long, note: String) -> Unit
) {
    val language = LocalAppLanguage.current
    var amountText by remember { mutableStateOf("") }
    var noteText by remember { mutableStateOf("") }
    var selectedDateMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var showDatePicker by remember { mutableStateOf(false) }
    var amountError by remember { mutableStateOf(false) }

    val isCredit = type == TransactionType.CREDIT
    val accentColor = if (isCredit) CreditRed else EmeraldPrimary
    val isToday = remember(selectedDateMillis) {
        BanglaFormatters.isSameDay(selectedDateMillis, System.currentTimeMillis())
    }

    Dialog(onDismissRequest = onDismiss) {
        GlassCard(
            cornerRadius = 24.dp,
            alphaBoost = 0.14f,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = appString(
                        if (isCredit) R.string.dialog_credit_title
                        else R.string.dialog_payment_title
                    ),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )

                OutlinedTextField(
                    value = amountText,
                    onValueChange = {
                        amountText = it
                        amountError = false
                    },
                    label = { Text(appString(R.string.field_amount)) },
                    placeholder = { Text(appString(R.string.hint_amount)) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = amountError,
                    supportingText = if (amountError) {
                        { Text(appString(R.string.error_amount_invalid)) }
                    } else null,
                    textStyle = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("transaction_amount_input")
                )

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = appString(R.string.field_date),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = isToday,
                            onClick = { selectedDateMillis = System.currentTimeMillis() },
                            label = {
                                Text(
                                    text = appString(R.string.label_today),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MintContainer,
                                selectedLabelColor = OnMintContainer
                            ),
                            modifier = Modifier.testTag("today_date_chip")
                        )

                        OutlinedButton(
                            onClick = { showDatePicker = true },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("pick_date_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = appString(R.string.action_pick_date)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = BanglaFormatters.formatBanglaDate(selectedDateMillis, language),
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text(appString(R.string.field_note)) },
                    placeholder = {
                        Text(
                            appString(
                                if (isCredit) R.string.hint_credit_note
                                else R.string.hint_payment_note
                            )
                        )
                    },
                    maxLines = 2,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("transaction_note_input")
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(0.85f)
                            .height(52.dp)
                            .testTag("cancel_transaction_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = appString(R.string.action_cancel),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Button(
                        onClick = {
                            val parsed = BanglaFormatters.parseTakaAmount(amountText)
                            if (parsed == null) {
                                amountError = true
                            } else {
                                onSave(parsed, selectedDateMillis, noteText.trim())
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentColor,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                        modifier = Modifier
                            .weight(1.25f)
                            .height(52.dp)
                            .testTag("save_transaction_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = appString(R.string.action_save_entry),
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = selectedDateMillis)
        val saveLabel = appString(R.string.action_save)
        val cancelLabel = appString(R.string.action_cancel)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            selectedDateMillis = millis
                        }
                        showDatePicker = false
                    }
                ) {
                    Text(saveLabel, maxLines = 1, softWrap = false)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(cancelLabel, maxLines = 1, softWrap = false)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun ConfirmDeleteDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White.copy(alpha = 0.92f),
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = CreditRed,
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("confirm_delete_button")
            ) {
                Text(
                    text = appString(R.string.action_confirm_delete),
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("cancel_delete_button")
            ) {
                Text(
                    text = appString(R.string.action_cancel),
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    )
}

@Composable
fun AboutDeveloperDialog(
    onDismiss: () -> Unit,
    onOpenGuide: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 24.dp,
            alpha = 0.94f
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.creator_avatar),
                    contentDescription = appString(R.string.about_headline),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(104.dp)
                        .clip(CircleShape)
                        .border(2.5.dp, EmeraldPrimary.copy(alpha = 0.75f), CircleShape)
                        .testTag("creator_avatar_image")
                )

                Text(
                    text = appString(R.string.about_headline),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = InkPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.testTag("about_headline_text")
                )

                Text(
                    text = appString(R.string.about_bio),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    ),
                    color = InkSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.testTag("about_bio_text")
                )

                Spacer(modifier = Modifier.height(2.dp))

                OutlinedButton(
                    onClick = {
                        onDismiss()
                        onOpenGuide()
                    },
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.2.dp, EmeraldPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("about_open_guide_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                        contentDescription = null,
                        tint = EmeraldPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appString(R.string.action_open_guide),
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                        fontWeight = FontWeight.Bold,
                        color = EmeraldPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = EmeraldPrimary,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("about_close_button")
                ) {
                    Text(
                        text = appString(R.string.action_close),
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}
