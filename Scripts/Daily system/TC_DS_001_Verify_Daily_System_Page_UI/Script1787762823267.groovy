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

WebUI.click(findTestObject('Daily_system/Verify_Daily_System_Page_UI/a_Login'))

WebUI.setText(findTestObject('Daily_system/Verify_Daily_System_Page_UI/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Daily_system/Verify_Daily_System_Page_UI/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Daily_system/Verify_Daily_System_Page_UI/button_kt_sign_in_submit'))

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h1_Daily System'), 0)

WebUI.assertElementText(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h1_Daily System'), 'Daily System', 0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/p_Log todays activity. Build predictable growth'), 
    0)

WebUI.assertElementText(findTestObject('Daily_system/Verify_Daily_System_Page_UI/p_Log todays activity. Build predictable growth'), 'Log today\'s activity. Build predictable growth.', 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/div_Daily Activity Log - Aug 11, 20260_Done0TASK'), 
    0)

WebUI.click(findTestObject('Daily_system/Verify_Daily_System_Page_UI/div_1 Find ProspectsiTrack your prospect lists a'))

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Find ProspectsiTrack your prospect lists and'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Start Conversations iFor everyone who accepte'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Build Relationships iTrack your follow-up and'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Stay Connected iLog your daily posts, stories'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Community iTrack your group activity. An acti'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/h2_Success iLog every new customer and referral'), 
    0)

WebUI.assertElementVisible(findTestObject('Daily_system/Verify_Daily_System_Page_UI/button_Save Daily System'), 0)

WebUI.click(findTestObject('Daily_system/Verify_Daily_System_Page_UI/span_CIUser24 New'))

WebUI.click(findTestObject('Daily_system/Verify_Daily_System_Page_UI/button_Sign Out'))

WebUI.closeBrowser()

