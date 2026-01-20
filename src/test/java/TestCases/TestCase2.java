package TestCases;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestCase2 extends BaseClass{
	@Test
	public void openApplication() {
		preCondition();
		
	}
	@Test
	public void veriFing() {
		verify();
	}
	@Test
	public void logIn() {
		login();
	}
	@Test
	public void scroll() {
	WebElement ele = driver.findElement(By.className("google-plus"));
	Actions act=new Actions(driver);
	act.scrollToElement(ele).perform();
	driver.findElement(by.)
	
	}
	
	

}
