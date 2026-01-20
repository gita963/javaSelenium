package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;


public class TestCase1 extends BaseClass{
	
	     @Test(priority = 0)
		public void openApplication()
		{
		preCondition();
		}
	     @Test(priority = 1,dependsOnMethods = "openApplication")
		public void verifying()
		{
			verify();
		}
	     @Test(priority = 2,dependsOnMethods ="verifying")
	     public void logIN()
	     {
	    	 login();
	     }
	     @Test(priority = 3,dependsOnMethods = "logIN")
	     public void add25GiftCart()
	     {

		Actions act = new Actions(driver);
		
	    WebElement ele = driver.findElement(By.xpath("(//div[@class='picture'])[4]"));
		act.scrollToElement(ele).perform();
		driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']")).click();
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Mangesh");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("mangesh@gmail.com");
		driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Gitanjali");
		driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("gitanjlivanve@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Happy Birthday..!!");
		WebElement qty = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		qty.clear();
		qty.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
	     }
	     @Test(priority = 4,dependsOnMethods = "add25GiftCart")
	     public void logoOut() {
	    	logout();
	     }
	     @Test(priority = 5,dependsOnMethods = "logoOut")
	     public void closeTheBrowser()
	     {
	    	 postCondition();
	     }
	
		
		
		
	
}