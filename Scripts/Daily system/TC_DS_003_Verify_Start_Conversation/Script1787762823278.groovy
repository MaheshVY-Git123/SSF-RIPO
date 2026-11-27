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

WebUI.maximizeWindow()

WebUI.click(findTestObject('Daily_system/Start_Conversation/a_Login'))

WebUI.setText(findTestObject('Daily_system/Start_Conversation/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Daily_system/Start_Conversation/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Daily_system/Start_Conversation/button_kt_sign_in_submit'))

WebUI.setText(findTestObject('Daily_system/Start_Conversation/input_e.g. 10'), '1')

WebUI.setText(findTestObject('Daily_system/Start_Conversation/input_e.g. 10_1'), '1')

WebUI.setText(findTestObject('Daily_system/Start_Conversation/input_e.g. 10_2'), '1')

WebUI.setText(findTestObject('Daily_system/Start_Conversation/input_e.g. 10_3'), '1')

WebUI.click(findTestObject('Daily_system/Start_Conversation/div_2Start Conversations iFor everyone who accep'))

WebUI.assertElementVisible(findTestObject('Daily_system/Start_Conversation/div_Complete'), 0)

WebUI.click(findTestObject('Daily_system/Start_Conversation/span_CIUser24 New'))

WebUI.click(findTestObject('Daily_system/Start_Conversation/button_Sign Out'))

WebUI.closeBrowser()

