package qalabsautomationframework.testcase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class testng1 {
	
	WebDriver driver;
	
	@BeforeClass
	void browserLaunch() {
		System.out.println("Browser launched");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.suiteondemand.com/");
	}
		@Test(priority = 0)
		void Login() {
			driver.findElement(By.id("user_name")).sendKeys("will");
			driver.findElement(By.id("username_password")).sendKeys("will");
			driver.findElement(By.id("bigbutton")).click();
		}
	
		@Test(priority = 1)
		void CreateLead() {
			driver.findElement(By.linkText("CREATE")).click();
			driver.findElement(By.linkText("Create Accounts")).click();
		}
		
		@Test(priority = 2)
		void Overview() throws InterruptedException {
			driver.findElement(By.id("name")).sendKeys("Saif");
			driver.findElement(By.id("phone_office")).sendKeys("8546625679");
			driver.findElement(By.id("website")).sendKeys("http://demosuitedemand.com");
			driver.findElement(By.id("phone_fax")).sendKeys("73649");
			driver.findElement(By.id("Accounts0emailAddress0")).sendKeys("sk34@gmail.com");
			driver.findElement(By.id("billing_address_street")).sendKeys("Noida");
			driver.findElement(By.id("billing_address_city")).sendKeys("Noida");
			driver.findElement(By.id("billing_address_state")).sendKeys("Noida");
			driver.findElement(By.id("billing_address_postalcode")).sendKeys("Noida");
			driver.findElement(By.id("billing_address_country")).sendKeys("India");
			driver.findElement(By.id("shipping_checkbox")).click();
			driver.findElement(By.id("description")).sendKeys("NA");
			driver.findElement(By.id("assigned_user_name")).sendKeys("Will Westin");
			
			Thread.sleep(3000);
			WebElement e1 = driver.findElement(By.id("account_type"));
			Select s = new Select(e1);
			s.selectByVisibleText("Analyst");
			
			WebElement e2 = driver.findElement(By.id("industry"));
			Select s1 = new Select(e2);
			s1.selectByVisibleText("Engineering");
			
			driver.findElement(By.id("annual_revenue")).sendKeys("130000");
			driver.findElement(By.id("employees")).sendKeys("130000");
			driver.findElement(By.id("parent_name")).sendKeys("lspd");
			driver.findElement(By.id("campaign_name")).sendKeys("testing");
			
			Thread.sleep(3000);
			WebElement l2 = driver.findElement(By.id("SAVE"));
			Actions act = new Actions(driver);
			act.click(l2).build().perform();
		}
		
		@AfterClass
		void closed() {
			System.out.println("Browser closed");
			driver.quit();
		}
		
}
