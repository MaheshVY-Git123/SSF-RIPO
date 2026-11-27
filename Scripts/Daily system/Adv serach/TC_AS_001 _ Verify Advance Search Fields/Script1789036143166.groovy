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

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/a_Login'))

WebUI.setText(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/button_kt_sign_in_submit'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/button_calendar-btn cus_slice_img'))

WebUI.rightClick(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/div_Advance Search'))

WebUI.assertElementVisible(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/div_Advance Search'), 
    0)

WebUI.rightClick(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/h3_Select the Date Range'))

WebUI.assertElementVisible(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/h3_Select the Date Range'), 
    0)

WebUI.rightClick(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Month, Day, Year'))

WebUI.assertElementVisible(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Month, Day, Year_1'), 
    0)

WebUI.rightClick(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Month, Day, Year_2'))

WebUI.assertElementVisible(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/input_Month, Day, Year_1'), 
    0)

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Date Selection/button_Close'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/span_CIUser24 New'))

WebUI.click(findTestObject('Daily_system/Advance Search/Verify Advance Search Fields/button_Sign Out'))

WebUI.closeBrowser()

