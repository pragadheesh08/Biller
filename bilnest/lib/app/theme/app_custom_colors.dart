
import 'package:flutter/material.dart';


@immutable
class AppCustomColors extends ThemeExtension<AppCustomColors> {
  // ============================================================
  // SUCCESS
  // ============================================================

  final Color success;
  final Color onSuccess;
  final Color successContainer;
  final Color onSuccessContainer;

  // ============================================================
  // WARNING
  // ============================================================

  final Color warning;
  final Color onWarning;
  final Color warningContainer;
  final Color onWarningContainer;

  // ============================================================
  // INFORMATION
  // ============================================================

  final Color info;
  final Color onInfo;
  final Color infoContainer;
  final Color onInfoContainer;

  // ============================================================
  // ADDITIONAL SURFACES
  // ============================================================

  final Color background;
  final Color surfaceVariant;
  final Color inverseSurface;

  // ============================================================
  // TEXT
  // ============================================================

  final Color textPrimary;
  final Color textSecondary;
  final Color textDisabled;
  final Color textHint;

  // ============================================================
  // BORDERS AND DIVIDERS
  // ============================================================

  final Color border;
  final Color borderFocused;
  final Color divider;

  // ============================================================
  // INTERACTION
  // ============================================================

  final Color disabled;
  final Color overlay;
  final Color scrim;

  const AppCustomColors({
    required this.success,
    required this.onSuccess,
    required this.successContainer,
    required this.onSuccessContainer,

    required this.warning,
    required this.onWarning,
    required this.warningContainer,
    required this.onWarningContainer,

    required this.info,
    required this.onInfo,
    required this.infoContainer,
    required this.onInfoContainer,

    required this.background,
    required this.surfaceVariant,
    required this.inverseSurface,

    required this.textPrimary,
    required this.textSecondary,
    required this.textDisabled,
    required this.textHint,

    required this.border,
    required this.borderFocused,
    required this.divider,

    required this.disabled,
    required this.overlay,
    required this.scrim,
  });

  // ============================================================
  // COPY WITH
  // ============================================================

  @override
  AppCustomColors copyWith({
    Color? success,
    Color? onSuccess,
    Color? successContainer,
    Color? onSuccessContainer,

    Color? warning,
    Color? onWarning,
    Color? warningContainer,
    Color? onWarningContainer,

    Color? info,
    Color? onInfo,
    Color? infoContainer,
    Color? onInfoContainer,

    Color? background,
    Color? surfaceVariant,
    Color? inverseSurface,

    Color? textPrimary,
    Color? textSecondary,
    Color? textDisabled,
    Color? textHint,

    Color? border,
    Color? borderFocused,
    Color? divider,

    Color? disabled,
    Color? overlay,
    Color? scrim,
  }) {
    return AppCustomColors(
      success: success ?? this.success,
      onSuccess: onSuccess ?? this.onSuccess,
      successContainer: successContainer ?? this.successContainer,
      onSuccessContainer:
          onSuccessContainer ?? this.onSuccessContainer,

      warning: warning ?? this.warning,
      onWarning: onWarning ?? this.onWarning,
      warningContainer:
          warningContainer ?? this.warningContainer,
      onWarningContainer:
          onWarningContainer ?? this.onWarningContainer,

      info: info ?? this.info,
      onInfo: onInfo ?? this.onInfo,
      infoContainer: infoContainer ?? this.infoContainer,
      onInfoContainer:
          onInfoContainer ?? this.onInfoContainer,

      background: background ?? this.background,
      surfaceVariant: surfaceVariant ?? this.surfaceVariant,
      inverseSurface: inverseSurface ?? this.inverseSurface,

      textPrimary: textPrimary ?? this.textPrimary,
      textSecondary: textSecondary ?? this.textSecondary,
      textDisabled: textDisabled ?? this.textDisabled,
      textHint: textHint ?? this.textHint,

      border: border ?? this.border,
      borderFocused: borderFocused ?? this.borderFocused,
      divider: divider ?? this.divider,

      disabled: disabled ?? this.disabled,
      overlay: overlay ?? this.overlay,
      scrim: scrim ?? this.scrim,
    );
  }

  // ============================================================
  // LERP
  // ============================================================
  @override
  AppCustomColors lerp(
    covariant ThemeExtension<AppCustomColors>? other,
    double t,
  ) {
    if (other is! AppCustomColors) return this;

    return AppCustomColors(
      success: Color.lerp(success, other.success, t)!,
      onSuccess: Color.lerp(onSuccess, other.onSuccess, t)!,
      successContainer: Color.lerp(successContainer, other.successContainer, t)!,
      onSuccessContainer: Color.lerp(onSuccessContainer, other.onSuccessContainer, t)!,

      warning: Color.lerp(warning, other.warning, t)!,
      onWarning: Color.lerp(onWarning, other.onWarning, t)!,
      warningContainer: Color.lerp(warningContainer, other.warningContainer, t)!,
      onWarningContainer: Color.lerp(onWarningContainer, other.onWarningContainer, t)!,

      info: Color.lerp(info, other.info, t)!,
      onInfo: Color.lerp(onInfo, other.onInfo, t)!,
      infoContainer: Color.lerp(infoContainer, other.infoContainer, t)!,
      onInfoContainer: Color.lerp(onInfoContainer, other.onInfoContainer, t)!,

      background: Color.lerp(background, other.background, t)!,
      surfaceVariant: Color.lerp(surfaceVariant, other.surfaceVariant, t)!,
      inverseSurface: Color.lerp(inverseSurface, other.inverseSurface, t)!,

      textPrimary: Color.lerp(textPrimary, other.textPrimary, t)!,
      textSecondary: Color.lerp(textSecondary, other.textSecondary, t)!,
      textDisabled: Color.lerp(textDisabled, other.textDisabled, t)!,
      textHint: Color.lerp(textHint, other.textHint, t)!,

      border: Color.lerp(border, other.border, t)!,
      borderFocused: Color.lerp(borderFocused, other.borderFocused, t)!,
      divider: Color.lerp(divider, other.divider, t)!,

      disabled: Color.lerp(disabled, other.disabled, t)!,
      overlay: Color.lerp(overlay, other.overlay, t)!,
      scrim: Color.lerp(scrim, other.scrim, t)!,
    );
  }
}
