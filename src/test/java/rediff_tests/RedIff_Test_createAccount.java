package rediff_tests;

import org.testng.annotations.Test;
import rediff_pages.CreateAccount_page;
import static org.testng.Assert.assertTrue;
import org.testng.annotations.AfterTest;

public class RedIff_Test_createAccount extends rediff_Baseclass
{
  @Test
  public void createAccount() throws InterruptedException {
	  CreateAccount_page obj_create=new CreateAccount_page(driver);
	  
	  obj_create.createAc();
//page navigation verification	  
	  assertTrue(obj_create.navigationCreatePage().contains("https://register.rediff.com/register/register.php?FormName=user_details"),"navigation to create account failed");
	  System.out.println("navigation to create account passed");
	  
	  obj_create.fullname("Sanoop");
	  obj_create.RediffMailid("sanu");
	  obj_create.Choosepassword("ssdw428");
	  obj_create.Retypepassword("ssdw428");
	  obj_create.day("08");
	  obj_create.month("FEB");
	  obj_create.year("1990");
	  obj_create.gender_male();
	  obj_create.countryy("India");
	  obj_create.cityy("Agra");
	  obj_create.RecoveryMaill("temp@gmail.com");
	  obj_create.MobNoo("84684184");
	  obj_create.captchhaa("fwefw");
	  obj_create.submitBtnn();
  }
 
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
