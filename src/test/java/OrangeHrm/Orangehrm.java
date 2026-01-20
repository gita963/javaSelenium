package OrangeHrm;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import BaseClass.OrangeHRmBaseClass;

public class Orangehrm extends OrangeHRmBaseClass {
	@Test
	public void tc_001() {
		
		if () {
			
		
		String dashboard = driver.findElement(By.xpath("//span[text()='Dashboard']")).getText();
		System.out.println("test case pass");
		}
		else {
			System.out.println("test  case fail");
		}
		
		
		
	}

}
