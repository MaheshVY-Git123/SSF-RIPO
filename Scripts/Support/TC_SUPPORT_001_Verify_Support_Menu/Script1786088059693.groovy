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

WebUI.click(findTestObject('support/Verify_Support_Menu/a_Login'))

WebUI.setText(findTestObject('support/Verify_Support_Menu/input_Email _'), 'ceves28286@bittnex.com')

WebUI.setEncryptedText(findTestObject('support/Verify_Support_Menu/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('support/Verify_Support_Menu/button_kt_sign_in_submit'))

WebUI.click(findTestObject('support/Verify_Support_Menu/div_Support'))

WebUI.assertElementVisible(findTestObject('support/Verify_Support_Menu/div_Support_1'), 0)

WebUI.assertElementVisible(findTestObject('support/Verify_Support_Menu/div_Live Support Call'), 0)

WebUI.assertElementText(findTestObject('support/Verify_Support_Menu/strong_Live Support Call'), 'Live Support Call', 0)

WebUI.assertElementVisible(findTestObject('support/Verify_Support_Menu/div_Email Support'), 0)

WebUI.assertElementText(findTestObject('support/Verify_Support_Menu/strong_Email Support'), 'Email Support', 0)

WebUI.assertElementVisible(findTestObject('support/Verify_Support_Menu/div_Training Center'), 0)

WebUI.assertElementText(findTestObject('support/Verify_Support_Menu/a_Training Center'), 'Training Center', 0)

WebUI.assertElementVisible(findTestObject('support/Verify_Support_Menu/div_Join Our Facebook Group'), 0)

WebUI.assertElementText(findTestObject('support/Verify_Support_Menu/strong_Join Our Facebook Group'), 'Join Our Facebook Group', 0)

WebUI.click(findTestObject('support/Verify_Support_Menu/span_Newerrerret Account3'))

WebUI.click(findTestObject('support/Verify_Support_Menu/button_Sign Out'))

WebUI.closeBrowser()

