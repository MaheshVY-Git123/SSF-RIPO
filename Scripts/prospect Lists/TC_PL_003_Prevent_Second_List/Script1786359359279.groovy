import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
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
    findTestObject('prospect_Lists/Prevent_Second_List/a_Login')
)

WebUI.setText(
    findTestObject('prospect_Lists/Prevent_Second_List/input_Email _'),
    'legis38104@juhxs.com'
)

WebUI.setEncryptedText(
    findTestObject('prospect_Lists/Prevent_Second_List/input_Password _'),
    'PGAKMv6JcgGMZyyBPXFO/g=='
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/button_kt_sign_in_submit'
    )
)


// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/span_Prospect Lists'
    )
)

WebUI.delay(2)


// =====================================================
// 4. DEFINE RUNNING LIST OBJECT
// =====================================================

TestObject runningList = findTestObject(
    'prospect_Lists/Prevent_Second_List/img_Running'
)


// =====================================================
// 5. CHECK IF A LIST IS ALREADY RUNNING
// =====================================================

if (WebUI.verifyElementPresent(
        runningList,
        5,
        FailureHandling.OPTIONAL)) {

    WebUI.comment(
        'Running list found. Pausing the running list.'
    )


    // =================================================
    // PAUSE RUNNING LIST
    // =================================================

    WebUI.click(
        findTestObject(
            'prospect_Lists/Prevent_Second_List/img_pauseStatus.png'
        )
    )

    WebUI.delay(3)
	
	
	WebUI.click(
		findTestObject(
			'prospect_Lists/Prevent_Second_List/img_startStatusIcon.png'
		)
	)


    // =================================================
    // VERIFY RUNNING LIST IS PAUSED
    // =================================================

    if (WebUI.verifyElementPresent(
            runningList,
            3,
            FailureHandling.OPTIONAL)) {

        KeywordUtil.markFailed(
            'The list is still RUNNING after clicking Pause.'
        )

    } else {

        WebUI.comment(
            'Running list has been paused successfully.'
        )
    }

} else {

    WebUI.comment(
    'Starting the first prospect list.'
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/img_startStatusIcon.png'
    )
)

WebUI.delay(3)
}


// =====================================================
// 6. START FIRST LIST
// =====================================================




// =====================================================
// 7. VERIFY FIRST LIST IS RUNNING
// =====================================================

WebUI.comment(
    'Verifying first list is running.'
)

if (WebUI.verifyElementPresent(
        runningList,
        10,
        FailureHandling.OPTIONAL)) {

    WebUI.comment(
        'First prospect list is RUNNING successfully.'
    )

} else {

    KeywordUtil.markFailed(
        'First prospect list did not start.'
    )
}


// =====================================================
// 8. TRY TO START SECOND LIST
// =====================================================

WebUI.comment(
    'Trying to start the second prospect list.'
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/img_startStatusIcon.png_1'
    )
)

WebUI.delay(2)


// =====================================================
// 9. VERIFY ERROR MESSAGE
// =====================================================

TestObject errorMessage = findTestObject(
    'prospect_Lists/Prevent_Second_List/div_A prospect list is still running, so please'
)

WebUI.verifyElementPresent(
    errorMessage,
    5
)

WebUI.verifyElementText(
    errorMessage,
    'A prospect list is still running, so please stop or pause it before starting a new prospect list.'
)


// =====================================================
// 10. CLICK OK
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/button_OK'
    )
)


// =====================================================
// 11. SIGN OUT
// =====================================================

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/span_CIUser24 New'
    )
)

WebUI.click(
    findTestObject(
        'prospect_Lists/Prevent_Second_List/button_Sign Out'
    )
)


// =====================================================
// 12. CLOSE BROWSER
// =====================================================

WebUI.closeBrowser()