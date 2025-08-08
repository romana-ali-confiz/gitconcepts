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

WebUI.openBrowser('https://www.lambdatest.com/')

WebUI.click(findTestObject('Page_LambdaTest - AI Powered Testing Tool  _b3df37/a_Start free with Email'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Page_Sign up for free  Cross Browser Testin_e00a65/Page_Sign up for free  Cross Browser Testing Tool  LambdaTest/input_or signup via mail_email'), 
    'abdfvh')

WebUI.setText(findTestObject('Page_Sign up for free  Cross Browser Testin_e00a65/Page_Sign up for free  Cross Browser Testing Tool  LambdaTest/input_or signup via mail_password'), 
    'jfghjfkgb')

WebUI.click(findTestObject('Page_Sign up for free  Cross Browser Testin_e00a65/button_SIGN UP'))

WebUI.verifyElementPresent(findTestObject('Page_Sign up for free  Cross Browser Testin_e00a65/p_Invalid email address'), 
    0)

WebUI.closeBrowser()

