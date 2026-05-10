package Automation_Scripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scripts_1 {
	
    public static void main(String[] args) {

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.findElement(By.id("name")).sendKeys("Priyanka");
	
	//scroll down the page to see the full page
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,1400)");
	
	/*driver.findElement(By.id("email")).sendKeys("Priya@gmail.com");
	driver.findElement(By.id("phone")).sendKeys("987654321");
	driver.findElement(By.id("textarea")).sendKeys("Bidar");
	driver.findElement(By.xpath("//label[contains(text(),'Female')]")).click();
	driver.findElement(By.id("monday")).click();
	driver.findElement(By.id("thursday")).click();
	driver.findElement(By.id("country")).click();
	driver.findElement(By.xpath("//option[contains(text(),'Germany')]")).click();
	driver.findElement(By.xpath("//option[contains(text(),'Yellow')]")).click();
	JavascriptExecutor js1=(JavascriptExecutor) driver;
	js1.executeScript("window.scrollBy(0,500)");
	driver.findElement(By.xpath("//option[contains(text(),'Zebra')]")).click();
	
	//date Picker1
	// open calendar
	driver.findElement(By.id("datepicker")).click();
	
	String targetmonth="May";
	String targetyear="2025";
	String targetday="10";
	
	while(true)
	{
		String currentMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		String currentYear = driver.findElement(By.className("ui-datepicker-year")).getText();
		
		if(currentMonth.equals(targetmonth)&& currentYear.equals(targetyear)) {
			break;	
		}
		
		driver.findElement(By.xpath("//a[@title='Prev']")).click();		
	}
	
	//Select date
	driver.findElement(By.xpath("//a[text()='" +targetday+ "']")).click();
	
	//DatePicker 2
	driver.findElement(By.id("txtDate")).click();

	// Month dropdown
	Select month = new Select(driver.findElement(By.className("ui-datepicker-month")));
	month.selectByVisibleText("Jan");

	// Year dropdown
	Select year = new Select(driver.findElement(By.className("ui-datepicker-year")));
	year.selectByVisibleText("2026");

	// Select date
	driver.findElement(By.xpath("//a[text()='28']")).click();*/
    
    
    //Date Picker3
    /*WebElement date=driver.findElement(By.id("start-date"));
    date.sendKeys("28/01/2025");
    
    WebElement date1=driver.findElement(By.id("end-date"));
    date1.sendKeys("28/01/2026");
    
   driver.findElement(By.className("submit-btn")).click();*/
   
   // SINGLE FILE UPLOAD
	/*WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));  
	WebElement Upload=wait.until(ExpectedConditions.presenceOfElementLocated(By.id("singleFileInput")));
	Upload.sendKeys("C:\\Users\\user\\Downloads\\document.pdf");
	
	//MULTIPLE FILE UPLOAD
	WebDriverWait wait1= new WebDriverWait(driver,Duration.ofSeconds(10));
	WebElement Upload1=driver.findElement(By.id("multipleFilesInput"));
	Upload1.sendKeys("C:\\Users\\user\\Downloads\\document.pdf");
	Upload1.sendKeys("C:\\Users\\user\\Downloads\\Priyanka_Resume.pdf");*/
	
	//Static Web Table
	//1. Get Row & Column Count
	/*List<WebElement> rows=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr"));
	List<WebElement> cols=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th"));
	
	System.out.println("Total rows:"+(rows.size()-1));
	System.out.println("Total columns:"+cols.size());*/
	
	//2.Print Entire Table
	/*List<WebElement> row=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
	
	for(int i=2;i<=row.size();i++)
	{
		for(int j=1;j<=4;j++)
		{
			String data=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/td["+j+"]")).getText();
		    System.out.print(data+" | ");
		}
		System.out.println();  
	}*/
	
	//3.Get Price of "Master In Java"
	
	/*List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
	
	for(int i=2;i<=rows.size();i++)
	{
		String Book=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/td[1]")).getText();
		
		if(Book.equals("Master In Java"))
		{
		String price = driver.findElement(
	            By.xpath("//table[@name='BookTable']//tr[" + i + "]/td[4]")
	        ).getText();
		System.out.println("Price: " + price);
		} 
    }*/
	
	//4. . Count Books by "Mukesh"
	int count=0;
	List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
	
	for(int i=2;i<=rows.size();i++)
	{
		String Author=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/td[2]")).getText();
		
		if(Author.equals("Mukesh"))
		{
			count++;
		}
		
	}
	System.out.println("Books by Mukesh:"+ count);
	
	
}
}
