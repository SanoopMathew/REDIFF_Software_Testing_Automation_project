package rediff_pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateAccount_page {
	public WebDriver driver;
	public CreateAccount_page(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//*[text()='Create Account']") WebElement CreateAccount;
	@FindBy(xpath ="//input[@placeholder='Enter your full name']") WebElement FullName;
	@FindBy(xpath ="//input[@placeholder='Enter Rediffmail ID']") WebElement RediffMailid;
	@FindBy(xpath ="//input[@placeholder='Enter password']") WebElement Choosepassword;
	@FindBy(xpath ="//input[@placeholder='Retype password']") WebElement Retypepassword;
	@FindBy(xpath ="//select[@Class='day']") WebElement day;
	@FindBy(xpath ="//select[@Class='middle month']") WebElement month;
	@FindBy(xpath ="//select[@Class='year']") WebElement year;
	@FindBy(xpath ="(//input[@type='radio'])[1]") WebElement gender_male;
	@FindBy(xpath ="//select[@id='country']") WebElement country;
	@FindBy(xpath ="//select[@onchange='showothcity();fieldTrack(this);']") WebElement city;
	@FindBy(xpath ="//input[@type='email']") WebElement RecoveryMail;
	@FindBy(xpath ="//input[@id='mobno']") WebElement MobNo;
	@FindBy(xpath ="//input[@class='captcha']") WebElement captcha;
	@FindBy(xpath ="/html/body/div[2]/div[2]/form/div/div[20]/input") WebElement submitBtn;
	
	public void createAc()
	{
		CreateAccount.click();
	}
	public String navigationCreatePage()
	{
		return driver.getCurrentUrl();
	}
	public void fullname(String fname)
	{
		FullName.sendKeys(fname);
	}
	public void RediffMailid(String rid)
	{
		RediffMailid.sendKeys(rid);
	}
	public void Choosepassword(String chpswrd)
	{
		Choosepassword.sendKeys(chpswrd);
	}
	public void Retypepassword(String repswrd)
	{
		Retypepassword.sendKeys(repswrd);
	}
//DropDown	
	public void day(String dayy)
	{
		Select dayselect=new Select(day);
		dayselect.selectByVisibleText(dayy);	
	}
	public void month(String monthh)
	{
		Select monthselect=new Select(month);
		monthselect.selectByVisibleText(monthh);
	}
	public void year(String yr)
	{
		Select selectYear=new Select(year);
		selectYear.selectByVisibleText(yr);
	}
	public void gender_male()
	{
		gender_male.click();
	}
	public void countryy(String cntry)
	{
		Select selectcountry=new Select(country);
		selectcountry.selectByVisibleText(cntry);
	}
	public void cityy(String cty)
	{
		Select selectcity=new Select(city);
		selectcity.selectByVisibleText(cty);
	}
	public void RecoveryMaill(String recmail)
	{
		RecoveryMail.sendKeys(recmail);
	}
	public void MobNoo(String mono)
	{
		MobNo.sendKeys(mono);
	}
	public void captchhaa(String capt)
	{
		captcha.sendKeys(capt);
	}
	public void submitBtnn() throws InterruptedException
	{	
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");//scrolldown
		Thread.sleep(4000);
		submitBtn.click();
	}
	
	

}
