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

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/a_Login'))

WebUI.setText(findTestObject('support/Verify_Facebook_Group_Link/input_Email _'), 'ceves28286@bittnex.com')

WebUI.setEncryptedText(findTestObject('support/Verify_Facebook_Group_Link/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/button_kt_sign_in_submit'))

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/div_Support'))

WebUI.assertElementVisible(findTestObject('support/Verify_Facebook_Group_Link/div_Join Our Facebook Group'), 0)

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/strong_Join Our Facebook Group'))

WebUI.switchToWindowIndex(0)

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/span_Newerrerret Account3'))

WebUI.click(findTestObject('support/Verify_Facebook_Group_Link/button_Sign Out'))

WebUI.closeBrowser()

