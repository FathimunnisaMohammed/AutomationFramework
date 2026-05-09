package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	// Conductors
	public RegistrationPage(WebDriver driver){
		super(driver);
	}
	
	// Locators
	@FindBy(css = "#input-firstname")
	WebElement fName_locator;
	
	@FindBy(css = "#input-lastname")
	WebElement lName_locator;
	
	@FindBy(css = "#input-email")
	WebElement email_locator;
	
	@FindBy(css = "#input-telephone")
	WebElement telephone_locator;
	
	@FindBy(css = "#input-password")
	WebElement password_locator;
	
	@FindBy(css = "#input-confirm")
	WebElement confirm_locator;
	
	@FindBy(name = "newsletter")
	WebElement radio_locator;
	
	@FindBy(name = "agree")
	WebElement checkbox_locator;
	
	@FindBy(className = "btn-primary")
	WebElement continueBtn_locator;
	
	// Action Methods
	public void setFName(String fName) {
		fName_locator.sendKeys(fName);
	}
	
	public void setLName(String lName) {
		lName_locator.sendKeys(lName);
	}
	
	public void setEmail(String email) {
		email_locator.sendKeys(email);
	}
	
	public void setTelephone(String telephone) {
		telephone_locator.sendKeys(telephone);
	}
	
	public void setPassword(String password) {
		password_locator.sendKeys(password);
	}
	
	public void setConfirm(String password) {
		confirm_locator.sendKeys(password);
	}
	
	public void clickRadio() {
		radio_locator.click();
	}
	
	public void clickChecbox() {
		checkbox_locator.click();
	}
	
	public void clickContinue() {
		continueBtn_locator.click();
	}
}
