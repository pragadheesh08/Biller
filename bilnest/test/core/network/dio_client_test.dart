
import 'package:bilnest/core/network/dio_provider.dart';
import 'package:dio/dio.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:flutter_test/flutter_test.dart';

void main() async {
  group('Dio Client Tests', () {
    late ProviderContainer container;

    setUp(() {
      container = ProviderContainer();
    });

    tearDown(() {
      container.dispose();
    });

    test('should provide a Dio instance', () {
      final dio = container.read(dioProvider);

      expect(dio, isA<Dio>());
    });


    test('GET request should reach the server', () async {
      final dio = container.read(dioProvider);
      final response = await dio.get('/api/test');

      expect(response.statusCode, 200);
      expect(response.data['status'], "success");
    });
  });
}
