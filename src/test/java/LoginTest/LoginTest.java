package LoginTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import LoginPage.LoginPage;

public class LoginTest extends BaseTest {
	
	//Valid Username and Password
	@Test(priority = 1)
	public void validloginTest()
	{
		LoginPage lp=new LoginPage(driver);
		lp.login("Priyanka","priya@gmail.com", "9019773805");
		
		String name=lp.getNameValue();
		 System.out.println(name);
	}
	
	
	
}
