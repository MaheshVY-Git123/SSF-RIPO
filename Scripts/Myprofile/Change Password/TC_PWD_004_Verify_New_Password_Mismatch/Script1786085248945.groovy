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

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/a_Login'))

WebUI.setText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/input_Email _'), 'sofeha4925@cwsgear.com')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/button_kt_sign_in_submit'))

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/span_Newerrerret Account3'))

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/button_Change Password'))

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/input_Enter your current password'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/input_Enter new password'), 
    'PGAKMv6JcgF5bVY7EJ9FDg==')

WebUI.setEncryptedText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/input_Re-enter password'), 
    'PGAKMv6JcgHR+VdM0nMovw==')

WebUI.assertElementVisible(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/p_Both password fields must match exactly'), 
    0)

WebUI.assertElementText(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/p_Both password fields must match exactly'), 
    'Both password fields must match exactly.', 0)

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/button_Close'))

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/div_Newerrerret Account3'))

WebUI.click(findTestObject('My_profile/Change_Password/Verify_New_Password_Mismatch/button_Sign Out'))

WebUI.closeBrowser()

