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

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/input_Password _'), 
    'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_kt_sign_in_submit'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/span_Prospect Lists'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Filter'))

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/div_Advance Search'), 
    'Advance Search', 0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_List Name'), 
    0)

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_List Name'), 
    'List Name', 0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_Status'), 
    0)

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_Status'), 
    'Status', 0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/h3_Select the Date Range'), 
    0)

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/h3_Select the Date Range'), 
    'Select the Date Range', 0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_From'), 
    0)

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_From'), 
    'From', 0)

WebUI.assertElementText(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_To'), 
    'To', 0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/label_To'), 
    0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Cancel'), 
    0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Clear'), 
    0)

WebUI.assertElementVisible(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Search'), 
    0)

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Close'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Verify_All_Fields_In_Advance_Search/button_Sign Out'))

WebUI.closeBrowser()

