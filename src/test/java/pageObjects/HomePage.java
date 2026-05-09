package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	// constructor
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	// Locators
	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/a/i")
	WebElement myAccountBtn;
	
	@FindBy(linkText = "Register")
	WebElement registerPage;
	
	@FindBy(linkText = "Login")
	WebElement loginPage;
	
	// Action Methods
	public void clickAccountBtn() {
		myAccountBtn.click();
	}
	public void clickRegisterPage() {
		registerPage.click();
	}

	public void clickLoginPage() {
		loginPage.click();
	}
}
