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

WebUI.click(findTestObject('Navigation/Verify_Prospect_Lists_Tab/a_Login'))

WebUI.setText(findTestObject('Navigation/Verify_Prospect_Lists_Tab/input_Email _'), 'ceves28286@bittnex.com')

WebUI.setEncryptedText(findTestObject('Navigation/Verify_Prospect_Lists_Tab/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Navigation/Verify_Prospect_Lists_Tab/button_kt_sign_in_submit'))

WebUI.click(findTestObject('Navigation/Verify_Prospect_Lists_Tab/span_Prospect Lists'))

WebUI.assertElementText(findTestObject('Navigation/Verify_Prospect_Lists_Tab/div_Prospect Lists'), 'Prospect Lists', 0)

WebUI.assertElementText(findTestObject('Navigation/Verify_Prospect_Lists_Tab/div_Set up your messages. Start your prospect li'), 'Set up your messages. Start your prospect list.', 
    0)

WebUI.click(findTestObject('Navigation/Verify_Prospect_Lists_Tab/span_new acc new acc'))

WebUI.click(findTestObject('Navigation/Verify_Prospect_Lists_Tab/button_Sign Out'))

WebUI.closeBrowser()

