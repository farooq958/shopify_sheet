import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:shopify_sheet/shopify_sheet.dart';
import 'package:shopify_sheet/shopify_sheet_method_channel.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  final platform = MethodChannelShopifySheet();
  const channel = MethodChannel('shopify_sheet');
  final calls = <MethodCall>[];

  setUp(() {
    calls.clear();
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger.setMockMethodCallHandler(channel, (call) async {
      calls.add(call);
      return null;
    });
  });

  tearDown(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger.setMockMethodCallHandler(channel, null);
  });

  test('launchCheckout sends the url and only the configured options', () async {
    await platform.launchCheckout(
      'https://example.com/cart/c/1',
      configuration: ShopifySheetConfiguration(title: 'Pay', colorScheme: 'dark'),
    );
    expect(calls.single.method, 'launchCheckout');
    expect(calls.single.arguments, {
      'checkoutUrl': 'https://example.com/cart/c/1',
      'config': {'title': 'Pay', 'colorScheme': 'dark'},
    });
  });

  test('closeCheckout calls the platform', () async {
    await platform.closeCheckout();
    expect(calls.single.method, 'closeCheckout');
  });
}
