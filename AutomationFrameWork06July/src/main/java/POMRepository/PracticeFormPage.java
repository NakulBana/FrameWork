package POMRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLibrary.BaseClass;

public class PracticeFormPage extends BaseClass {

//	Creating Constructor
//	1)Constructor name must be the same as the class name.
//  2)It does not have any return type (not even void).
//  3)It is automatically called when we create an object using the new keyword.
//  4)It is used to initialize variables and set up objects.
	
//	This WebDriver created globally in BaseClass so we use it here as we extends base class here
	
	public PracticeFormPage(WebDriver driver) {
//		we use driver because we need to write locator here
		
		this.driver=driver;
//		PageFactory Selenium feature method for locators
		PageFactory.initElements(driver, this);
	}
	
//	Finding locator 
	@FindBy(xpath="//button[@data-target=\"#elements\"]")
	private WebElement elementsTab;
//	Here WebElement is the return type and elementsTab is the name given to this xpath
	
	@FindBy(xpath = "//button[@data-target=\"#alerts\"]")
	private WebElement alertsTab; 
	
	@FindBy(xpath = "//button[@data-target=\"#widget\"]")
	private WebElement widgetsTab;
	
	@FindBy(xpath="//button[@data-target=\"#interations\"]")
	private WebElement interactionsTab;
	
	public void clickOnElementsTab() {
		clickEle(elementsTab);
	}
	
	public void clickOnalertsTab() {
		clickEle(alertsTab);
	}
	
	public void clickOnwidgetsTab() {
		clickEle(widgetsTab);
	}
	
	public void clickOninteractionsTab() {
		clickEle(interactionsTab);
	}
}
