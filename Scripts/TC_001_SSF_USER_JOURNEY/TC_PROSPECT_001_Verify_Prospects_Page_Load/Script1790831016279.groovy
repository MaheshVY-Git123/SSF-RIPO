import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// =====================================================
// 1. OPEN APPLICATION
// =====================================================
WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

// =====================================================
// 2. LOGIN
// =====================================================
WebUI.click(findTestObject('Find_prospects/Verify_Prospects_Page_Load/a_Login'))

WebUI.setText(findTestObject('Find_prospects/Verify_Prospects_Page_Load/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Find_prospects/Verify_Prospects_Page_Load/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Find_prospects/Verify_Prospects_Page_Load/button_kt_sign_in_submit'))

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================
WebUI.click(findTestObject('Find_prospects/Verify_Prospects_Page_Load/a_Prospect Lists'))

WebUI.delay(3)

// =====================================================
// 4. CREATE DYNAMIC TEST OBJECT
//    FIND FIRST LIST HAVING:
//    START + PAUSE + STOP
// =====================================================
TestObject firstMatchingList = new TestObject('firstMatchingList')

firstMatchingList.addProperty('xpath', ConditionType.EQUALS, '(//div[contains(@class,\'campagin-content\') and .//*[@alt=\'startStatusIcon.png\'] and .//*[@alt=\'pauseInactive.png\'] and .//*[@alt=\'stopInactive.png\']])[1]')

// =====================================================
// 5. CHECK WHETHER MATCHING LIST EXISTS
// =====================================================
if (WebUI.verifyElementPresent(firstMatchingList, 10, FailureHandling.OPTIONAL)) {
    WebUI.comment('First prospect list having Start, Pause and Stop buttons was found.')

    // =================================================
    // 6. SELECT FIRST MATCHING LIST
    // =================================================
    WebUI.click(firstMatchingList)

    WebUI.comment('First matching prospect list selected successfully.' // =================================================
        ) // NO MATCHING LIST
    // =================================================
} else {
    KeywordUtil.markFailed('No prospect list was found having Start, Pause and Stop buttons.')
}

// =====================================================
// 7. LOGOUT
// =====================================================
WebUI.click(
    findTestObject('Find_prospects/Page_SIX SIGMA/div_For people suggested by Facebook that you ha')
)

WebUI.click(
    findTestObject('Find_prospects/Page_SIX SIGMA/div_Hi I found you in the People You May Know f')
)

WebUI.clearText(
    findTestObject('Find_prospects/Page_SIX SIGMA/div_Hi I found you in the People You May Know f')
)

WebUI.sendKeys(
    findTestObject('Find_prospects/Page_SIX SIGMA/div_Hi I found you in the People You May Know f'),
    'Hi! I found you in the People You May Know feature on Facebook and we’ve got mutual friends, always a good sign. I just sent you a friend request. Love to stay in touch.fff'
)

WebUI.click(
    findTestObject('Find_prospects/Page_SIX SIGMA/span_Personalize with AI')
)

WebUI.setText(
    findTestObject('Find_prospects/Page_SIX SIGMA/input_New Message Template'),
    'People You May Know 123'
)

WebUI.click(
    findTestObject('Find_prospects/Page_SIX SIGMA/button_Save Template Name')
)

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/img_template_action_btns_img'))



WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_OK'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/span_CIUser24 New'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_Sign Out'))

// =====================================================
// 8. CLOSE BROWSER
// =====================================================
WebUI.closeBrowser()

