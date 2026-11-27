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

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/a_Login'))

WebUI.setText(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Email _'), 'sofeha4925@cwsgear.com')

WebUI.setEncryptedText(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/button_kt_sign_in_submit'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/span_new acc new acc'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/button_Edit Account'))

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/h5_Edit Account'), 0)

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Enter your first name'), 
    0)

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Enter your last name'), 
    0)

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Email'), 0)

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/div_USA, Canada, and others (1)'), 
    0)

WebUI.assertElementVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/input_Enter phone number'), 
    0)

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/button_Close'))

WebUI.assertElementNotVisible(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/h5_Edit Account'), 0)

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/span_new acc new acc'))

WebUI.click(findTestObject('My_profile/Edit_Account/Verify_Edit_Account_Popup/button_Sign Out'))

WebUI.closeBrowser()

