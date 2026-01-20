package Assertion;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assi1 {
	@Test
	public void main1() {
		String excepted_url="https://opensource-demo.orangehrmlive.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector(".oxd-form-actions.orangehrm-login-action")).click();
		assertTrue(driver.getCurrentUrl(), excepted_url)
		System.out.println("login is successfully");
		
		
		
	}

}
