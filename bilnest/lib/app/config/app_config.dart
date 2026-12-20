enum AppEnvironment { development, staging, production }

class AppConfig {
  static const _environment = String.fromEnvironment(
    'APP_ENV',
    defaultValue: 'development',
  );

  static AppEnvironment get environment => switch (_environment) {
        'staging' => AppEnvironment.staging,
        'production' => AppEnvironment.production,
        _ => AppEnvironment.development,
      };

  static String get apiBaseUrl => switch (environment) {
        AppEnvironment.development => 'http://localhost:8080',
        AppEnvironment.staging => 'https://staging-api.example.com',
        AppEnvironment.production => 'https://api.example.com',
      };
}
