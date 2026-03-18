package rediff_tests;

import org.testng.annotations.Test;
import rediff_pages.SignIn_page;

import java.io.IOException;

import org.testng.annotations.AfterTest;

public class rediff_test_Signin extends rediff_Baseclass
{
  @Test
  public void signIn() throws InterruptedException, IOException {
	  SignIn_page obj_sign_in=new SignIn_page(driver);
	  
	  obj_sign_in.signIN();
	  obj_sign_in.logIn();
	  
  }
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
