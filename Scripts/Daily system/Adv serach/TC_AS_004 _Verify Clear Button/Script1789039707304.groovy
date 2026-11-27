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


// Open Browser
WebUI.openBrowser(null)

WebUI.maximizeWindow()

// Navigate to application
WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

// Click Login
WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/a_Login')
)

// Enter Email
WebUI.setText(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Email _'),
	'legis38104@juhxs.com'
)

// Enter Password
WebUI.setEncryptedText(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Password _'),
	'PGAKMv6JcgGMZyyBPXFO/g=='
)

// Click Sign In
WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/button_kt_sign_in_submit')
)

// Wait for page to load
WebUI.delay(3)


// ================================
// OPEN ADVANCE SEARCH
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/button_calendar-btn cus_slice_img')
)

WebUI.delay(1)


// ================================
// SELECT FROM DATE
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Month, Day, Year')
)

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/div_Choose Tuesday, September 8th, 2026')
)


// ================================
// SELECT TO DATE
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Month, Day, Year_1')
)

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/div_Choose Thursday, September 10th, 2026')
)


// ================================
// CLICK CLEAR
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/button_Clear')
)


// ================================
// VERIFY FROM DATE IS EMPTY
// ================================

WebUI.verifyElementAttributeValue(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Month, Day, Year'),
	'value',
	'',
	10
)

WebUI.comment('PASS: From date field is cleared')


// ================================
// VERIFY TO DATE IS EMPTY
// ================================

WebUI.verifyElementAttributeValue(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/input_Month, Day, Year_1'),
	'value',
	'',
	10
)

WebUI.comment('PASS: To date field is cleared')




// ================================
// CANCEL ADVANCE SEARCH
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/button_Cancel')
)


// ================================
// LOGOUT
// ================================

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/span_CIUser24 New')
)

WebUI.click(
	findTestObject('Daily_system/Advance Search/Verify Clear Button/button_Sign Out')
)


// Close Browser
WebUI.closeBrowser()