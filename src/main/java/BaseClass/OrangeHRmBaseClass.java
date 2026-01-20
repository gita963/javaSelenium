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

public class OrangeHRmBaseClass {

	public static WebDriver driver=null;
	public static String browser="chrome";
	@BeforeClass
	public static void preCondition() {
		if (browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
		}
		else if  (browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			
		}
		else if (browser.equalsIgnoreCase("safari")) {
			driver=new SafariDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("internetexplore")) {
			driver=new InternetExplorerDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/");
	}
	@BeforeMethod
	public static void login() {
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.id("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@AfterMethod
	public static void logOut() {
		driver.findElement(By.xpath("//p[text()='manda user']")).click();
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		
	}
	@AfterClass
	public static void postCondition() {
		driver.close();
	}
}
