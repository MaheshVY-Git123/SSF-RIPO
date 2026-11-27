import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.WebDriver as WebDriver
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser(null)

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://qasixsigmafunnels.schoolyug.com/')

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/a_Login'))

WebUI.setText(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/input_Email _'), 'legis38104@juhxs.com')

WebUI.setEncryptedText(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/input_Password _'), 'PGAKMv6JcgGMZyyBPXFO/g==')

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/button_kt_sign_in_submit'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/span_Prospect Lists'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/button_Filter'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/input_Month, Day, Year'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/div_Choose Sunday, July 26th, 2026'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/input_Month, Day, Year_1'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/div_Choose Tuesday, August 11th, 2026'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/button_Search'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/span_CIUser24 New'))

WebUI.click(findTestObject('prospect_Lists/AdvanceSearchfilter/Search Using Date Range/button_Sign Out'))

WebUI.closeBrowser()

