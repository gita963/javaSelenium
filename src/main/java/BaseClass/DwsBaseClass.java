package BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsBaseClass {
	public static WebDriver driver=null;
	public static String browser="chrome";
	
	@BeforeClass
	public static void preCondition()
	{
		
		if (browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
		}
		else if (browser.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
			
		}
		else if (browser.equalsIgnoreCase("Safari")) {
			driver=new SafariDriver();
		}
		else if (browser.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("InternetExplore")) {
			driver=new InternetExplorerDriver();
			
		}
		
		//open the Browser
		driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//Enter into website
		driver.get("https://demowebshop.tricentis.com/");
	}
		
//	public static void verify() {
//	
//	
//		//   verify the page by using 
//		String expected_Url="https://demowebshop.tricentis.com/";
//		if (driver.getCurrentUrl().equals(expected_Url)) {
//			System.out.println("we are in Current page and Test case pass");
//			
//		}
//		else {
//			System.out.println("We are not Current page and Test case fail");
//		}
//	}
		
	@BeforeMethod	
	public static void login(){
		//click on login link
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("gitanjalivanve@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Gita@1999");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	}
	@AfterMethod
	public static void logout() {
		driver.findElement(By.className("ico-logout")).click();
	}
	@AfterClass
	public static void postCondition() {
		//close the browse
		driver.quit();
	}
	


	 

}
