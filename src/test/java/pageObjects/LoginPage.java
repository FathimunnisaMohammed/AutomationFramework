package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	// Constructors
	
	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	// Locators
	@FindBy(id = "input-email")
	WebElement email_locator;
	
	@FindBy(id = "input-password")
	WebElement password_locator;
	
	@FindBy(className = "btn-primary")
	WebElement loginBtn_locator;
	
	// Action Methods
	public void setLoginEmail(String email) {
		email_locator.sendKeys(email);
	}
	
	public void setLoginPassword(String password) {
		loginBtn_locator.sendKeys(password);
	}
	
	public void LoginBtn() {
		loginBtn_locator.click();
	}
}
