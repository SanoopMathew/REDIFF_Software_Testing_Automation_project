package rediff_tests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class rediff_Baseclass {
	WebDriver driver;
  @BeforeClass
  @Parameters("Browser")
  public void setup(String br) {
//crossbrowser Test	  
	  switch(br.toLowerCase())
	  {
	  case "chrome" :driver=new ChromeDriver();break;
	  case "edge" :driver=new EdgeDriver();break;
	  default : System.out.println("invalid Browser"); return;
	  }
	  
	  driver.get("https://m.rediff.com/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
  }

}
