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
WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/button_kt_sign_in_submit'))

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/span_Prospect Lists'))

WebUI.delay(2)

// =====================================================
// 4. DEFINE STATUS OBJECTS
// =====================================================
TestObject stoppedStatus = findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_Stopeed')

TestObject pausedStatus = findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_Paused')

TestObject runningStatus = findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_Running')

// =====================================================
// 5. DEFINE STOP AND DELETE BUTTONS
// =====================================================
TestObject stopButton = findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_campaign-stop-btn.png')

TestObject deleteButton = findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_Delete')

// =====================================================
// 6. CHECK CURRENT LIST STATUS
// =====================================================
if (WebUI.verifyElementPresent(stoppedStatus, 5, FailureHandling.OPTIONAL)) {
    // =================================================
    // CASE 1: LIST IS ALREADY STOPPED
    // =================================================
    WebUI.comment('List is already STOPPED.')

    WebUI.comment('Proceeding directly to DELETE.') // =================================================
    // CASE 2: LIST IS PAUSED
    // =================================================
    // Verify STOPPED
    // =================================================
    // CASE 3: LIST IS RUNNING
    // =================================================
    // Verify STOPPED
    // =================================================
    // UNKNOWN STATUS
    // =================================================
} else if (WebUI.verifyElementPresent(pausedStatus, 5, FailureHandling.OPTIONAL)) {
    WebUI.comment('List is PAUSED.')

    WebUI.comment('Clicking STOP button.')

    WebUI.click(stopButton)

    WebUI.delay(3)

    WebUI.comment('Verifying list is STOPPED.')

    WebUI.verifyElementPresent(stoppedStatus, 10)
} else if (WebUI.verifyElementPresent(runningStatus, 5, FailureHandling.OPTIONAL)) {
    WebUI.comment('List is RUNNING.')

    WebUI.comment('Clicking STOP button.')

    WebUI.click(stopButton)

    WebUI.delay(3)

    WebUI.comment('Verifying list is STOPPED.')

    WebUI.verifyElementPresent(stoppedStatus, 10)
} else {
    WebUI.comment('List status could not be identified.')

    assert false : 'List is not in STOPPED, PAUSED, or RUNNING state.'
}

// =====================================================
// 7. CLICK DELETE
// =====================================================
WebUI.comment('Clicking DELETE icon.')

WebUI.click(deleteButton)

WebUI.delay(2)

// =====================================================
// 8. VERIFY DELETE POPUP
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/b_Delete Prospect List'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/b_Delete Prospect List'), 'Delete Prospect List')

// =====================================================
// 9. CONFIRM DELETE
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/button_Delete'))

WebUI.delay(2)

// =====================================================
// 10. VERIFY RESULT
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/img_swal2-image'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/div_The prospect list has started'), 'The prospect list was stopped. We retain data for your success rate, so you can\'t delete it now.')

// =====================================================
// 11. CLICK OK
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/button_OK'))

// =====================================================
// 12. SIGN OUT
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/Verify Stopped list cannot be deleted/button_Sign Out'))

// =====================================================
// 13. CLOSE BROWSER
// =====================================================
WebUI.closeBrowser()

