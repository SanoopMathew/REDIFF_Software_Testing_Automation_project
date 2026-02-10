package rediff_tests;

import org.testng.annotations.Test;
import rediff_pages.SignIn_page;

import org.testng.annotations.AfterTest;

public class rediff_test_Signin extends rediff_Baseclass
{
  @Test
  public void signIn() {
	  SignIn_page obj_sign_in=new SignIn_page(driver);
	  
	  obj_sign_in.signIN();
	  obj_sign_in.logInID("sanoop");
	  obj_sign_in.logInPass("ddwe68");
	  obj_sign_in.logInbtn();
	  
  }
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
