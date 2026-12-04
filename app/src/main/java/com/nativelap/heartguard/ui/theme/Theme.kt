package com.nativelap.heartguard.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class HeartGuardExtraColors(
    val success: Color,
    val warning: Color,
    val mutedText: Color,
    val cardBorder: Color,
    val infoContainer: Color,
    val cameraContainer: Color,
    val disabledContent: Color,
    val disabledText: Color,
    val primaryDisabledContainer: Color,
    val disabledInputBackground: Color,
    val authInputBackground: Color,
    val sheetBackground: Color,
    val photoContainer: Color,
    val alertContainer: Color,
    val successContainer: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val coldWaveWarningContainer: Color,
    val onColdWaveWarningContainer: Color,
    val authBackground: Color,
    val authPrimary: Color,
    val authOnSurface: Color,
    val authOnSurfaceVariant: Color,
    val homeMetricContainer: Color,
    val homeMutedText: Color,
    val homeTimelineTrack: Color,
    val homeTimelineActive: Color,
    val homeTimelineDotBorder: Color,
    val homeTimelineCurrentRing: Color,
    val homeContactAlertContainer: Color,
    val checklistComplete: Color,
    val checklistCompletedText: Color,
    val checklistDivider: Color,
    val pageBackground: Color,
    val siteSelectedContainer: Color,
    val siteSelectedBorder: Color,
    val siteSelectedLabel: Color,
    val siteUnselectedContainer: Color,
    val siteUnselectedBorder: Color,
    val siteUnselectedText: Color,
    val phoneSecurityText: Color,
    val temperatureRiseContainer: Color,
    val onTemperatureRiseContainer: Color,
    val temperatureDeltaNonPositiveContainer: Color,
    val onTemperatureDeltaNonPositiveContainer: Color,
    val strongText: Color,
    val secondaryText: Color,
    // 입력 칸 비포커스 경계 전용 색이다. 글자용 secondaryText와 분리해, 글자 대비를 올려도 경계 색(3:1 이상)은 그대로 둔다.
    val inputBorder: Color,
    val tertiaryText: Color,
    val subtleDivider: Color,
    val overlayScrim: Color,
    val dangerContainer: Color,
    val emergencyCall: Color,
    val emergencyCallContainer: Color,
    val emergencyCalling: Color,
    val emergencyCallingContainer: Color,
    val emergencyContactPhone: Color,
    val inputFieldBackground: Color,
    val notificationBorder: Color,
    val notificationUnreadSurface: Color,
    val notificationIconSurface: Color,
    val notificationAlertSurface: Color,
    val notificationNeutralSurface: Color,
    val notificationBody: Color,
    val notificationMeta: Color,
    val notificationRecordIcon: Color,
    val notificationNeutralIcon: Color,
    val bottomSheetSurface: Color,
    val bottomSheetGrabHandle: Color,
    val calendarWeekdayText: Color,
    val calendarSundayText: Color,
    val calendarDisabledText: Color,
    val captionText: Color,
    val sheetOptionDivider: Color,
    val sheetCancelContainer: Color,
    val sheetDestructiveText: Color,
    val cardShadowAmbient: Color,
    val cardShadowSpot: Color,
    // 선택된 필터 칩의 면 색이다. 흰 글자와 4.5:1 이상이며, 주 버튼 색(primary)과 분리해 쓴다.
    val selectedChipContainer: Color,
    // 현재 기간 상태 칩(체크리스트)의 면 색이다. 선택 상태가 아니라 상태 표시이며, 흰 글자 대비 6.09:1(#FFFFFF 기준)이다.
    val currentPeriodChipContainer: Color,
)

val LocalHeartGuardExtraColors =
    staticCompositionLocalOf<HeartGuardExtraColors> {
        error("HeartGuardExtraColors is not provided.")
    }

val MaterialTheme.extraColors: HeartGuardExtraColors
    @Composable
    @ReadOnlyComposable
    get() = LocalHeartGuardExtraColors.current

private val primaryBlueColor = Color(0xFF2879EA)
private val onPrimaryColor = Color(0xFFFFFFFF)
private val primaryContainerColor = Color(0xFFEAF3FF)
private val onPrimaryContainerColor = Color(0xFF0D3B78)
private val secondaryColor = Color(0xFF4A4A4A)
private val onSecondaryColor = Color(0xFFFFFFFF)
private val secondaryContainerColor = Color(0xFFF1F1F1)
private val onSecondaryContainerColor = Color(0xFF202020)
private val tertiaryColor = Color(0xFFFFA726)
private val onTertiaryColor = Color(0xFF2A1700)
private val tertiaryContainerColor = Color(0xFFFFE9C7)
private val onTertiaryContainerColor = Color(0xFF4A2800)
private val backgroundColor = Color.White
private val onBackgroundColor = Color(0xFF000000)
private val surfaceColor = Color(0xFFFFFFFF)
private val onSurfaceColor = Color(0xFF000000)
private val surfaceVariantColor = Color(0xFFF8F8F8)
private val onSurfaceVariantColor = Color(0xFF666666)
private val outlineColor = Color(0xFFE1E1E2)
private val outlineVariantColor = Color(0xFFF0F0F0)
private val errorColor = Color(0xFFE53935)
private val onErrorColor = Color(0xFFFFFFFF)
private val errorContainerColor = Color(0xFFFFDAD6)
private val onErrorContainerColor = Color(0xFF410002)
private val successColor = Color(0xFF4CAF50)
private val warningColor = Color(0xFFFFA726)
private val mutedTextColor = Color(0xFF77767A)
private val cardBorderColor = Color(0xFFE5E5E5)
private val infoContainerColor = Color(0xFFEAF3FF)
private val cameraContainerColor = Color(0xFFEAF3FF)
private val disabledContentColor = Color(0xFFCCCCCC)
private val disabledTextColor = Color(0xFFAEB3C4)

// Figma 26·27 비활성 "변경하기" 버튼: primary(#2879EA) 35% 불투명도.
private val primaryDisabledContainerColor = Color(0x592879EA)
private val disabledInputBackgroundColor = Color(0xFFEDF0F5)
private val authInputBackgroundColor = Color(0xFFF8FAFF)
private val sheetBackgroundColor = Color.White
private val photoContainerColor = Color(0xFFE7F2FF)
private val alertContainerColor = Color(0xFFFFEEEE)
private val successContainerColor = Color(0xFFE2F5EA)
private val warningContainerColor = Color(0xFFFFE2D6)
private val onWarningContainerColor = Color(0xFFFF6B00)
private val coldWaveWarningContainerColor = Color(0xFFD3F3FF)
private val onColdWaveWarningContainerColor = Color(0xFF199EF7)
private val authBackgroundColor = Color(0xFFFFFFFF)
private val authPrimaryColor = Color(0xFF467EE5)
private val authOnSurfaceColor = Color(0xFF202632)

// 플레이스홀더·보조 글자 색이다. 흰 면에서 5.34:1, #F1F1F1 칩 면에서 4.73:1이다.
private val authOnSurfaceVariantColor = Color(0xFF646B7B)
private val homeMetricContainerColor = Color(0xFFEBF0FB)
private val homeMutedTextColor = Color(0xFF54596B)
private val homeTimelineTrackColor = Color(0xFFE8EBF2)
private val homeTimelineActiveColor = Color(0xFF4470ED)
private val homeTimelineDotBorderColor = Color(0xFFBFC2CC)

// 현재 체크 시점 링은 활성 파랑(#4470ED)의 16% 투명도다.
private val homeTimelineCurrentRingColor = Color(0x294470ED)
private val homeContactAlertContainerColor = Color(0xFFFEE2E2)
private val checklistCompleteColor = Color(0xFF1F9D55)
private val checklistCompletedTextColor = Color(0xFF9CA3AF)
private val checklistDividerColor = Color(0xFFE8EBF5)

// 페이지·시트·상하단 바 배경은 순백(#FFFFFF)이다. 카드와 배경의 경계는 색이 아니라 heartGuardCardShadow 그림자가 맡는다.
private val pageBackgroundColor = Color(0xFFFFFFFF)
private val siteSelectedContainerColor = Color(0xFFEAF2FF)
private val siteSelectedBorderColor = Color(0xFF2E80ED)
private val siteSelectedLabelColor = Color(0xFF1454A6)
private val siteUnselectedContainerColor = Color(0xFFE1E6EC)
private val siteUnselectedBorderColor = Color(0xFF909BAA)
private val siteUnselectedTextColor = Color(0xFF556171)
private val phoneSecurityTextColor = Color(0xFF9CA3AF)
private val temperatureRiseContainerColor = Color(0xFFFFDDE2)
private val onTemperatureRiseContainerColor = Color(0xFFFF6172)
private val temperatureDeltaNonPositiveContainerColor = Color(0xFFD6D2FF)
private val onTemperatureDeltaNonPositiveContainerColor = Color(0xFF7E61FF)

// 메뉴 드로어·회원탈퇴 화면에서 공통으로 쓰는 본문 강조/보조/3차 텍스트 색이다.
private val strongTextColor = Color(0xFF1F2633)

// 보조 글자 색이다. 흰 면과 페이지 배경(#FFFFFF)에서 5.34:1, #F1F1F1 칩 면에서 4.73:1이다(WCAG 4.5:1 이상).
private val secondaryTextColor = Color(0xFF646B7B)

// 입력 칸 비포커스 경계 색이다. 흰 면(페이지 배경 #FFFFFF 포함)에서 3.04:1로 WCAG 1.4.11(비텍스트 3:1 이상)의 최소선을 넘는다.
// 이전 #788294(3.88:1)보다 연하게 바꿨다. 이보다 연해지면 3:1 미만이 되므로 더 내리지 않는다. 포커스(authPrimary 2dp)와 오류 색은 따로 쓴다.
private val inputBorderColor = Color(0xFF929498)
private val tertiaryTextColor = Color(0xFFAEB3C4)
private val subtleDividerColor = Color(0xFFE5EBF2)

// 드로어 뒤 화면을 가리는 딤으로, Figma의 검정 40% 투명도다.
private val overlayScrimColor = Color(0x66000000)

// 회원탈퇴 경고 아이콘 배지처럼 되돌릴 수 없는 동작을 알리는 옅은 빨강 배경이다.
private val dangerContainerColor = Color(0xFFFDEBEB)

// Figma 03_긴급상황(호출 전)·04_호출중의 원형 호출 버튼과 바깥 링, 연락처 전화번호 색이다.
private val emergencyCallColor = Color(0xFFFA463F)
private val emergencyCallContainerColor = Color(0xFFF9D7D7)
private val emergencyCallingColor = Color(0xFFFAA33F)
private val emergencyCallingContainerColor = Color(0xFFF9EBD7)
private val emergencyContactPhoneColor = Color(0xFF1169FA)

// Figma 온도계 데이터 직접 입력 카드의 입력칸 배경(중립 회색)이다.
private val inputFieldBackgroundColor = Color(0xFFF6F6F7)
private val notificationBorderColor = Color(0xFFE8EBF5)
private val notificationUnreadSurfaceColor = Color(0xFFF4F7FE)
private val notificationIconSurfaceColor = Color(0xFFEDF1FB)
private val notificationAlertSurfaceColor = Color(0xFFFFECEC)
private val notificationNeutralSurfaceColor = Color(0xFFF1F2F5)
private val notificationBodyColor = Color(0xFF54596B)
private val notificationMetaColor = Color(0xFF6B7280)
private val notificationRecordIconColor = Color(0xFF20A15D)
private val notificationNeutralIconColor = Color(0xFF373B45)

// 기록 날짜 선택 시트와 주간 스트립(Figma 1867:1035, 1864:1038)에서 쓰는 시트 배경·그랩버·달력 요일·비활성 날짜 색이다.
private val bottomSheetSurfaceColor = Color(0xFFF9FBFC)
private val bottomSheetGrabHandleColor = Color(0xFFD5DAE3)
private val calendarWeekdayTextColor = Color(0xFF8A93A3)
private val calendarSundayTextColor = Color(0xFFE5484D)
private val calendarDisabledTextColor = Color(0xFFC0C6D0)
private val captionTextColor = Color(0xFF6B7280)

// 프로필 사진 변경 시트(Figma 1867:1329)의 옵션 구분선, 취소 버튼 배경, 삭제 옵션 글자 색이다.
private val sheetOptionDividerColor = Color(0xFFEEF1F5)
private val sheetCancelContainerColor = Color(0xFFEEF1F5)
private val sheetDestructiveTextColor = Color(0xFFE5484D)

// 흰 페이지 위 카드·입력 칸·그룹 행을 띄우는 그림자의 주변광과 점광 색이다. 날씨 카드의 Surface 기본 그림자와 같은 검정 불투명 값이다.
// 이전 알파 10%·16%는 흰 배경에서 카드 경계가 거의 보이지 않았다.
private val cardShadowAmbientColor = Color(0xFF000000)
private val cardShadowSpotColor = Color(0xFF000000)

// 선택 칩 면 색이다. 흰 글자 대비 6.09:1(#FFFFFF 기준)이며, 주 버튼 #2879EA(흰 글자 4.19:1)는 바꾸지 않는다.
private val selectedChipContainerColor = Color(0xFF1F5FBF)

// 현재 기간 상태 칩 면 색이다. 값은 선택 칩과 같지만 용도가 달라 별도 토큰으로 둔다(흰 글자 대비 6.09:1). 주 버튼 #2879EA는 바꾸지 않는다.
private val currentPeriodChipContainerColor = Color(0xFF1F5FBF)

private val HeartGuardColorScheme =
    lightColorScheme(
        primary = primaryBlueColor,
        onPrimary = onPrimaryColor,
        primaryContainer = primaryContainerColor,
        onPrimaryContainer = onPrimaryContainerColor,
        secondary = secondaryColor,
        onSecondary = onSecondaryColor,
        secondaryContainer = secondaryContainerColor,
        onSecondaryContainer = onSecondaryContainerColor,
        tertiary = tertiaryColor,
        onTertiary = onTertiaryColor,
        tertiaryContainer = tertiaryContainerColor,
        onTertiaryContainer = onTertiaryContainerColor,
        background = backgroundColor,
        onBackground = onBackgroundColor,
        surface = surfaceColor,
        onSurface = onSurfaceColor,
        surfaceVariant = surfaceVariantColor,
        onSurfaceVariant = onSurfaceVariantColor,
        outline = outlineColor,
        outlineVariant = outlineVariantColor,
        error = errorColor,
        onError = onErrorColor,
        errorContainer = errorContainerColor,
        onErrorContainer = onErrorContainerColor,
    )

private val heartGuardExtraColors =
    HeartGuardExtraColors(
        success = successColor,
        warning = warningColor,
        mutedText = mutedTextColor,
        cardBorder = cardBorderColor,
        infoContainer = infoContainerColor,
        cameraContainer = cameraContainerColor,
        disabledContent = disabledContentColor,
        disabledText = disabledTextColor,
        primaryDisabledContainer = primaryDisabledContainerColor,
        disabledInputBackground = disabledInputBackgroundColor,
        authInputBackground = authInputBackgroundColor,
        sheetBackground = sheetBackgroundColor,
        photoContainer = photoContainerColor,
        alertContainer = alertContainerColor,
        successContainer = successContainerColor,
        warningContainer = warningContainerColor,
        onWarningContainer = onWarningContainerColor,
        coldWaveWarningContainer = coldWaveWarningContainerColor,
        onColdWaveWarningContainer = onColdWaveWarningContainerColor,
        authBackground = authBackgroundColor,
        authPrimary = authPrimaryColor,
        authOnSurface = authOnSurfaceColor,
        authOnSurfaceVariant = authOnSurfaceVariantColor,
        homeMetricContainer = homeMetricContainerColor,
        homeMutedText = homeMutedTextColor,
        homeTimelineTrack = homeTimelineTrackColor,
        homeTimelineActive = homeTimelineActiveColor,
        homeTimelineDotBorder = homeTimelineDotBorderColor,
        homeTimelineCurrentRing = homeTimelineCurrentRingColor,
        homeContactAlertContainer = homeContactAlertContainerColor,
        checklistComplete = checklistCompleteColor,
        checklistCompletedText = checklistCompletedTextColor,
        checklistDivider = checklistDividerColor,
        pageBackground = pageBackgroundColor,
        siteSelectedContainer = siteSelectedContainerColor,
        siteSelectedBorder = siteSelectedBorderColor,
        siteSelectedLabel = siteSelectedLabelColor,
        siteUnselectedContainer = siteUnselectedContainerColor,
        siteUnselectedBorder = siteUnselectedBorderColor,
        siteUnselectedText = siteUnselectedTextColor,
        phoneSecurityText = phoneSecurityTextColor,
        temperatureRiseContainer = temperatureRiseContainerColor,
        onTemperatureRiseContainer = onTemperatureRiseContainerColor,
        temperatureDeltaNonPositiveContainer = temperatureDeltaNonPositiveContainerColor,
        onTemperatureDeltaNonPositiveContainer = onTemperatureDeltaNonPositiveContainerColor,
        strongText = strongTextColor,
        secondaryText = secondaryTextColor,
        inputBorder = inputBorderColor,
        tertiaryText = tertiaryTextColor,
        subtleDivider = subtleDividerColor,
        overlayScrim = overlayScrimColor,
        dangerContainer = dangerContainerColor,
        emergencyCall = emergencyCallColor,
        emergencyCallContainer = emergencyCallContainerColor,
        emergencyCalling = emergencyCallingColor,
        emergencyCallingContainer = emergencyCallingContainerColor,
        emergencyContactPhone = emergencyContactPhoneColor,
        inputFieldBackground = inputFieldBackgroundColor,
        notificationBorder = notificationBorderColor,
        notificationUnreadSurface = notificationUnreadSurfaceColor,
        notificationIconSurface = notificationIconSurfaceColor,
        notificationAlertSurface = notificationAlertSurfaceColor,
        notificationNeutralSurface = notificationNeutralSurfaceColor,
        notificationBody = notificationBodyColor,
        notificationMeta = notificationMetaColor,
        notificationRecordIcon = notificationRecordIconColor,
        notificationNeutralIcon = notificationNeutralIconColor,
        bottomSheetSurface = bottomSheetSurfaceColor,
        bottomSheetGrabHandle = bottomSheetGrabHandleColor,
        calendarWeekdayText = calendarWeekdayTextColor,
        calendarSundayText = calendarSundayTextColor,
        calendarDisabledText = calendarDisabledTextColor,
        captionText = captionTextColor,
        sheetOptionDivider = sheetOptionDividerColor,
        sheetCancelContainer = sheetCancelContainerColor,
        sheetDestructiveText = sheetDestructiveTextColor,
        cardShadowAmbient = cardShadowAmbientColor,
        cardShadowSpot = cardShadowSpotColor,
        selectedChipContainer = selectedChipContainerColor,
        currentPeriodChipContainer = currentPeriodChipContainerColor,
    )

/**
 * Figma 현장앱 Light 화면을 기반으로 정리한 semantic color와 Pretendard typography를 앱 전체에 제공합니다.
 * 이번 디자인 베이스 단계에서는 Android Dynamic Color와 Dark UI를 사용하지 않습니다.
 */
@Composable
fun HeartGuardTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalHeartGuardExtraColors provides heartGuardExtraColors,
    ) {
        MaterialTheme(
            colorScheme = HeartGuardColorScheme,
            typography = HeartGuardTypography,
            shapes = HeartGuardShapes,
            content = content,
        )
    }
}
