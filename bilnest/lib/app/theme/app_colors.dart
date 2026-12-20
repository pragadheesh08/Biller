import 'package:bilnest/app/theme/app_custom_colors.dart';
import 'package:flutter/material.dart';


abstract final class AppColors {
  // ============================================================
  // BRAND
  // ============================================================

  static const Color primary = Color(0xFF2563EB);
  static const Color secondary = Color(0xFF64748B);
  static const Color tertiary = Color(0xFF7C3AED);

  // ============================================================
  // NEUTRAL
  // ============================================================

  static const Color white = Color(0xFFFFFFFF);
  static const Color black = Color(0xFF000000);

  static const Color gray50 = Color(0xFFF8FAFC);
  static const Color gray100 = Color(0xFFF1F5F9);
  static const Color gray200 = Color(0xFFE2E8F0);
  static const Color gray300 = Color(0xFFCBD5E1);
  static const Color gray400 = Color(0xFF94A3B8);
  static const Color gray500 = Color(0xFF64748B);
  static const Color gray600 = Color(0xFF475569);
  static const Color gray700 = Color(0xFF334155);
  static const Color gray800 = Color(0xFF1E293B);
  static const Color gray900 = Color(0xFF0F172A);

  // ============================================================
  // SUCCESS
  // ============================================================

  static const Color success = Color(0xFF16A34A);
  static const Color successLight = Color(0xFFDCFCE7);
  static const Color successDark = Color(0xFF166534);

  // ============================================================
  // WARNING
  // ============================================================

  static const Color warning = Color(0xFFF59E0B);
  static const Color warningLight = Color(0xFFFEF3C7);
  static const Color warningDark = Color(0xFF92400E);

  // ============================================================
  // ERROR
  // ============================================================

  static const Color error = Color(0xFFDC2626);
  static const Color errorLight = Color(0xFFFEE2E2);
  static const Color errorDark = Color(0xFF991B1B);

  // ============================================================
  // INFORMATION
  // ============================================================

  static const Color info = Color(0xFF0284C7);
  static const Color infoLight = Color(0xFFE0F2FE);
  static const Color infoDark = Color(0xFF075985);

  // ============================================================
  // OVERLAYS
  // ============================================================

  static const Color overlayLight = Color(0x1F000000);
  static const Color overlayDark = Color(0x1FFFFFFF);

  static const Color scrimLight = Color(0x66000000);
  static const Color scrimDark = Color(0x99000000);
}


abstract final class AppColorSchemes {
  // ============================================================
  // BUILT-IN COLOR SCHEME
  // ============================================================

  static ColorScheme light = ColorScheme.fromSeed(
    seedColor: AppColors.primary,
    brightness: Brightness.light,
  ).copyWith(
    primary: AppColors.primary,
    onPrimary: AppColors.white,
    secondary: AppColors.secondary,
    onSecondary: AppColors.white,
    tertiary: AppColors.tertiary,
    onTertiary: AppColors.white,
    error: AppColors.error,
    onError: AppColors.white,
    surface: AppColors.white,
    onSurface: AppColors.gray900,
    outline: AppColors.gray300,
    shadow: AppColors.black,
    scrim: AppColors.scrimLight,
  );

  static const AppCustomColors lightCustom = AppCustomColors(
    success: AppColors.success,
    onSuccess: AppColors.white,
    successContainer: AppColors.successLight,
    onSuccessContainer: AppColors.successDark,

    warning: AppColors.warning,
    onWarning: AppColors.gray900,
    warningContainer: AppColors.warningLight,
    onWarningContainer: AppColors.warningDark,

    info: AppColors.info,
    onInfo: AppColors.white,
    infoContainer: AppColors.infoLight,
    onInfoContainer: AppColors.infoDark,

    background: AppColors.gray50,
    surfaceVariant: AppColors.gray100,
    inverseSurface: AppColors.gray900,

    textPrimary: AppColors.gray900,
    textSecondary: AppColors.gray600,
    textDisabled: AppColors.gray400,
    textHint: AppColors.gray500,

    border: AppColors.gray200,
    borderFocused: AppColors.primary,
    divider: AppColors.gray200,

    disabled: AppColors.gray200,
    overlay: AppColors.overlayLight,
    scrim: AppColors.scrimLight,
  );

  static ColorScheme dark = ColorScheme.fromSeed(
    seedColor: AppColors.primary,
    brightness: Brightness.dark,
  ).copyWith(
    primary: const Color(0xFF60A5FA),
    onPrimary: AppColors.gray900,
    secondary: const Color(0xFF94A3B8),
    onSecondary: AppColors.gray900,
    tertiary: const Color(0xFFA78BFA),
    onTertiary: AppColors.gray900,
    error: const Color(0xFFF87171),
    onError: AppColors.gray900,
    surface: AppColors.gray900,
    onSurface: AppColors.gray50,
    outline: AppColors.gray600,
    shadow: AppColors.black,
    scrim: AppColors.scrimDark,
  );

  static const AppCustomColors darkCustom = AppCustomColors(
    success: Color(0xFF4ADE80),
    onSuccess: AppColors.gray900,
    successContainer: Color(0xFF14532D),
    onSuccessContainer: AppColors.successLight,

    warning: Color(0xFFFBBF24),
    onWarning: AppColors.gray900,
    warningContainer: Color(0xFF78350F),
    onWarningContainer: AppColors.warningLight,

    info: Color(0xFF38BDF8),
    onInfo: AppColors.gray900,
    infoContainer: Color(0xFF0C4A6E),
    onInfoContainer: AppColors.infoLight,

    background: AppColors.gray900,
    surfaceVariant: AppColors.gray800,
    inverseSurface: AppColors.gray100,

    textPrimary: AppColors.gray50,
    textSecondary: AppColors.gray400,
    textDisabled: AppColors.gray600,
    textHint: AppColors.gray500,

    border: AppColors.gray700,
    borderFocused: Color(0xFF60A5FA),
    divider: AppColors.gray700,

    disabled: AppColors.gray800,
    overlay: AppColors.overlayDark,
    scrim: AppColors.scrimDark,
  );
}