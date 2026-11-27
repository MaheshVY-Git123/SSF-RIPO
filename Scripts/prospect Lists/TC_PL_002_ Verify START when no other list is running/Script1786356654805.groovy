import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// =====================================================
// 1. OPEN APPLICATION
// =====================================================

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl(
    'https://qasixsigmafunnels.schoolyug.com/'
)

// =====================================================
// 2. LOGIN
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/a_Login'
    )
)

WebUI.setText(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/input_Email _'
    ),
    'legis38104@juhxs.com'
)

WebUI.setEncryptedText(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/input_Password _'
    ),
    'PGAKMv6JcgGMZyyBPXFO/g=='
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/button_kt_sign_in_submit'
    )
)

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/span_Prospect Lists'
    )
)

WebUI.delay(2)

// =====================================================
// 4. DEFINE OBJECTS
// =====================================================

TestObject runningStatus = findTestObject(
    'prospect_Lists/Verify START when no other list is running/img_Running'
)

TestObject startButton = findTestObject(
    'prospect_Lists/Verify START when no other list is running/img_startStatusIcon.png'
)

// =====================================================
// 5. CHECK WHETHER LIST IS ALREADY RUNNING
// =====================================================

if (WebUI.verifyElementPresent(
        runningStatus,
        5,
        FailureHandling.OPTIONAL)) {

    // =================================================
    // CASE 1: LIST IS ALREADY RUNNING
    // =================================================

    WebUI.comment(
        'List is already RUNNING.'
    )

    // FAIL THE TEST CASE
    KeywordUtil.markFailed(
        'Test failed: The prospect list is already RUNNING.'
    )

} else {

    // =================================================
    // CASE 2: LIST IS NOT RUNNING
    // =================================================

    WebUI.comment(
        'List is not RUNNING. Starting the list.'
    )

    // Click START
    WebUI.click(startButton)

    WebUI.delay(3)

    // =================================================
    // VERIFY LIST IS RUNNING
    // =================================================

    if (WebUI.verifyElementPresent(
            runningStatus,
            10,
            FailureHandling.OPTIONAL)) {

        WebUI.comment(
            'List started successfully and is now RUNNING.'
        )

    } else {

        // START FAILED
        KeywordUtil.markFailed(
            'Test failed: List did not become RUNNING after clicking START.'
        )
    }
}

// =====================================================
// 6. LOGOUT
// =====================================================

WebUI.comment('Logging out.')

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/span_CIUser24 New'
    )
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify START when no other list is running/button_Sign Out'
    )
)

// =====================================================
// 7. CLOSE BROWSER
// =====================================================

WebUI.closeBrowser()