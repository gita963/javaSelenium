package Assertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SoftAssert {
	@Test
	public void main2() {
		String excepted_url="https://www.myntra.com/";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(excepted_url,driver.getCurrentUrl(),"I am in my targeted page");
		System.out.println("I am not in my targeted page  ");
		
		
	}

}
