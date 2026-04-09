package qalabsautomationframework.testcase;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import qalabsautomationframework.utilities.ReadConfiguration;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseClass {
    
    public static WebDriver driver;

   ReadConfiguration r; 
   public String browser, url, username, password, salutation, firstName, lastName, phoneWork, phoneMobile, title,
   department, phoneFax, accountName, website, primaryAddress, primaryCity, primaryState, 
   primaryZip, primaryCountry, email, description, status, leadSource, statusDescription, 
   leadSourceDescription, opportunityAmt, referredBy;
   
    @BeforeClass
    public void setup() {
    	r = new ReadConfiguration();
    	browser = r.getBrowser();
    	url = r.getUrl();
    	username = r.getUsername();
    	password = r.getPassword();
    	salutation = r.getsalutation();
    	firstName = r.getfirstName();
    	lastName = r.getlastName();
    	phoneWork = r.getphoneWork();
    	phoneMobile = r.getphoneMobile();
    	title = r.gettitle();
    	department = r.getdepartment();
    	phoneFax = r.getphoneFax();
    	accountName = r.getaccountName();
    	website = r.getwebsite();
    	primaryAddress = r.getprimaryAddress();
    	primaryCity = r.getprimaryCity();
    	primaryState = r.getprimaryState();
    	primaryZip = r.getprimaryZip();
    	primaryCountry = r.getprimaryCountry();
    	email = r.getemail();
    	description = r.getdescription();
    	status = r.getstatus();
    	leadSource = r.getleadSource();
    	statusDescription = r.getstatusDescription();
    	leadSourceDescription = r.getleadSourceDescription();
    	opportunityAmt = r.getopportunityAmt();
    	referredBy = r.getreferredBy();
    	
        System.out.println("Browser Launched");
        switch (browser) {
        
        case "chrome" :
        	ChromeOptions options = new ChromeOptions();
        	options.setBinary("G:\\Google\\Chrome\\Application\\chrome.exe");
        	driver = new ChromeDriver(options);
        	driver.manage().window().maximize();
        	break;
        	
        case "msedge" :
        	driver = new EdgeDriver();
        	driver.manage().window().maximize();
        	break;
        case "firefox" :
        	driver = new FirefoxDriver();
        	driver.manage().window().maximize();
        	break;
        	
        default :
        	driver = null;
        }
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    	
    }
    @AfterClass
	void closed() {
		System.out.println("Browser closed");
		driver.quit();
	}
    
    public String captureScreenshot(String tname) throws IOException {
    	
    	TakesScreenshot tc = (TakesScreenshot) driver;
    	File f1 = tc.getScreenshotAs(OutputType.FILE);
    	String path = System.getProperty("user.dir") + "\\screenshot\\" + tname + ".png";
    	File f2 = new File(path);
    	FileUtils.copyFile(f1, f2);
    	
    	System.out.println("Screenshot saved at: " + path);
        return path;
    }
}
