package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Signup extends BasePage{

	public Signup(WebDriver driver) {
		super(driver);
	}
	
	public void clickSignup() {
		btnSignup.click();
	} 
	
	@FindBy(xpath="//button[normalize-space()='Sign up']")
	WebElement btnSignup;
	
	@FindBy(xpath="//input[@id='input_first_name']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='input_last_name']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='input_your_working_email']")
	WebElement txtWorkingEmail;
	
	@FindBy(xpath="//input[@id='input_password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='input_confirm_password']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath="//div[@class='text-nowrap']")
	WebElement clickSignup;
	
	public void setFirstname(String Firstname) {
		txtFirstName.sendKeys(Firstname);
	}
	
	public void setLastname(String Lastname) {
		txtLastName.sendKeys(Lastname);
	}
	
	public void setWorkingemail(String Workingemail) {
		txtWorkingEmail.sendKeys(Workingemail);
	}
	
	public void setPassword(String Password) {
		txtPassword.sendKeys(Password);
	}
	
	public void setConfirmpassword(String Cpassword) {
		txtConfirmPassword.sendKeys(Cpassword);
	}
	
	public void clickSign() {
		clickSignup.click();
	}

	

}

