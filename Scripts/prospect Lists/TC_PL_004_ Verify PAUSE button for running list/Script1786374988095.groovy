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
        'prospect_Lists/Verify PAUSE button for running list/a_Login'
    )
)

WebUI.setText(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/input_Email _'
    ),
    'legis38104@juhxs.com'
)

WebUI.setEncryptedText(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/input_Password _'
    ),
    'PGAKMv6JcgGMZyyBPXFO/g=='
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/button_kt_sign_in_submit'
    )
)

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/span_Prospect Lists'
    )
)

WebUI.delay(2)

// =====================================================
// 4. DEFINE TEST OBJECTS
// =====================================================

TestObject pauseButton = findTestObject(
    'prospect_Lists/Verify PAUSE button for running list/img_pauseStatus.png'
)



TestObject pausedStatus = findTestObject(
    'prospect_Lists/Verify PAUSE button for running list/img_Paused'
)

// =====================================================
// 5. CHECK PAUSE BUTTON
// =====================================================

if (WebUI.verifyElementPresent(
        pauseButton,
        5,
        FailureHandling.OPTIONAL)) {

    // =================================================
    // PAUSE BUTTON IS AVAILABLE
    // =================================================

    WebUI.comment(
        'PAUSE button is available.'
    )

    // =================================================
    // 6. CLICK PAUSE
    // =================================================

    WebUI.comment(
        'Clicking PAUSE button.'
    )

    WebUI.click(pauseButton)

    WebUI.delay(3)

    // =================================================
    // 7. VERIFY LIST IS PAUSED
    // =================================================

    WebUI.comment(
        'Verifying list is PAUSED.'
    )

    if (WebUI.verifyElementPresent(
            pausedStatus,
            10,
            FailureHandling.OPTIONAL)) {

        WebUI.comment(
            'List successfully changed to PAUSED.'
        )

    } else {

        KeywordUtil.markFailed(
            'Test failed: List did not become PAUSED after clicking PAUSE.'
        )
    }

} else {

    // =================================================
    // PAUSE BUTTON IS NOT AVAILABLE
    // =================================================

    KeywordUtil.markFailed(
        'Test failed: PAUSE button is not available for the list.'
    )
}

// =====================================================
// 8. SIGN OUT
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/span_CIUser24 New'
    )
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify PAUSE button for running list/button_Sign Out'
    )
)

// =====================================================
// 9. CLOSE BROWSER
// =====================================================

WebUI.closeBrowser()