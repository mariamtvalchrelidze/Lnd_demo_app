import Foundation

/// Centralizes iOS accessibility identifiers used by the UI tests.
///
/// IMPORTANT: These are placeholders because this repo does not contain the iOS app.
/// Update them to match the real iOS app accessibility identifiers.
enum A11yId {

    // MARK: - First screen

    /// TODO: Verify Accessibility Identifier
    static let accountNumberField = "etAccountNumber"

    /// TODO: Verify Accessibility Identifier
    static let getBalancesButton = "btnGetBalances"

    /// TODO: Verify Accessibility Identifier
    static let openSecondScreenButton = "fabAction"

    // MARK: - Second screen

    /// TODO: Verify Accessibility Identifier
    static let secondScreenButton = "button"

    // MARK: - Messages

    /// Some apps display inline labels; others show alerts/banners.
    /// We keep identifiers optional and assert using text if needed.
    /// TODO: Verify Accessibility Identifier (if available)
    static let errorMessageLabel = "errorMessage"

    /// TODO: Verify Accessibility Identifier (if available)
    static let successMessageLabel = "successMessage"
}
