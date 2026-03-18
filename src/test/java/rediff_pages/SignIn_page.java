package rediff_pages;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
	@FindBy(xpath = "//*[text()='Back to Login']") WebElement Backtolog;
	
	public void signIN()
	{
		signin.click();
	}	
//Data Driven By Excel
	public void logIn() throws IOException, InterruptedException 
	{
		FileInputStream ob= new FileInputStream("D:\\LR\\WrksTestng//DataDriven.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(ob);
		XSSFSheet sh= wb.getSheet("Sheet1");
		int rowcount=sh.getLastRowNum();
		for(int i=1;i<=rowcount;i++)
		{
			String usrname=sh.getRow(i).getCell(0).getStringCellValue();
			String pasword=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("User: "+usrname);
			System.out.println("password: "+pasword);
			redID.clear();
			redID.sendKeys(usrname);
			redpass.clear();
			redpass.sendKeys(pasword);
			logBtn.click();
			Thread.sleep(2000);
			String act=driver.getTitle();
			String exp="Rediffmail Login";
			System.out.println(act);
			if(act.equals(exp))
			{
			driver.navigate().back();
			}	
		}
		wb.close();
	}

}

