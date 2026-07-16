import Foundation
import XCTest

enum Waits {

    /// Default timeout for UI waits.
    static let defaultTimeout: TimeInterval = 10

    @discardableResult
    static func waitForExistence(_ element: XCUIElement,
                                timeout: TimeInterval = defaultTimeout,
                                file: StaticString = #file,
                                line: UInt = #line) -> Bool {
        let exists = element.waitForExistence(timeout: timeout)
        XCTAssertTrue(exists, "Expected element to exist: \(element)", file: file, line: line)
        return exists
    }

    static func waitForHittable(_ element: XCUIElement,
                               timeout: TimeInterval = defaultTimeout,
                               file: StaticString = #file,
                               line: UInt = #line) {
        let predicate = NSPredicate(format: "exists == true && hittable == true")
        let exp = XCTNSPredicateExpectation(predicate: predicate, object: element)
        let result = XCTWaiter().wait(for: [exp], timeout: timeout)
        XCTAssertEqual(result, .completed, "Expected element to become hittable: \(element)", file: file, line: line)
    }
}
