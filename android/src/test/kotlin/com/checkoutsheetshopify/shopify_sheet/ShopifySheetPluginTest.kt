package com.checkoutsheetshopify.shopify_sheet

import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import org.mockito.Mockito
import kotlin.test.Test

/*
 * Run with `./gradlew :shopify_sheet:testDebugUnitTest` in `example/android/`, after building the example app once.
 */
internal class ShopifySheetPluginTest {
    private val result: MethodChannel.Result = Mockito.mock(MethodChannel.Result::class.java)

    @Test
    fun launchCheckout_withoutUrl_fails() {
        ShopifySheetPlugin().onMethodCall(MethodCall("launchCheckout", emptyMap<String, Any>()), result)

        Mockito.verify(result).error("INVALID_ARGUMENTS", "Checkout URL is null", null)
    }

    @Test
    fun closeCheckout_withoutOpenCheckout_succeeds() {
        ShopifySheetPlugin().onMethodCall(MethodCall("closeCheckout", null), result)

        Mockito.verify(result).success("Checkout Closed")
    }
}
