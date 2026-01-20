package testcase;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import BaseClass.DwsBaseClass;

public class Testcase extends DwsBaseClass {
	@Test
	public void tc() {
		String test_Data="Jwellery";
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
		searchField.sendKeys(test_Data);
		if (test_Data.equals(searchField.getAttribute("value"))) {
			System.out.println("Data is succesfully entered");
		}
		else {
			fail("defect found");
		}
	}

}
