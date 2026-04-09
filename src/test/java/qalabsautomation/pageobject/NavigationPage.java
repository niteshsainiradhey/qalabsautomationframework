package qalabsautomation.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class NavigationPage {
    public WebDriver ldriver;

    public NavigationPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'CREATE')]")
    List<WebElement> createMenuElements;

    @FindBy(xpath = "//a[text()='Create Leads']")
    List<WebElement> createLeadsLinks;
    

    public void clickCreateMenu() {
        for (WebElement element : createMenuElements) {
            if (element.isDisplayed()) {
                element.click();
                break;
            }
        }
    }

    public void clickCreateLeads() {
        for (WebElement element : createLeadsLinks) {
            if (element.isDisplayed()) {
                element.click();
                break;
            }
        }
    }
}







//public class NavigationPage {
//	public WebDriver ldriver;
//	
//	public NavigationPage(WebDriver driver) {
//		ldriver = driver;
//	}
//	
//	//locators
//	By createMenu = By.xpath("//a[contains(text(),'CREATE')]");
//	By createLeadsLink = By.xpath("//a[text()='Create Leads']");
//	
//	//Methods
//	public void clickCreateMenu() {
//		List <WebElement> e1 = ldriver.findElements(createMenu);
//		
//		for(WebElement e2 : e1) {
//			if(e2.isDisplayed()) {
//				e2.click();
//				break;
//			}		
//		}
//	}
//	
//	public void clickCreateLeads() {
//		List<WebElement> s1 = ldriver.findElements(createLeadsLink);
//		
//		for(WebElement s2 : s1){
//			if(s2.isDisplayed()) {
//				s2.click();
//				break;
//			}
//		}
//	}
//
//}
