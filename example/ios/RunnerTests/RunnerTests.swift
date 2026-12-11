import Flutter
import UIKit
import XCTest


@testable import shopify_sheet

// This demonstrates a simple unit test of the Swift portion of this plugin's implementation.
//
// See https://developer.apple.com/documentation/xctest for more information about using XCTest.

class RunnerTests: XCTestCase {

  func testLaunchCheckoutWithoutUrlFails() {
    let plugin = ShopifySheetPlugin()

    let call = FlutterMethodCall(methodName: "launchCheckout", arguments: [String: Any]())

    let resultExpectation = expectation(description: "result block must be called.")
    plugin.handle(call) { result in
      XCTAssertEqual((result as? FlutterError)?.code, "INVALID_ARGUMENTS")
      resultExpectation.fulfill()
    }
    waitForExpectations(timeout: 1)
  }

}
