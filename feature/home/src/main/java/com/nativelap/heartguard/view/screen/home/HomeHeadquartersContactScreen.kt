package com.nativelap.heartguard.view.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.nativelap.heartguard.feature.home.R
import com.nativelap.heartguard.ui.theme.HeartGuardSpacing
import com.nativelap.heartguard.view.component.HeartGuardSheetSurface
import com.nativelap.heartguard.view.component.emergency.EmergencyContactCard
import com.nativelap.heartguard.designsystem.R as SharedR

@Composable
fun HomeHeadquartersContactScreen(
    phoneNumber: String,
    isCallEnabled: Boolean,
    onCallClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    HeartGuardSheetSurface(modifier = modifier) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .verticalScroll(rememberScrollState())
                    .padding(
                        horizontal = HeartGuardSpacing.RecordPhotoCardHorizontal,
                        vertical = HeartGuardSpacing.LargeSection,
                    ),
            verticalArrangement = Arrangement.spacedBy(HeartGuardSpacing.Section),
        ) {
            Text(
                text = stringResource(R.string.home_manager_contact_title),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            )

            EmergencyContactCard(
                contactTitle = stringResource(SharedR.string.emergency_contact_title),
                contactName = stringResource(R.string.home_manager_contact_name),
                phoneNumber = phoneNumber,
                onCallClick = onCallClick,
                isCallEnabled = isCallEnabled,
            )
        }
    }
}
