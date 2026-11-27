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

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/a_Login'))

WebUI.setText(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/input_Password _'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/button_kt_sign_in_submit'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/button_calendar-btn cus_slice_img'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/input_Month, Day, Year'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/div_Choose Sunday, August 30th, 2026'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/input_Month, Day, Year_1'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/div_Choose Tuesday, September 8th, 2026'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/button_Search'))

WebUI.rightClick(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/div_Weekly Activity Log - Aug 30, 2026  Sep 08,'))

WebUI.assertElementVisible(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/div_Weekly Activity Log - Aug 30, 2026  Sep 08,'), 
    0)

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/span_CIUser24 New'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Search with Valid Date Range/button_Sign Out'))

WebUI.closeBrowser()

