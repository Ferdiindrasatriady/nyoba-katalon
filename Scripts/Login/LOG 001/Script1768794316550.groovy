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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://dashboard-ums.telkomuniversity.ac.id/login')

WebUI.setText(findTestObject('Object Repository/Page_Satu Template  Telkom University/input_Username_username-login'), 'aryoyus')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Satu Template  Telkom University/input_Password_-password-login'), 
    'h1T28bmK5lWASggUAtPzMw==')

WebUI.click(findTestObject('Object Repository/Page_Satu Template  Telkom University/button_Password_MuiButtonBase-root MuiIconB_af9cc5'))

WebUI.click(findTestObject('Object Repository/Page_Satu Template  Telkom University/button_Login'))

WebUI.click(findTestObject('Object Repository/Page_Satu Template  Telkom University/input_Password_-password-login'))

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Satu Template  Telkom University/input_Password_-password-login'), 
    'h1T28bmK5lVa/jsRYFQd9A==')

WebUI.click(findTestObject('Object Repository/Page_Satu Template  Telkom University/button_Login'))

WebUI.closeBrowser()

