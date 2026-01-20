package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Simple {
	@DataProvider(name = "login")
	public Object[][] sender(){
		Object [][] obj = new Object[2][2];
		obj[0][0]="Admin";
		obj[0][1]="admin123";
		obj[1][0]="Ram";
		obj[1][1]="Ram123";
		return obj;
		
		
		
		
	}

	@Test(dataProvider = "login")
	public void reciver(String user,String pass) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/");
	driver.findElement(By.name("username")).sendKeys(user);
	driver.findElement(By.name("password")).sendKeys(pass);
	Thread.sleep(4000);
	driver.quit();
	}
}
