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

WebUI.click(findTestObject('Login/Valid_Email_Invalid_Password/a_Login'))

WebUI.setText(findTestObject('Login/Valid_Email_Invalid_Password/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Login/Valid_Email_Invalid_Password/input_Password _'), 'bup9uRoGYm8=')

WebUI.click(findTestObject('Login/Valid_Email_Invalid_Password/button_kt_sign_in_submit'))

WebUI.assertElementVisible(findTestObject('Login/Valid_Email_Invalid_Password/div_The Login details are incorrect'), 0)

WebUI.assertElementText(findTestObject('Login/Valid_Email_Invalid_Password/div_The Login details are incorrect'), 'The Login details are incorrect', 
    0)

WebUI.closeBrowser()

