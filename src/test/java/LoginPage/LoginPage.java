package LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	@FindBy(id="name")
	WebElement namefield;
	
	@FindBy(id="email")
	WebElement emailfield;
	
	@FindBy(id="phone")
	WebElement phonefield;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String name,String email,String phone)
	{
		namefield.sendKeys(name);
		emailfield.sendKeys(email);
		phonefield.sendKeys(phone);		
	}
	
	public String getNameValue()
	{
		return  namefield.getAttribute("value");
	}
	
	public String getEmailValue() {
	    return emailfield.getAttribute("value");
	}

	public String getPhoneValue() {
	    return phonefield.getAttribute("value");
	}
}
