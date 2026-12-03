package com.nativelap.heartguard.view.screen.inquiry

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nativelap.heartguard.R
import com.nativelap.heartguard.ui.theme.HeartGuardBorderWidth
import com.nativelap.heartguard.ui.theme.HeartGuardComponentSize
import com.nativelap.heartguard.ui.theme.HeartGuardRadius
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.ui.theme.HeartGuardTheme
import com.nativelap.heartguard.ui.theme.extraColors
import com.nativelap.heartguard.view.component.BottomActionBar
import com.nativelap.heartguard.view.component.ResponsivePageContent
import com.nativelap.heartguard.view.component.account.WithdrawTopBar
import com.nativelap.heartguard.view.component.heartGuardCardShadow
import com.nativelap.heartguard.view.component.input.keyboardInputBounds
import com.nativelap.heartguard.view.component.temperature.RecordSaveButton
import com.nativelap.heartguard.viewmodel.inquiry.InquiryError
import com.nativelap.heartguard.viewmodel.inquiry.InquiryListState
import com.nativelap.heartguard.viewmodel.inquiry.InquiryScreenEvent
import com.nativelap.heartguard.viewmodel.inquiry.InquiryUiState

@Composable
fun InquiryScreen(
    uiState: InquiryUiState,
    onEvent: (InquiryScreenEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isListLoaded = uiState.listState is InquiryListState.Loaded
    val isInitialListLoading = uiState.listState is InquiryListState.Loading
    val failedListState = uiState.listState as? InquiryListState.Failed
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.extraColors.pageBackground,
        bottomBar = {
            BottomActionBar {
                RecordSaveButton(
                    title =
                        stringResource(R.string.inquiry_submit),
                    onClick = { onEvent(InquiryScreenEvent.SubmitClicked) },
                    enabled = uiState.canSubmitInquiry(),
                )
            }
        },
    ) { innerPadding ->
        ResponsivePageContent(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
        ) {
            WithdrawTopBar(
                title = stringResource(R.string.inquiry_register_title),
                backContentDescription = stringResource(R.string.common_back_description),
                onBackClick = { onEvent(InquiryScreenEvent.BackClicked) },
            )
            Column(
                modifier =
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = HeartGuardSpacing.AccountContentHorizontal)
                        .padding(top = HeartGuardSpacing.Item, bottom = HeartGuardSpacing.Section),
                verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Item),
            ) {
                Text(
                    text =
                        stringResource(R.string.inquiry_register_description) + "\n" +
                            stringResource(R.string.inquiry_reply_note),
                    color = MaterialTheme.extraColors.secondaryText,
                    style = MaterialTheme.typography.bodySmall,
                )
                InquiryInputField(
                    label = stringResource(R.string.inquiry_subject),
                    placeholder = stringResource(R.string.inquiry_subject_placeholder),
                    value = uiState.title,
                    onValueChange = { onEvent(InquiryScreenEvent.TitleChanged(it)) },
                    enabled = !uiState.isSubmitting,
                )
                InquiryInputField(
                    label = stringResource(R.string.inquiry_content),
                    placeholder = stringResource(R.string.inquiry_content_placeholder),
                    value = uiState.content,
                    onValueChange = { onEvent(InquiryScreenEvent.ContentChanged(it)) },
                    minHeight = HeartGuardComponentSize.InquiryBodyFieldHeight,
                    minLines = 6,
                    characterCount = uiState.content.codePointCount(0, uiState.content.length),
                    enabled = !uiState.isSubmitting,
                )
                if (uiState.isSubmitting) {
                    Text(stringResource(R.string.inquiry_submitting), color = MaterialTheme.extraColors.secondaryText)
                }
                if (!isListLoaded) {
                    val listError = failedListState?.error
                    Text(
                        stringResource(
                            when {
                                isInitialListLoading -> R.string.inquiry_list_checking
                                listError != null -> listError.messageResource()
                                else -> R.string.inquiry_list_check_required
                            },
                        ),
                        color =
                            if (listError != null) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.extraColors.secondaryText
                            },
                    )
                    if (failedListState != null) {
                        androidx.compose.material3.TextButton(
                            onClick = { onEvent(InquiryScreenEvent.VerifySubmissionClicked) },
                        ) {
                            Text(stringResource(R.string.inquiry_submission_check_action))
                        }
                    }
                }
                uiState.submissionError?.let { error ->
                    Text(stringResource(error.messageResource()), color = MaterialTheme.colorScheme.error)
                }
                if (uiState.requiresListCheckBeforeResubmission) {
                    Text(
                        stringResource(R.string.inquiry_submission_check_required),
                        color = MaterialTheme.extraColors.secondaryText,
                    )
                    androidx.compose.material3.TextButton(
                        onClick = { onEvent(InquiryScreenEvent.VerifySubmissionClicked) },
                    ) {
                        Text(stringResource(R.string.inquiry_submission_check_action))
                    }
                }
                uiState.submissionCheckResult?.let { result ->
                    val message =
                        if (result ==
                            com.nativelap.heartguard.viewmodel.inquiry.InquirySubmissionCheckResult.Found
                        ) {
                            R.string.inquiry_submission_found
                        } else {
                            R.string.inquiry_submission_not_found
                        }
                    Text(stringResource(message), color = MaterialTheme.extraColors.secondaryText)
                }
            }
        }
    }
}

private fun InquiryError.messageResource(): Int =
    when (this) {
        InquiryError.LoginRequired -> R.string.inquiry_login_required
        InquiryError.Network -> R.string.inquiry_network_error
        InquiryError.RequestRejected -> R.string.inquiry_request_rejected
        InquiryError.AccessDenied -> R.string.inquiry_access_denied
        InquiryError.SiteNotSelected -> R.string.site_not_selected
        InquiryError.Server -> R.string.inquiry_server_error
        InquiryError.UnreadableResponse -> R.string.inquiry_response_error
        InquiryError.ListCheckRequired -> R.string.inquiry_list_check_required
        InquiryError.LocalStorage -> R.string.inquiry_local_storage_error
        InquiryError.Unknown -> R.string.inquiry_unknown_error
    }

@Composable
private fun InquiryInputField(
    label: String,
    placeholder: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    minHeight: androidx.compose.ui.unit.Dp = HeartGuardComponentSize.TextFieldHeight,
    minLines: Int = 1,
    characterCount: Int? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = MaterialTheme.extraColors.strongText,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
        )
        val textFieldInteractionSource = remember { MutableInteractionSource() }
        val isFocused by textFieldInteractionSource.collectIsFocusedAsState()
        val fieldShape = RoundedCornerShape(HeartGuardRadius.Card)
        val fieldBorderColor =
            if (isFocused) {
                MaterialTheme.extraColors.authPrimary
            } else if (enabled) {
                MaterialTheme.extraColors.inputBorder
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        val fieldColors =
            TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                disabledContainerColor = MaterialTheme.colorScheme.surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
            )
        if (characterCount == null) {
            TextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = HeartGuardSpacing.Compact)
                        .heartGuardCardShadow(shape = fieldShape)
                        .background(MaterialTheme.colorScheme.surface, fieldShape)
                        .border(
                            width =
                                if (isFocused) {
                                    2.dp
                                } else {
                                    HeartGuardBorderWidth.Divider
                                },
                            color = fieldBorderColor,
                            shape = fieldShape,
                        ).semantics { contentDescription = label }
                        .heightIn(min = minHeight)
                        .keyboardInputBounds(),
                placeholder = { Text(placeholder) },
                minLines = minLines,
                singleLine = minLines == 1,
                shape = fieldShape,
                colors = fieldColors,
                interactionSource = textFieldInteractionSource,
            )
        } else {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = HeartGuardSpacing.Compact)
                        .heightIn(min = minHeight, max = minHeight)
                        .heartGuardCardShadow(shape = fieldShape)
                        .background(MaterialTheme.colorScheme.surface, fieldShape)
                        .border(
                            width =
                                if (isFocused) {
                                    2.dp
                                } else {
                                    HeartGuardBorderWidth.Divider
                                },
                            color = fieldBorderColor,
                            shape = fieldShape,
                        ),
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    TextField(
                        value = value,
                        onValueChange = onValueChange,
                        enabled = enabled,
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .keyboardInputBounds()
                                .semantics { contentDescription = label },
                        placeholder = { Text(placeholder) },
                        minLines = minLines,
                        singleLine = false,
                        shape = fieldShape,
                        colors = fieldColors,
                        interactionSource = textFieldInteractionSource,
                    )
                    Text(
                        text = stringResource(R.string.inquiry_content_limit, characterCount),
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = HeartGuardSpacing.Card,
                                    vertical = HeartGuardSpacing.Compact,
                                ),
                        textAlign = TextAlign.End,
                        color = MaterialTheme.extraColors.secondaryText,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 402, heightDp = 874)
@Composable
private fun InquiryScreenPreview() {
    HeartGuardTheme { InquiryScreen(uiState = InquiryUiState(), onEvent = {}) }
}
