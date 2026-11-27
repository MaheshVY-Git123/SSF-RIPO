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

WebUI.click(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.sendKeys(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/input_Password _'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/span_Prospect Lists'))

WebUI.assertElementText(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/div_Prospect Lists'), 'Prospect Lists', 
    0)

WebUI.assertElementText(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/div_Set up your messages. Start your prospect li'), 
    'Set up your messages. Start your prospect list.', 0)

WebUI.click(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/Verify Prospect Lists page is displayed/button_Sign Out'))

WebUI.closeBrowser()

