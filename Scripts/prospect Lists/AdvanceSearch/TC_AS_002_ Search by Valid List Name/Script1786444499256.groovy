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

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/button_kt_sign_in_submit'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/span_Prospect Lists'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/i_bi bi-sliders2 filter_icon'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/div_d-flex tags-input-container form-control'))

WebUI.setText(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/input_Enter List Name'), Serach_input)

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/button_Search'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/button_Filter'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/button_Close'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search by Valid List Name/button_Sign Out'))

WebUI.closeBrowser()

