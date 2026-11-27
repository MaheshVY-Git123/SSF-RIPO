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

WebUI.click(findTestObject('Daily_system/Success_Section/a_Login'))

WebUI.setText(findTestObject('Daily_system/Success_Section/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Daily_system/Success_Section/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Daily_system/Success_Section/button_kt_sign_in_submit'))

WebUI.setText(findTestObject('Daily_system/Success_Section/input_e.g. 10'), '10')

WebUI.setText(findTestObject('Daily_system/Success_Section/input_e.g. 10_1'), '12')

WebUI.click(findTestObject('Daily_system/Success_Section/div_6Success iLog every new customer and referra'))

WebUI.rightClick(findTestObject('Daily_system/Success_Section/div_Complete'))

WebUI.assertElementVisible(findTestObject('Daily_system/Success_Section/div_Complete'), 0)

WebUI.click(findTestObject('Daily_system/Success_Section/span_CIUser24 New'))

WebUI.click(findTestObject('Daily_system/Success_Section/button_Sign Out'))

WebUI.closeBrowser()

