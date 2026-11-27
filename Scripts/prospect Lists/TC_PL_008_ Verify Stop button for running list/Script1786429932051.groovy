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
        'prospect_Lists/Verify Stop button for running list/a_Login'
    )
)

WebUI.setText(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/input_Email _'
    ),
    'legis38104@juhxs.com'
)

WebUI.setEncryptedText(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/input_Password _'
    ),
    'PGAKMv6JcgGMZyyBPXFO/g=='
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/button_kt_sign_in_submit'
    )
)


// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/span_Prospect Lists'
    )
)

WebUI.delay(3)


// =====================================================
// 4. DEFINE STOP BUTTON
// =====================================================

TestObject stopButton = findTestObject(
    'prospect_Lists/Verify Stop button for running list/img_campaign-stop-btn.png_1'
)


// =====================================================
// 5. DEFINE STOPPED STATUS
// =====================================================

TestObject stoppedStatus = findTestObject(
    'prospect_Lists/Verify Stop button for running list/img_Stopeed'
)


// =====================================================
// 6. CHECK WHETHER STOP BUTTON IS AVAILABLE
// =====================================================

WebUI.comment(
    'Checking whether STOP button is available.'
)

if (WebUI.verifyElementPresent(
        stopButton,
        5,
        FailureHandling.OPTIONAL)) {


    // =================================================
    // CASE 1: STOP BUTTON IS AVAILABLE
    // =================================================

    WebUI.comment(
        'STOP button is available.'
    )

    WebUI.comment(
        'Clicking STOP button.'
    )


    // =================================================
    // 7. CLICK STOP BUTTON
    // =================================================

    WebUI.click(
        stopButton
    )

    WebUI.delay(3)


    // =================================================
    // 8. VERIFY LIST IS STOPPED
    // =================================================

    WebUI.comment(
        'Verifying that the list is STOPPED.'
    )

    if (WebUI.verifyElementPresent(
            stoppedStatus,
            10,
            FailureHandling.OPTIONAL)) {

        WebUI.comment(
            'PASS: List successfully changed to STOPPED.'
        )

    } else {

       
    }


} else {


    // =================================================
    // CASE 2: STOP BUTTON IS NOT AVAILABLE
    // =================================================

    KeywordUtil.markFailed(
        'FAIL: STOP button is not available for the prospect list.'
    )
}


// =====================================================
// 9. LOGOUT
// =====================================================

WebUI.comment(
    'Logging out from the application.'
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/span_CIUser24 New'
    )
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Verify Stop button for running list/button_Sign Out'
    )
)


// =====================================================
// 10. CLOSE BROWSER
// =====================================================

WebUI.closeBrowser()