import 'package:flutter/material.dart';


import 'app_colors.dart';
import 'app_typography.dart';

abstract final class AppTheme {
  static ThemeData get light {
    return ThemeData(
      useMaterial3: true,

      colorScheme: AppColorSchemes.light,
      fontFamily: AppTypography.fontFamily,
      textTheme: AppTypography.textTheme,
      extensions: const [
        AppColorSchemes.lightCustom,
      ],
    );
  }

  static ThemeData get dark => ThemeData(
    useMaterial3: true,
    colorScheme: AppColorSchemes.dark,
    fontFamily: AppTypography.fontFamily,
    textTheme: AppTypography.textTheme,
    extensions: const [
      AppColorSchemes.darkCustom,
    ],
  );

}