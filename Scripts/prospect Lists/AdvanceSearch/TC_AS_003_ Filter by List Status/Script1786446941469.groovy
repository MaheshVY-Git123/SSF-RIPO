import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable as GlobalVariable

// ======================================================
// OPEN BROWSER
// ======================================================
WebUI.openBrowser(null)

WebUI.maximizeWindow()

// ======================================================
// NAVIGATE TO APPLICATION
// ======================================================
WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

// ======================================================
// LOGIN
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/input_Email _'), 
    'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/input_Password _'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/button_kt_sign_in_submit'))

// ======================================================
// GO TO PROSPECT LISTS
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/span_Prospect Lists'))

// ======================================================
// CLICK FILTER
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/button_Filter'))

// ======================================================
// GET STATUS FROM EXCEL
// ======================================================
TestData excelData = findTestData('Data Files/prospect list/List_status')

// Get first row from Excel
String prospectList = Status

WebUI.comment('======================================')

WebUI.comment(('STATUS FROM EXCEL = [' + prospectList) + ']')

WebUI.comment('======================================')

// ======================================================
// CHECK EXCEL VALUE
// ======================================================
if ((prospectList == null) || prospectList.trim().isEmpty()) {
    WebUI.comment('ERROR: Status from Excel is EMPTY')

    WebUI.closeBrowser()

    assert false : 'Status value from Excel is empty'
}

// ======================================================
// OPEN STATUS DROPDOWN
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/div_react-select-5-placeholder'))

WebUI.delay(1)

// ======================================================
// CREATE DYNAMIC DROPDOWN OPTION
// ======================================================
TestObject dropdownOption = new TestObject('dynamicDropdownOption')

dropdownOption.addProperty('xpath', ConditionType.EQUALS, ('//div[@role=\'option\' and normalize-space()=\'' + prospectList.trim()) + 
    '\']')

// ======================================================
// VERIFY OPTION EXISTS
// ======================================================
WebUI.verifyElementPresent(dropdownOption, 10)

// ======================================================
// CLICK EXCEL VALUE IN DROPDOWN
// ======================================================
WebUI.click(dropdownOption)

// ======================================================
// CLICK SEARCH
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/button_Search'))

// ======================================================
// WAIT FOR RESULTS
// ======================================================
WebUI.delay(3)

// ======================================================
// CLICK RESULT
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/span_CIUser24 New'))

// ======================================================
// SIGN OUT
// ======================================================
WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Filter by List Status/button_Sign Out'))

// ======================================================
// CLOSE BROWSER
// ======================================================
WebUI.closeBrowser()

