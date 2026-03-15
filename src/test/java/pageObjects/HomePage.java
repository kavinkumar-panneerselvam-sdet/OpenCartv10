package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement lnkMyaccnt;
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement lnkLogin;
	
	
	
	
	public void ClickMyAccount() 
	{
		lnkMyaccnt.click();
	}
	
	
	public void ClickRegister() 
	{
		lnkRegister.click();
	}
	
	public void clickLogn() 
	{
		lnkLogin.click();
	}


	
	

}
