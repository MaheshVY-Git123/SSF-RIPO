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

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/a_Login'))

WebUI.setText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/input_Email _'), 'sofeha4925@cwsgear.com')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/input_Password _'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/button_kt_sign_in_submit'))

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/span_Newerrerret Account3'))

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/button_Change Password'))

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/input_Enter your current password'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/input_Enter new password'), 
    'PGAKMv6JcgF5bVY7EJ9FDg==')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/input_Re-enter password'), 
    'PGAKMv6JcgF5bVY7EJ9FDg==')

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/button_Update'))

WebUI.assertElementText(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/span_success-message-id'), 
    'Password changed successfully!', 0)

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/button_Close'))

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/span_Newerrerret Account3'))

WebUI.click(findTestObject('My_profile/Change_Password/Change_Password_With_Valid_Details/button_Sign Out'))

WebUI.closeBrowser()

