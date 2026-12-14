package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.CustomerSummary
import com.example.ui.components.AboutDeveloperDialog
import com.example.ui.components.AddOrEditCustomerDialog
import com.example.ui.components.GlassBackdrop
import com.example.ui.components.GlassBottomBarSurface
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassHeroCard
import com.example.ui.components.GlassTopBarSurface
import com.example.ui.components.MarbleCustomerCardContainer
import com.example.ui.theme.CreditRed
import com.example.ui.theme.CreditRedContainer
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GlassBorderHighlight
import com.example.ui.theme.GlassBorderTint
import com.example.ui.theme.GoldMarbleInk
import com.example.ui.theme.GoldMarbleSubInk
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.MintContainer
import com.example.ui.theme.OnCreditRedContainer
import com.example.ui.theme.OnMintContainer
import com.example.ui.theme.PaymentGreen
import com.example.ui.theme.PaymentGreenContainer
import com.example.ui.viewmodel.HomeViewModel
import com.example.util.AppLanguage
import com.example.util.BanglaFormatters
import com.example.util.LocalAppLanguage
import com.example.util.LocalAppResources
import com.example.util.appString
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onCustomerClick: (Long) -> Unit,
    onOpenBackup: () -> Unit,
    onOpenGuide: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val language = LocalAppLanguage.current
    val appResources = LocalAppResources.current
    var showAddCustomerDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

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
                            .padding(horizontal = 8.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { showAboutDialog = true },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("left_three_dot_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = appString(R.string.cd_about_menu),
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Image(
                            painter = painterResource(id = R.drawable.ic_app_logo_user),
                            contentDescription = appString(R.string.app_name),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .border(
                                    width = 1.5.dp,
                                    color = Color.White.copy(alpha = 0.65f),
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .testTag("app_header_logo")
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = appString(R.string.home_title),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = appString(R.string.home_subtitle),
                                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp),
                                color = Color.White.copy(alpha = 0.88f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            LanguageSwitchPill(
                                currentLanguage = language,
                                onToggle = viewModel::toggleLanguage
                            )

                            Button(
                                onClick = onOpenBackup,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White.copy(alpha = 0.22f),
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 9.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.35f),
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    .testTag("backup_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Backup,
                                    contentDescription = appString(R.string.action_backup),
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = appString(R.string.action_backup),
                                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            },
            bottomBar = {
                GlassBottomBarSurface {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(
                            onClick = { showAddCustomerDialog = true },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = EmeraldPrimary.copy(alpha = 0.92f),
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .widthIn(max = 600.dp)
                                .fillMaxWidth()
                                .height(58.dp)
                                .border(
                                    width = 1.dp,
                                    color = Color.White.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .testTag("add_customer_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = appString(R.string.action_add_customer),
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = appString(R.string.action_add_customer),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        SummaryDashboardSection(
                            totalDueAll = uiState.dailySummary.totalDueAll,
                            todayCredit = uiState.dailySummary.todayCredit,
                            todayPayment = uiState.dailySummary.todayPayment,
                            language = language
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = uiState.searchQuery,
                            onValueChange = viewModel::onSearchQueryChange,
                            placeholder = {
                                Text(
                                    text = appString(R.string.search_placeholder),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = appString(R.string.cd_search_icon),
                                    tint = EmeraldPrimary
                                )
                            },
                            trailingIcon = {
                                if (uiState.searchQuery.isNotEmpty()) {
                                    IconButton(
                                        onClick = { viewModel.onSearchQueryChange("") },
                                        modifier = Modifier.testTag("clear_search_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = appString(R.string.cd_clear_search)
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(18.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.82f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.68f),
                                focusedBorderColor = EmeraldPrimary,
                                unfocusedBorderColor = GlassBorderHighlight
                            ),
                            textStyle = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = 1.dp,
                                    brush = Brush.linearGradient(
                                        colors = listOf(GlassBorderHighlight, GlassBorderTint)
                                    ),
                                    shape = RoundedCornerShape(18.dp)
                                )
                                .testTag("customer_search_input")
                        )
                    }

                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = appString(R.string.customer_list_header),
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = InkPrimary
                                )
                                Text(
                                    text = appString(R.string.customer_list_sort_hint),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkSecondary
                                )
                            }
                            Surface(
                                color = EmeraldPrimary,
                                shape = RoundedCornerShape(22.dp),
                                shadowElevation = 3.dp,
                                modifier = Modifier
                                    .border(
                                        width = 1.5.dp,
                                        color = Color.White.copy(alpha = 0.85f),
                                        shape = RoundedCornerShape(22.dp)
                                    )
                                    .testTag("highlighted_customer_count_badge")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.People,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = appString(
                                            R.string.customer_count_format,
                                            BanglaFormatters.formatCount(uiState.customers.size, language)
                                        ),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = Color.White,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                            }
                        }
                    }

                    if (uiState.customers.isEmpty() && !uiState.isLoading) {
                        item {
                            EmptyCustomersCard(
                                isSearchActive = uiState.searchQuery.isNotBlank(),
                                onOpenGuide = onOpenGuide
                            )
                        }
                    } else {
                        itemsIndexed(
                            items = uiState.customers,
                            key = { _, customer -> customer.id }
                        ) { index, customer ->
                            CustomerListCard(
                                customer = customer,
                                language = language,
                                isGreenMarble = (index % 2 == 0),
                                veinVariant = index,
                                onClick = { onCustomerClick(customer.id) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddCustomerDialog) {
        val openingNote = appString(R.string.opening_due_note)
        AddOrEditCustomerDialog(
            isEditMode = false,
            onDismiss = { showAddCustomerDialog = false },
            onConfirm = { name, phone, openingDue ->
                showAddCustomerDialog = false
                viewModel.addCustomer(
                    name = name,
                    phone = phone,
                    openingDue = openingDue,
                    openingNote = openingNote
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(appResources.getString(R.string.msg_customer_added))
                    }
                }
            }
        )
    }

    if (showAboutDialog) {
        AboutDeveloperDialog(
            onDismiss = { showAboutDialog = false },
            onOpenGuide = onOpenGuide
        )
    }
}

@Composable
private fun LanguageSwitchPill(
    currentLanguage: AppLanguage,
    onToggle: () -> Unit
) {
    val toggleCd = appString(R.string.cd_toggle_language)
    val isBangla = currentLanguage == AppLanguage.BANGLA

    Surface(
        color = Color.White.copy(alpha = 0.20f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .height(48.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, Color.White.copy(alpha = 0.42f), RoundedCornerShape(14.dp))
            .clickable(role = Role.Button, onClick = onToggle)
            .semantics { contentDescription = toggleCd }
            .testTag("language_toggle_button")
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            LanguageChipSegment(
                label = appString(R.string.lang_bn_short),
                selected = isBangla
            )
            LanguageChipSegment(
                label = appString(R.string.lang_en_short),
                selected = !isBangla
            )
        }
    }
}

@Composable
private fun LanguageChipSegment(
    label: String,
    selected: Boolean
) {
    Surface(
        color = if (selected) Color.White.copy(alpha = 0.94f) else Color.Transparent,
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            ),
            color = if (selected) EmeraldPrimary else Color.White,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun SummaryDashboardSection(
    totalDueAll: Long,
    todayCredit: Long,
    todayPayment: Long,
    language: AppLanguage
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        GlassHeroCard(cornerRadius = 24.dp) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = appString(R.string.summary_total_due),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.92f)
                )
                Text(
                    text = BanglaFormatters.formatTaka(totalDueAll, language),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.testTag("total_due_all_text")
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DailyStatCard(
                label = appString(R.string.summary_today_credit),
                amount = todayCredit,
                language = language,
                accentColor = CreditRed,
                badgeBackground = CreditRedContainer,
                modifier = Modifier
                    .weight(1f)
                    .testTag("today_credit_card")
            )
            DailyStatCard(
                label = appString(R.string.summary_today_collection),
                amount = todayPayment,
                language = language,
                accentColor = PaymentGreen,
                badgeBackground = PaymentGreenContainer,
                modifier = Modifier
                    .weight(1f)
                    .testTag("today_collection_card")
            )
        }
    }
}

@Composable
private fun DailyStatCard(
    label: String,
    amount: Long,
    language: AppLanguage,
    accentColor: Color,
    badgeBackground: Color,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier,
        cornerRadius = 18.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                color = badgeBackground,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Text(
                text = BanglaFormatters.formatTaka(amount, language),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = accentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CustomerListCard(
    customer: CustomerSummary,
    language: AppLanguage,
    isGreenMarble: Boolean,
    veinVariant: Int,
    onClick: () -> Unit
) {
    MarbleCustomerCardContainer(
        isGreenMarble = isGreenMarble,
        veinVariant = veinVariant,
        cornerRadius = 18.dp,
        modifier = Modifier
            .clickable(onClick = onClick)
            .testTag("customer_card_${customer.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(
                        if (isGreenMarble) Color.White.copy(alpha = 0.22f)
                        else Color.White.copy(alpha = 0.72f)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isGreenMarble) Color.White.copy(alpha = 0.55f) else Color.White,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = customer.name.firstOrNull()?.toString() ?: "?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (isGreenMarble) Color.White else GoldMarbleInk
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = customer.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isGreenMarble) Color.White else GoldMarbleInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = BanglaFormatters.formatPhoneDisplay(customer.phone, language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isGreenMarble) Color.White.copy(alpha = 0.90f) else GoldMarbleSubInk,
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                color = Color.White.copy(alpha = 0.94f),
                shape = RoundedCornerShape(12.dp)
            ) {
                CustomerDueAmountBlock(
                    customer = customer,
                    language = language,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = if (isGreenMarble) Color.White.copy(alpha = 0.90f) else GoldMarbleSubInk
            )
        }
    }
}

@Composable
private fun CustomerDueAmountBlock(
    customer: CustomerSummary,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End
    ) {
        when {
            customer.totalDue > 0L -> {
                Text(
                    text = BanglaFormatters.formatTaka(customer.totalDue, language),
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    fontWeight = FontWeight.Bold,
                    color = CreditRed,
                    maxLines = 1,
                    softWrap = false
                )
                Text(
                    text = appString(R.string.label_due),
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 12.sp),
                    color = OnCreditRedContainer,
                    maxLines = 1,
                    softWrap = false
                )
            }
            customer.totalDue < 0L -> {
                Text(
                    text = BanglaFormatters.formatTaka(-customer.totalDue, language),
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    fontWeight = FontWeight.Bold,
                    color = PaymentGreen,
                    maxLines = 1,
                    softWrap = false
                )
                Text(
                    text = appString(R.string.status_advance),
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 12.sp),
                    color = PaymentGreen,
                    maxLines = 1,
                    softWrap = false
                )
            }
            else -> {
                Surface(
                    color = PaymentGreenContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = appString(R.string.status_settled),
                            tint = PaymentGreen,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = appString(R.string.status_settled),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = PaymentGreen,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyCustomersCard(
    isSearchActive: Boolean,
    onOpenGuide: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 18.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.PersonOutline,
                contentDescription = null,
                tint = EmeraldPrimary,
                modifier = Modifier.size(48.dp)
            )
            Text(
                text = appString(R.string.empty_customers_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = InkPrimary
            )
            Text(
                text = appString(
                    if (isSearchActive) R.string.empty_search_hint else R.string.empty_customers_hint
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary
            )
            if (!isSearchActive) {
                OutlinedButton(
                    onClick = onOpenGuide,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.2.dp, EmeraldPrimary),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.72f)
                    ),
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .height(48.dp)
                        .testTag("empty_open_guide_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                        contentDescription = null,
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appString(R.string.action_open_guide),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}
