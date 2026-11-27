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

WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/a_Login'))

WebUI.setText(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/input_Email _'), 'sofeha4925@cwsgear.com')

WebUI.setEncryptedText(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/button_kt_sign_in_submit'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/span_New Account'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/button_Edit Account'))

WebUI.setText(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/input_Enter your last name'), 'A')

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/button_Update'))

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/p_Last name must be between 3 and 15 characters'), 
    0)

WebUI.assertElementText(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/p_Last name must be between 3 and 15 characters'), 
    'Last name must be between 3 and 15 characters.', 0)

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/button_Close'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/span_New Account'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify Last Name does not accept a single-character value/button_Sign Out'))

WebUI.closeBrowser()

