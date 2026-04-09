package qalabsautomation.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
   public WebDriver ldriver;
   
   public LoginPage(WebDriver rdriver) {
       ldriver = rdriver;
       PageFactory.initElements(rdriver, this);
   }

    @FindBy(id = "user_name") WebElement username;

    @FindBy(id = "username_password") WebElement password;

    @FindBy(id = "bigbutton") WebElement loginBtn;
    
    public void setLoginInfo(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }
}







//public class LoginPage {
//public WebDriver ldriver;
//
//public LoginPage(WebDriver driver) {
//	ldriver = driver;
//}
////locator
//By username = By.id("user_name");
//By password = By.id("username_password");
//By loginBtn = By.id("bigbutton");
//
////methods
//public void setLoginInfo(String user, String pass) {
//	ldriver.findElement(username).sendKeys(user);
//	ldriver.findElement(password).sendKeys(pass);
//	ldriver.findElement(loginBtn).click();
//}
//}
