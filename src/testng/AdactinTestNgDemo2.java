package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdactinTestNgDemo2 {
@BeforeMethod
public void setUp() {
	System.out.println("Browser Started ");
	System.out.println("App Launched");
}
@AfterMethod
public void teardown() {
	System.out.println("Browser closed");
}
@Test(priority=3)
public void loginPage() {
	//Assert.assertTrue(false);
	System.out.println("Login successful");	
}
@Test(priority=-100)
public void registrationPage() {
	System.out.println("registration successful");	
}
@Test(priority=2,enabled=true)
public void forgotPasswordPage() {
	System.out.println("forgotPassword clicked");	
}
@Test(priority=4,dependsOnMethods="loginPage")
public void changePasswordPage() {
	System.out.println("changedPassword successful");	
}
}
