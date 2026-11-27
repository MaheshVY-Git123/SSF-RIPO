import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// =====================================================
// 1. OPEN APPLICATION
// =====================================================
WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

// =====================================================
// 2. LOGIN
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/button_kt_sign_in_submit'))

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/span_Prospect Lists'))

WebUI.delay(2)

// =====================================================
// 4. DEFINE OBJECTS
// =====================================================
TestObject pausedStatus = findTestObject('prospect_Lists/Verify Paused list cannot be deleted/img_Paused')

TestObject runningStatus = findTestObject('prospect_Lists/Verify Paused list cannot be deleted/img_Running')

TestObject startButton = findTestObject('prospect_Lists/Verify Ready list cannot be deleted/img_startStatusIcon.png')

TestObject pauseButton = findTestObject('prospect_Lists/Verify Paused list cannot be deleted/img_pauseStatus.png')

TestObject deleteButton = findTestObject('prospect_Lists/Verify Paused list cannot be deleted/img_Delete')

// =====================================================
// 5. CHECK IF LIST IS ALREADY PAUSED
// =====================================================
if (WebUI.verifyElementPresent(pausedStatus, 5, FailureHandling.OPTIONAL)) {
    // =================================================
    // LIST IS ALREADY PAUSED
    // =================================================
    WebUI.comment('List is already PAUSED. Proceeding directly to DELETE.') // =================================================
    // LIST IS NOT PAUSED
    // =================================================
    // =================================================
    // 6. START LIST
    // =================================================
    // =================================================
    // 7. VERIFY LIST IS RUNNING
    // =================================================
    // =================================================
    // 8. PAUSE RUNNING LIST
    // =================================================
    // =================================================
    // 9. VERIFY LIST IS PAUSED
    // =================================================
} else {
    WebUI.comment('List is not PAUSED. Starting the list first.')

    WebUI.click(startButton)

    WebUI.delay(3)

    WebUI.comment('Verifying that the list is RUNNING.')

    WebUI.verifyElementPresent(runningStatus, 5)

    WebUI.comment('Pausing the running list.')

    WebUI.click(pauseButton)	

    WebUI.delay(3)

    WebUI.comment('Verifying that the list is PAUSED.')

    WebUI.verifyElementPresent(pausedStatus, 5)
}

// =====================================================
// 10. CLICK DELETE
// =====================================================
WebUI.comment('Clicking DELETE.')

WebUI.click(deleteButton)

WebUI.delay(2)

// =====================================================
// 11. VERIFY DELETE POPUP
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/b_Delete Prospect List'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/b_Delete Prospect List'), 'Delete Prospect List')

// =====================================================
// 12. CONFIRM DELETE
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/button_Delete'))

WebUI.delay(2)

// =====================================================
// 13. VERIFY EXPECTED MESSAGE
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/div_The prospect list has started'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/div_The prospect list has started'), 'The prospect list is currently paused. We track data for your success rate, so you can\'t delete it now.')

// =====================================================
// 14. CLICK OK
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/button_OK'))

// =====================================================
// 15. SIGN OUT
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/Verify Paused list cannot be deleted/button_Sign Out'))

// =====================================================
// 16. CLOSE BROWSER
// =====================================================
WebUI.closeBrowser()

