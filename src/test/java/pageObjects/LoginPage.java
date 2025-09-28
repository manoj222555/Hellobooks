package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input_your_working_email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@id='input_password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//div[@class='text-nowrap']")
	WebElement btnSignin;
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void clickLogin() {
		btnSignin.click();
	}

	

}
