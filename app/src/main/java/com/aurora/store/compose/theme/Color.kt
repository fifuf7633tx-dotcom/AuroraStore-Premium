/*
 * SPDX-FileCopyrightText: 2025 The Calyx Institute
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package com.aurora.store.compose.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/**
 * Whether the active [MaterialTheme] is dark.
 *
 * Derived from the resolved color scheme rather than [androidx.compose.foundation.isSystemInDarkTheme]
 * so it stays correct when the user forces a light/dark theme that differs from the system setting.
 */
@Composable
@ReadOnlyComposable
private fun isAppInDarkTheme(): Boolean = MaterialTheme.colorScheme.surface.luminance() < 0.5f

/**
 * Amber used to flag warnings/caveats. Lightened in dark theme for adequate contrast.
 */
val warningColor: Color
    @Composable @ReadOnlyComposable
    get() = if (isAppInDarkTheme()) Color(0xFFFFB74D) else Color(0xFFFF7600)

/**
 * Green used to flag positive/success states. Lightened in dark theme for adequate contrast.
 */
val successColor: Color
    @Composable @ReadOnlyComposable
    get() = if (isAppInDarkTheme()) Color(0xFF5BD27A) else Color(0xFF1B8738)

val colorGreen: Color
    @Composable @ReadOnlyComposable
    get() = if (isAppInDarkTheme()) Color(0xFF81C784) else Color(0xFF388E3C)

val colorRed: Color
    @Composable @ReadOnlyComposable
    get() = if (isAppInDarkTheme()) Color(0xFFE57373) else Color(0xFFD32F2F)

/**
 * Premium brand palette: deep indigo-violet primary with a champagne-gold accent, layered
 * surface containers for depth and a near-black midnight dark theme. Used when dynamic color
 * is off or unsupported.
 */
val BrandLightColorScheme = lightColorScheme(
    primary = Color(0xFF5B3FE0),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE6DFFF),
    onPrimaryContainer = Color(0xFF1C0A6B),
    inversePrimary = Color(0xFFC9BEFF),
    secondary = Color(0xFF5E5A78),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE4DFFA),
    onSecondaryContainer = Color(0xFF1A1730),
    tertiary = Color(0xFF8A6A1F),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFE9B3),
    onTertiaryContainer = Color(0xFF2B1F00),
    background = Color(0xFFFBF9FF),
    onBackground = Color(0xFF1B1A22),
    surface = Color(0xFFFBF9FF),
    onSurface = Color(0xFF1B1A22),
    surfaceVariant = Color(0xFFE6E2F0),
    onSurfaceVariant = Color(0xFF48454F),
    surfaceTint = Color(0xFF5B3FE0),
    inverseSurface = Color(0xFF302F37),
    inverseOnSurface = Color(0xFFF3EFFA),
    outline = Color(0xFF79757F),
    outlineVariant = Color(0xFFCAC5D2),
    surfaceBright = Color(0xFFFBF9FF),
    surfaceDim = Color(0xFFDCD9E3),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF5F2FC),
    surfaceContainer = Color(0xFFF0EDF7),
    surfaceContainerHigh = Color(0xFFEAE7F1),
    surfaceContainerHighest = Color(0xFFE4E1EB),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

val BrandDarkColorScheme = darkColorScheme(
    primary = Color(0xFFC9BEFF),
    onPrimary = Color(0xFF2B0F9A),
    primaryContainer = Color(0xFF4529C4),
    onPrimaryContainer = Color(0xFFE6DFFF),
    inversePrimary = Color(0xFF5B3FE0),
    secondary = Color(0xFFC8C3E2),
    onSecondary = Color(0xFF302D48),
    secondaryContainer = Color(0xFF47445F),
    onSecondaryContainer = Color(0xFFE4DFFA),
    tertiary = Color(0xFFE9C26B),
    onTertiary = Color(0xFF3F2E00),
    tertiaryContainer = Color(0xFF5C4400),
    onTertiaryContainer = Color(0xFFFFE9B3),
    background = Color(0xFF0D0C13),
    onBackground = Color(0xFFE6E1EC),
    surface = Color(0xFF0D0C13),
    onSurface = Color(0xFFE6E1EC),
    surfaceVariant = Color(0xFF48454F),
    onSurfaceVariant = Color(0xFFCAC5D2),
    surfaceTint = Color(0xFFC9BEFF),
    inverseSurface = Color(0xFFE6E1EC),
    inverseOnSurface = Color(0xFF302F37),
    outline = Color(0xFF938F9B),
    outlineVariant = Color(0xFF48454F),
    surfaceBright = Color(0xFF34323B),
    surfaceDim = Color(0xFF0D0C13),
    surfaceContainerLowest = Color(0xFF08070D),
    surfaceContainerLow = Color(0xFF15131C),
    surfaceContainer = Color(0xFF191720),
    surfaceContainerHigh = Color(0xFF241F2E),
    surfaceContainerHighest = Color(0xFF2E2938),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)
