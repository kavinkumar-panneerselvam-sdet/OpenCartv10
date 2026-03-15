package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) 
	{
		super(driver);		
	}

	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtpwd;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btnlogin;
	
	
	public void setEmail(String email) 
	{
		txtemail.sendKeys(email);
	}
	
	public void setPwd(String pwd) 
	{
		txtpwd.sendKeys(pwd);
	}
	
	public void clicklogin() 
	{
		btnlogin.click();
	}
	
	
	
	
	
	
	
	
}
