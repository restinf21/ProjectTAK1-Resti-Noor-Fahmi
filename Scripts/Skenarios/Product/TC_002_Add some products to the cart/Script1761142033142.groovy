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

WebUI.callTestCase(findTestCase('Skenarios/Product/TC_001_View Product Detail (Iphone6)'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Detail Product/Page_STORE/Iphone6_add to cart_btn'))

WebUI.click(findTestObject('Detail Product/Page_STORE/home_btn'))

WebUI.click(findTestObject('Home Page/Page_STORE/Sony vaio i7_btn'))

WebUI.verifyElementVisible(findTestObject('Detail Product/Page_STORE/Sony vaio i7_txt'))

WebUI.click(findTestObject('Detail Product/Page_STORE/Sony vaio_add to cart_btn'))

WebUI.click(findTestObject('Detail Product/Page_STORE/home_btn'))

WebUI.click(findTestObject('Home Page/Page_STORE/Next-page_btn'))

WebUI.click(findTestObject('Home Page/Page_STORE/Macbook air_btn'))

WebUI.verifyElementVisible(findTestObject('Detail Product/Page_STORE/MacBook air_txt'))

WebUI.click(findTestObject('Detail Product/Page_STORE/Macbook air_add to cart_btn'))

WebUI.click(findTestObject('Detail Product/Page_STORE/Cart_btn'))

