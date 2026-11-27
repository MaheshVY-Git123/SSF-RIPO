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

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/a_Login'))

WebUI.setText(findTestObject('Find_prospects/Page_SIX SIGMA/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('Find_prospects/Page_SIX SIGMA/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_kt_sign_in_submit'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/span_Prospect Lists'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/div_710203'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/div_For people suggested by Facebook that you ha'))

WebUI.setText(findTestObject('Find_prospects/Page_SIX SIGMA/div_Hi I found you in the People You May Know f'), 'Hi! I found you in the People You May Know feature on Facebook and we’ve got mutual friends, always a good sign. I just sent you a friend request. Love to stay in touch.ff')

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/span_Personalize with AI'))

WebUI.setText(findTestObject('Find_prospects/Page_SIX SIGMA/input_New Message Template'), 'People You May Know 123')

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_Save Template Name'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/img_template_action_btns_img'))

WebUI.rightClick(findTestObject('Find_prospects/Page_SIX SIGMA/div_swal2-html-container'))

WebUI.assertElementText(findTestObject('Find_prospects/Page_SIX SIGMA/div_swal2-html-container'), 'Messages Updated Successfully', 
    0)

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_OK'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/span_CIUser24 New'))

WebUI.click(findTestObject('Find_prospects/Page_SIX SIGMA/button_Sign Out'))

WebUI.closeBrowser()

