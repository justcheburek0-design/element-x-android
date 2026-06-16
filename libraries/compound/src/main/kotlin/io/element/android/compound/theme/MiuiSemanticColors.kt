/*
 * Copyright (c) 2025 Element Creations Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 *
 * MiUI X inspired semantic colors for Element X Android.
 * Light and dark palettes based on MiUI 14 / HyperOS design language.
 */

package io.element.android.compound.theme

import androidx.compose.ui.graphics.Color
import io.element.android.compound.tokens.generated.SemanticColors

// MiUI X Light Palette
private val MiuiLight = object {
    // Brand / Accent
    val accentRest = Color(0xFF007FFF)        // MiUI Blue
    val accentHovered = Color(0xFF1A8CFF)
    val accentPressed = Color(0xFF0066CC)
    val accentSelected = Color(0xFF0052A3)

    // Primary actions
    val primaryRest = Color(0xFF1A1A1A)       // Near-black for primary buttons
    val primaryHovered = Color(0xFF333333)
    val primaryPressed = Color(0xFF000000)
    val primaryDisabled = Color(0xFFBDBDBD)

    // Backgrounds
    val bgCanvas = Color(0xFFF5F5F5)          // MiUI light grey background
    val bgCanvasLevel1 = Color(0xFFFFFFFF)    // Card surface
    val bgCanvasDisabled = Color(0xFFEEEEEE)
    val bgSubtlePrimary = Color(0xFFE8E8E8)
    val bgSubtleSecondary = Color(0xFFF0F0F0)
    val bgSubtleSecondaryLevel0 = Color(0xFFFAFAFA)

    // Text
    val textPrimary = Color(0xFF1A1A1A)
    val textSecondary = Color(0xFF666666)
    val textDisabled = Color(0xFFBDBDBD)
    val textOnSolid = Color(0xFFFFFFFF)
    val textLink = Color(0xFF007FFF)
    val textCritical = Color(0xFFE53935)
    val textSuccess = Color(0xFF43A047)
    val textInfo = Color(0xFF1E88E5)

    // Borders
    val borderPrimary = Color(0xFFE0E0E0)
    val borderSecondary = Color(0xFFEEEEEE)
    val borderFocused = Color(0xFF007FFF)
    val borderDisabled = Color(0xFFE0E0E0)
    val borderCritical = Color(0xFFE53935)

    // Icons
    val iconPrimary = Color(0xFF1A1A1A)
    val iconSecondary = Color(0xFF666666)
    val iconTertiary = Color(0xFF9E9E9E)
    val iconQuaternary = Color(0xFFBDBDBD)
    val iconDisabled = Color(0xFFBDBDBD)
    val iconOnSolid = Color(0xFFFFFFFF)
    val iconAccent = Color(0xFF007FFF)
    val iconCritical = Color(0xFFE53935)
    val iconSuccess = Color(0xFF43A047)
    val iconInfo = Color(0xFF1E88E5)

    // Separators
    val separatorPrimary = Color(0xFFE0E0E0)
    val separatorSecondary = Color(0xFFEEEEEE)

    // Decorative
    val decorative1 = Color(0xFF8BC34A)  // Lime
    val decorative2 = Color(0xFF00BCD4)  // Cyan
    val decorative3 = Color(0xFFE040FB)  // Fuchsia
    val decorative4 = Color(0xFF9C27B0)  // Purple
    val decorative5 = Color(0xFFE91E63)  // Pink
    val decorative6 = Color(0xFFFF9800)  // Orange

    // Critical
    val criticalPrimary = Color(0xFFE53935)
    val criticalHovered = Color(0xFFC62828)
    val criticalSubtle = Color(0xFFFFEBEE)
    val criticalSubtleHovered = Color(0xFFFFCDD2)

    // Success
    val successSubtle = Color(0xFFE8F5E9)
    val successBorder = Color(0xFF43A047)

    // Info
    val infoSubtle = Color(0xFFE3F2FD)
    val infoBorder = Color(0xFF1E88E5)

    // Badges
    val badgeAccent = Color(0xFF007FFF)
    val badgeCritical = Color(0xFFE53935)
    val badgeInfo = Color(0xFF1E88E5)
    val badgeDefault = Color(0xFFF5F5F5)
    val badgePrimary = Color(0xFF1A1A1A)
    val badgeSecondary = Color(0xFF666666)

    // Gradients
    val gradientAction1 = Color(0xFF007FFF)
    val gradientAction2 = Color(0xFF00A8E8)
    val gradientAction3 = Color(0xFF00C8F0)
    val gradientAction4 = Color(0xFF00E0F0)

    val gradientCritical1 = Color(0xFFE53935)
    val gradientCritical2 = Color(0xFFFF5252)
    val gradientCritical3 = Color(0xFFFF8A80)
    val gradientCritical4 = Color(0xFFFFAB91)

    val gradientSubtle1 = Color(0xFFF5F5F5)
    val gradientSubtle2 = Color(0xFFEEEEEE)
    val gradientSubtle3 = Color(0xFFE0E0E0)
    val gradientSubtle4 = Color(0xFFBDBDBD)
    val gradientSubtle5 = Color(0xFF9E9E9E)
    val gradientSubtle6 = Color(0xFF757575)

    // Alpha variants
    val iconPrimaryAlpha = Color(0x801A1A1A)
    val iconSecondaryAlpha = Color(0x80666666)
    val iconTertiaryAlpha = Color(0x809E9E9E)
    val iconQuaternaryAlpha = Color(0x80BDBDBD)
}

// MiUI X Dark Palette
private val MiuiDark = object {
    val accentRest = Color(0xFF3399FF)
    val accentHovered = Color(0xFF4DA6FF)
    val accentPressed = Color(0xFF1A8CFF)
    val accentSelected = Color(0xFF007FFF)

    val primaryRest = Color(0xFFE0E0E0)
    val primaryHovered = Color(0xFFF5F5F5)
    val primaryPressed = Color(0xFFFFFFFF)
    val primaryDisabled = Color(0xFF424242)

    val bgCanvas = Color(0xFF121212)
    val bgCanvasLevel1 = Color(0xFF1E1E1E)
    val bgCanvasDisabled = Color(0xFF1A1A1A)
    val bgSubtlePrimary = Color(0xFF2A2A2A)
    val bgSubtleSecondary = Color(0xFF252525)
    val bgSubtleSecondaryLevel0 = Color(0xFF181818)

    val textPrimary = Color(0xFFE0E0E0)
    val textSecondary = Color(0xFF9E9E9E)
    val textDisabled = Color(0xFF424242)
    val textOnSolid = Color(0xFF000000)
    val textLink = Color(0xFF3399FF)
    val textCritical = Color(0xFFEF5350)
    val textSuccess = Color(0xFF66BB6A)
    val textInfo = Color(0xFF42A5F5)

    val borderPrimary = Color(0xFF2A2A2A)
    val borderSecondary = Color(0xFF1E1E1E)
    val borderFocused = Color(0xFF3399FF)
    val borderDisabled = Color(0xFF2A2A2A)
    val borderCritical = Color(0xFFEF5350)

    val iconPrimary = Color(0xFFE0E0E0)
    val iconSecondary = Color(0xFF9E9E9E)
    val iconTertiary = Color(0xFF757575)
    val iconQuaternary = Color(0xFF424242)
    val iconDisabled = Color(0xFF424242)
    val iconOnSolid = Color(0xFF000000)
    val iconAccent = Color(0xFF3399FF)
    val iconCritical = Color(0xFFEF5350)
    val iconSuccess = Color(0xFF66BB6A)
    val iconInfo = Color(0xFF42A5F5)

    val separatorPrimary = Color(0xFF2A2A2A)
    val separatorSecondary = Color(0xFF1E1E1E)

    val decorative1 = Color(0xFF8BC34A)
    val decorative2 = Color(0xFF00BCD4)
    val decorative3 = Color(0xFFE040FB)
    val decorative4 = Color(0xFF9C27B0)
    val decorative5 = Color(0xFFE91E63)
    val decorative6 = Color(0xFFFF9800)

    val criticalPrimary = Color(0xFFEF5350)
    val criticalHovered = Color(0xFFE53935)
    val criticalSubtle = Color(0xFF2A1A1A)
    val criticalSubtleHovered = Color(0xFF3A1A1A)

    val successSubtle = Color(0xFF1A2A1A)
    val successBorder = Color(0xFF66BB6A)

    val infoSubtle = Color(0xFF1A2A3A)
    val infoBorder = Color(0xFF42A5F5)

    val badgeAccent = Color(0xFF3399FF)
    val badgeCritical = Color(0xFFEF5350)
    val badgeInfo = Color(0xFF42A5F5)
    val badgeDefault = Color(0xFF1E1E1E)
    val badgePrimary = Color(0xFFE0E0E0)
    val badgeSecondary = Color(0xFF9E9E9E)

    val gradientAction1 = Color(0xFF3399FF)
    val gradientAction2 = Color(0xFF00A8E8)
    val gradientAction3 = Color(0xFF00C8F0)
    val gradientAction4 = Color(0xFF00E0F0)

    val gradientCritical1 = Color(0xFFEF5350)
    val gradientCritical2 = Color(0xFFFF5252)
    val gradientCritical3 = Color(0xFFFF8A80)
    val gradientCritical4 = Color(0xFFFFAB91)

    val gradientSubtle1 = Color(0xFF1E1E1E)
    val gradientSubtle2 = Color(0xFF252525)
    val gradientSubtle3 = Color(0xFF2A2A2A)
    val gradientSubtle4 = Color(0xFF424242)
    val gradientSubtle5 = Color(0xFF757575)
    val gradientSubtle6 = Color(0xFF9E9E9E)

    val iconPrimaryAlpha = Color(0x80E0E0E0)
    val iconSecondaryAlpha = Color(0x809E9E9E)
    val iconTertiaryAlpha = Color(0x80757575)
    val iconQuaternaryAlpha = Color(0x80424242)
}

val miuiColorsLight = SemanticColors(
    bgAccentHovered = MiuiLight.accentHovered,
    bgAccentPressed = MiuiLight.accentPressed,
    bgAccentRest = MiuiLight.accentRest,
    bgAccentSelected = MiuiLight.accentSelected,
    bgActionPrimaryDisabled = MiuiLight.primaryDisabled,
    bgActionPrimaryHovered = MiuiLight.primaryHovered,
    bgActionPrimaryPressed = MiuiLight.primaryPressed,
    bgActionPrimaryRest = MiuiLight.primaryRest,
    bgActionSecondaryHovered = MiuiLight.bgSubtlePrimary,
    bgActionSecondaryPressed = MiuiLight.bgSubtleSecondary,
    bgActionSecondaryRest = MiuiLight.bgCanvas,
    bgActionTertiaryHovered = MiuiLight.bgSubtlePrimary,
    bgActionTertiaryRest = MiuiLight.bgCanvas,
    bgActionTertiarySelected = MiuiLight.bgSubtlePrimary,
    bgBadgeAccent = MiuiLight.badgeAccent,
    bgBadgeCritical = MiuiLight.badgeCritical,
    bgBadgeDefault = MiuiLight.badgeDefault,
    bgBadgeInfo = MiuiLight.badgeInfo,
    bgBadgePrimary = MiuiLight.badgePrimary,
    bgBadgeSecondary = MiuiLight.badgeSecondary,
    bgCanvasDefault = MiuiLight.bgCanvas,
    bgCanvasDefaultLevel1 = MiuiLight.bgCanvasLevel1,
    bgCanvasDisabled = MiuiLight.bgCanvasDisabled,
    bgCriticalHovered = MiuiLight.criticalHovered,
    bgCriticalPrimary = MiuiLight.criticalPrimary,
    bgCriticalSubtle = MiuiLight.criticalSubtle,
    bgCriticalSubtleHovered = MiuiLight.criticalSubtleHovered,
    bgDecorative1 = MiuiLight.decorative1,
    bgDecorative2 = MiuiLight.decorative2,
    bgDecorative3 = MiuiLight.decorative3,
    bgDecorative4 = MiuiLight.decorative4,
    bgDecorative5 = MiuiLight.decorative5,
    bgDecorative6 = MiuiLight.decorative6,
    bgInfoSubtle = MiuiLight.infoSubtle,
    bgSubtlePrimary = MiuiLight.bgSubtlePrimary,
    bgSubtleSecondary = MiuiLight.bgSubtleSecondary,
    bgSubtleSecondaryLevel0 = MiuiLight.bgSubtleSecondaryLevel0,
    bgSuccessSubtle = MiuiLight.successSubtle,
    borderAccentPrimary = MiuiLight.accentRest,
    borderAccentSubtle = MiuiLight.accentSelected,
    borderCriticalHovered = MiuiLight.criticalHovered,
    borderCriticalPrimary = MiuiLight.criticalPrimary,
    borderCriticalSubtle = MiuiLight.criticalPrimary,
    borderDisabled = MiuiLight.borderDisabled,
    borderFocused = MiuiLight.borderFocused,
    borderInfoSubtle = MiuiLight.infoBorder,
    borderInteractiveHovered = MiuiLight.borderPrimary,
    borderInteractivePrimary = MiuiLight.borderPrimary,
    borderInteractiveSecondary = MiuiLight.borderSecondary,
    borderSuccessSubtle = MiuiLight.successBorder,
    gradientActionStop1 = MiuiLight.gradientAction1,
    gradientActionStop2 = MiuiLight.gradientAction2,
    gradientActionStop3 = MiuiLight.gradientAction3,
    gradientActionStop4 = MiuiLight.gradientAction4,
    gradientCriticalStop1 = MiuiLight.gradientCritical1,
    gradientCriticalStop2 = MiuiLight.gradientCritical2,
    gradientCriticalStop3 = MiuiLight.gradientCritical3,
    gradientCriticalStop4 = MiuiLight.gradientCritical4,
    gradientSubtleStop1 = MiuiLight.gradientSubtle1,
    gradientSubtleStop2 = MiuiLight.gradientSubtle2,
    gradientSubtleStop3 = MiuiLight.gradientSubtle3,
    gradientSubtleStop4 = MiuiLight.gradientSubtle4,
    gradientSubtleStop5 = MiuiLight.gradientSubtle5,
    gradientSubtleStop6 = MiuiLight.gradientSubtle6,
    iconAccentPrimary = MiuiLight.iconAccent,
    iconAccentTertiary = MiuiLight.iconAccent,
    iconCriticalPrimary = MiuiLight.iconCritical,
    iconDisabled = MiuiLight.iconDisabled,
    iconInfoPrimary = MiuiLight.iconInfo,
    iconOnSolidPrimary = MiuiLight.iconOnSolid,
    iconPrimary = MiuiLight.iconPrimary,
    iconPrimaryAlpha = MiuiLight.iconPrimaryAlpha,
    iconQuaternary = MiuiLight.iconQuaternary,
    iconQuaternaryAlpha = MiuiLight.iconQuaternaryAlpha,
    iconSecondary = MiuiLight.iconSecondary,
    iconSecondaryAlpha = MiuiLight.iconSecondaryAlpha,
    iconSuccessPrimary = MiuiLight.iconSuccess,
    iconTertiary = MiuiLight.iconTertiary,
    iconTertiaryAlpha = MiuiLight.iconTertiaryAlpha,
    separatorPrimary = MiuiLight.separatorPrimary,
    separatorSecondary = MiuiLight.separatorSecondary,
    textActionAccent = MiuiLight.accentRest,
    textActionPrimary = MiuiLight.primaryRest,
    textBadgeAccent = MiuiLight.accentRest,
    textBadgeInfo = MiuiLight.textInfo,
    textCriticalPrimary = MiuiLight.textCritical,
    textDecorative1 = MiuiLight.decorative1,
    textDecorative2 = MiuiLight.decorative2,
    textDecorative3 = MiuiLight.decorative3,
    textDecorative4 = MiuiLight.decorative4,
    textDecorative5 = MiuiLight.decorative5,
    textDecorative6 = MiuiLight.decorative6,
    textDisabled = MiuiLight.textDisabled,
    textInfoPrimary = MiuiLight.textInfo,
    textLinkExternal = MiuiLight.textLink,
    textOnSolidPrimary = MiuiLight.textOnSolid,
    textPrimary = MiuiLight.textPrimary,
    textSecondary = MiuiLight.textSecondary,
    textSuccessPrimary = MiuiLight.textSuccess,
    isLight = true,
)

val miuiColorsDark = SemanticColors(
    bgAccentHovered = MiuiDark.accentHovered,
    bgAccentPressed = MiuiDark.accentPressed,
    bgAccentRest = MiuiDark.accentRest,
    bgAccentSelected = MiuiDark.accentSelected,
    bgActionPrimaryDisabled = MiuiDark.primaryDisabled,
    bgActionPrimaryHovered = MiuiDark.primaryHovered,
    bgActionPrimaryPressed = MiuiDark.primaryPressed,
    bgActionPrimaryRest = MiuiDark.primaryRest,
    bgActionSecondaryHovered = MiuiDark.bgSubtlePrimary,
    bgActionSecondaryPressed = MiuiDark.bgSubtleSecondary,
    bgActionSecondaryRest = MiuiDark.bgCanvas,
    bgActionTertiaryHovered = MiuiDark.bgSubtlePrimary,
    bgActionTertiaryRest = MiuiDark.bgCanvas,
    bgActionTertiarySelected = MiuiDark.bgSubtlePrimary,
    bgBadgeAccent = MiuiDark.badgeAccent,
    bgBadgeCritical = MiuiDark.badgeCritical,
    bgBadgeDefault = MiuiDark.badgeDefault,
    bgBadgeInfo = MiuiDark.badgeInfo,
    bgBadgePrimary = MiuiDark.badgePrimary,
    bgBadgeSecondary = MiuiDark.badgeSecondary,
    bgCanvasDefault = MiuiDark.bgCanvas,
    bgCanvasDefaultLevel1 = MiuiDark.bgCanvasLevel1,
    bgCanvasDisabled = MiuiDark.bgCanvasDisabled,
    bgCriticalHovered = MiuiDark.criticalHovered,
    bgCriticalPrimary = MiuiDark.criticalPrimary,
    bgCriticalSubtle = MiuiDark.criticalSubtle,
    bgCriticalSubtleHovered = MiuiDark.criticalSubtleHovered,
    bgDecorative1 = MiuiDark.decorative1,
    bgDecorative2 = MiuiDark.decorative2,
    bgDecorative3 = MiuiDark.decorative3,
    bgDecorative4 = MiuiDark.decorative4,
    bgDecorative5 = MiuiDark.decorative5,
    bgDecorative6 = MiuiDark.decorative6,
    bgInfoSubtle = MiuiDark.infoSubtle,
    bgSubtlePrimary = MiuiDark.bgSubtlePrimary,
    bgSubtleSecondary = MiuiDark.bgSubtleSecondary,
    bgSubtleSecondaryLevel0 = MiuiDark.bgSubtleSecondaryLevel0,
    bgSuccessSubtle = MiuiDark.successSubtle,
    borderAccentPrimary = MiuiDark.accentRest,
    borderAccentSubtle = MiuiDark.accentSelected,
    borderCriticalHovered = MiuiDark.criticalHovered,
    borderCriticalPrimary = MiuiDark.criticalPrimary,
    borderCriticalSubtle = MiuiDark.criticalPrimary,
    borderDisabled = MiuiDark.borderDisabled,
    borderFocused = MiuiDark.borderFocused,
    borderInfoSubtle = MiuiDark.infoBorder,
    borderInteractiveHovered = MiuiDark.borderPrimary,
    borderInteractivePrimary = MiuiDark.borderPrimary,
    borderInteractiveSecondary = MiuiDark.borderSecondary,
    borderSuccessSubtle = MiuiDark.successBorder,
    gradientActionStop1 = MiuiDark.gradientAction1,
    gradientActionStop2 = MiuiDark.gradientAction2,
    gradientActionStop3 = MiuiDark.gradientAction3,
    gradientActionStop4 = MiuiDark.gradientAction4,
    gradientCriticalStop1 = MiuiDark.gradientCritical1,
    gradientCriticalStop2 = MiuiDark.gradientCritical2,
    gradientCriticalStop3 = MiuiDark.gradientCritical3,
    gradientCriticalStop4 = MiuiDark.gradientCritical4,
    gradientSubtleStop1 = MiuiDark.gradientSubtle1,
    gradientSubtleStop2 = MiuiDark.gradientSubtle2,
    gradientSubtleStop3 = MiuiDark.gradientSubtle3,
    gradientSubtleStop4 = MiuiDark.gradientSubtle4,
    gradientSubtleStop5 = MiuiDark.gradientSubtle5,
    gradientSubtleStop6 = MiuiDark.gradientSubtle6,
    iconAccentPrimary = MiuiDark.iconAccent,
    iconAccentTertiary = MiuiDark.iconAccent,
    iconCriticalPrimary = MiuiDark.iconCritical,
    iconDisabled = MiuiDark.iconDisabled,
    iconInfoPrimary = MiuiDark.iconInfo,
    iconOnSolidPrimary = MiuiDark.iconOnSolid,
    iconPrimary = MiuiDark.iconPrimary,
    iconPrimaryAlpha = MiuiDark.iconPrimaryAlpha,
    iconQuaternary = MiuiDark.iconQuaternary,
    iconQuaternaryAlpha = MiuiDark.iconQuaternaryAlpha,
    iconSecondary = MiuiDark.iconSecondary,
    iconSecondaryAlpha = MiuiDark.iconSecondaryAlpha,
    iconSuccessPrimary = MiuiDark.iconSuccess,
    iconTertiary = MiuiDark.iconTertiary,
    iconTertiaryAlpha = MiuiDark.iconTertiaryAlpha,
    separatorPrimary = MiuiDark.separatorPrimary,
    separatorSecondary = MiuiDark.separatorSecondary,
    textActionAccent = MiuiDark.accentRest,
    textActionPrimary = MiuiDark.primaryRest,
    textBadgeAccent = MiuiDark.accentRest,
    textBadgeInfo = MiuiDark.textInfo,
    textCriticalPrimary = MiuiDark.textCritical,
    textDecorative1 = MiuiDark.decorative1,
    textDecorative2 = MiuiDark.decorative2,
    textDecorative3 = MiuiDark.decorative3,
    textDecorative4 = MiuiDark.decorative4,
    textDecorative5 = MiuiDark.decorative5,
    textDecorative6 = MiuiDark.decorative6,
    textDisabled = MiuiDark.textDisabled,
    textInfoPrimary = MiuiDark.textInfo,
    textLinkExternal = MiuiDark.textLink,
    textOnSolidPrimary = MiuiDark.textOnSolid,
    textPrimary = MiuiDark.textPrimary,
    textSecondary = MiuiDark.textSecondary,
    textSuccessPrimary = MiuiDark.textSuccess,
    isLight = false,
)
