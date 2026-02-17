package testng;

import org.testng.Assert;
import org.testng.annotations.Test;



public class AdactinTestNgDemo {
@Test(priority=3)
public void loginPage() {
	System.out.println("Browser Started ");
	Assert.assertTrue(false);
	//Assert.assertTrue(false);
	System.out.println("App Launched");
	System.out.println("Login successful");	
	System.out.println("Browser closed");
}
@Test(priority=-100)
public void registrationPage() {
	System.out.println("Browser Started ");
	System.out.println("App Launched");
	System.out.println("registration successful");	
	System.out.println("Browser closed");
}
@Test(priority=2,enabled=false)
public void forgotPasswordPage() {
	System.out.println("Browser Started 3");
	System.out.println("App Launched");
	System.out.println("forgotPassword clicked");	
	System.out.println("Browser closed");
}
@Test(priority=4,dependsOnMethods="loginPage")
public void changePasswordPage() {
	System.out.println("Browser Started ");
	System.out.println("App Launched");
	System.out.println("changedPassword successful");	
	System.out.println("Browser closed");
}
}
