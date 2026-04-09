package qalabsautomationframework.testcase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class testng {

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
			List <WebElement> e1 = driver.findElements(By.xpath("//a[contains(text(),'CREATE')]"));
			
			for(WebElement e2 : e1) {
				if(e2.isDisplayed()) {
					e2.click();
					break;
				}		
			}
			
			List<WebElement> s1 = driver.findElements(By.xpath("//a[text()='Create Leads']"));
			
			for(WebElement s2 : s1){
				if(s2.isDisplayed()) {
					s2.click();
					break;
				}
			}
		}
		
		@Test(priority = 2)
		void Overview() throws InterruptedException {
			Thread.sleep(3000);
			WebElement t1 = driver.findElement(By.id("salutation"));
			Select se = new Select(t1);
			se.selectByVisibleText("Mr.");
			
			driver.findElement(By.id("first_name")).sendKeys("Saif");
			driver.findElement(By.id("last_name")).sendKeys("Khan");
			driver.findElement(By.id("phone_work")).sendKeys("8652945662");
			driver.findElement(By.id("title")).sendKeys("SDE");
			driver.findElement(By.id("phone_mobile")).sendKeys("8652945452");
			driver.findElement(By.id("department")).sendKeys("IT");
			driver.findElement(By.id("phone_fax")).sendKeys("616645");
			driver.findElement(By.id("EditView_account_name")).sendKeys("AC534");
			driver.findElement(By.id("website")).sendKeys("http://demosuitedemand.com");
			driver.findElement(By.id("primary_address_street")).sendKeys("Noida");
			
			driver.findElement(By.id("primary_address_city")).sendKeys("Delhi");
			
			driver.findElement(By.id("primary_address_state")).sendKeys("Delhi");
			
			driver.findElement(By.id("primary_address_postalcode")).sendKeys("256473");
			
			driver.findElement(By.id("primary_address_country")).sendKeys("India");
			
			driver.findElement(By.id("alt_checkbox")).click();
			driver.findElement(By.id("Leads0emailAddress0")).sendKeys("sk6789@gmail.com");
			driver.findElement(By.id("description")).sendKeys("NA");
		}
		
		@Test(priority = 3)
		void Information() throws InterruptedException {
			WebElement w = driver.findElement(By.id("status"));
			Select s = new Select(w);
			s.selectByVisibleText("New");
			
			WebElement lead = driver.findElement(By.id("lead_source"));
			Select l1 = new Select(lead);
			l1.selectByVisibleText("Direct Mail");
			
			driver.findElement(By.id("status_description")).sendKeys("NA");
			driver.findElement(By.id("lead_source_description")).sendKeys("NA");
			driver.findElement(By.id("lead_source_description")).sendKeys("NA");
			driver.findElement(By.id("opportunity_amount")).sendKeys("3545");
			driver.findElement(By.id("refered_by")).sendKeys("SK");
			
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
