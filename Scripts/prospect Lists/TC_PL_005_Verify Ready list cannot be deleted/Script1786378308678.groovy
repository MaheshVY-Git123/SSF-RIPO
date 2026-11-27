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
WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/button_kt_sign_in_submit'))

// =====================================================
// 3. OPEN PROSPECT LISTS
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/span_Prospect Lists'))

WebUI.delay(2)

// =====================================================
// 4. DEFINE OBJECTS
// =====================================================
TestObject runningList = findTestObject('prospect_Lists/Verify Ready list cannot be deleted/img_Running')

TestObject startButton = findTestObject('prospect_Lists/Verify Ready list cannot be deleted/img_startStatusIcon.png')

TestObject deleteButton = findTestObject('prospect_Lists/Verify Ready list cannot be deleted/img_Delete')

// =====================================================
// 5. CHECK IF LIST IS RUNNING
// =====================================================
if (WebUI.verifyElementPresent(runningList, 5, FailureHandling.OPTIONAL)) {
    // =================================================
    // LIST IS ALREADY RUNNING
    // =================================================
    WebUI.comment('List is already RUNNING. Proceeding directly to Delete.') // =================================================
    // LIST IS NOT RUNNING
    // =================================================
    // =================================================
    // 6. START LIST
    // =================================================
    // =================================================
    // 7. VERIFY LIST IS RUNNING
    // =================================================
} else {
    WebUI.comment('List is not RUNNING. Starting the list first.')

    WebUI.click(startButton)

    WebUI.delay(3)

    WebUI.comment('Verifying that the list is RUNNING.')

    WebUI.verifyElementPresent(runningList, 10)
}

// =====================================================
// 8. CLICK DELETE
// =====================================================
WebUI.comment('Clicking Delete on the running list.')

WebUI.click(deleteButton)

WebUI.delay(2)

// =====================================================
// 9. VERIFY DELETE CONFIRMATION POPUP
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/b_Delete Prospect List'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/b_Delete Prospect List'), 'Delete Prospect List')

// =====================================================
// 10. CLICK DELETE IN POPUP
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/button_Delete'))

WebUI.delay(2)

// =====================================================
// 11. VERIFY DELETE IS NOT ALLOWED
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/div_The prospect list has started'))

WebUI.verifyElementText(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/div_The prospect list has started'), 'The prospect list has started. We track data for your success rate, so you can\'t delete it now.')

// =====================================================
// 12. VERIFY ALERT
// =====================================================
WebUI.verifyElementVisible(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/img_swal2-image'))

// =====================================================
// 13. CLICK OK
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/button_OK'))

// =====================================================
// 14. SIGN OUT
// =====================================================
WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/Verify Ready list cannot be deleted/button_Sign Out'))

// =====================================================
// 15. CLOSE BROWSER
// =====================================================
WebUI.closeBrowser()

