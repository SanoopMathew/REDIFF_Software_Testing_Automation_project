package rediff_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignIn_page {
	WebDriver driver;
	public SignIn_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//*[text()='Sign in']") WebElement signin;
	@FindBy(xpath = "//input[@id='login1']") WebElement redID;
	@FindBy(xpath = "//input[@id='password']") WebElement redpass;
	@FindBy(xpath = "//button[@class='signin-btn']") WebElement logBtn;
	
	public void signIN()
	{
		signin.click();
	}	
	public void logInID(String logstr)
	{
		redID.sendKeys(logstr);
	}
	public void logInPass(String passstr)
	{
		redpass.sendKeys(passstr);
	}
	public void logInbtn()
	{
		logBtn.click();
	}

}
