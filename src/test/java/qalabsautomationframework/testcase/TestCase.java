package qalabsautomationframework.testcase;

import org.testng.annotations.Test;
import qalabsautomation.pageobject.LoginPage;
import qalabsautomation.pageobject.NavigationPage;
import qalabsautomation.pageobject.CreateLeadPage;

public class TestCase extends BaseClass {

    @Test(priority = 1)
    public void loginTest() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        lp.setLoginInfo(username, password);
        System.out.println("Login successful");
    }
     @Test(priority = 2, dependsOnMethods = "loginTest")
     public void navigationTest() {
        NavigationPage np = new NavigationPage(driver);
        np.clickCreateMenu();
        np.clickCreateLeads();
        System.out.println("Navigated to Create Leads page");
     }
      
     @Test(priority = 3, dependsOnMethods = "navigationTest")
     void createLeadTest() throws InterruptedException {
        Thread.sleep(3000);
        CreateLeadPage clp = new CreateLeadPage(driver);
        clp.setSalutation(salutation);
        clp.setFullName(firstName, lastName);
        clp.setContactInfo(phoneWork, phoneMobile, title);
        
        clp.setCompanyInfo(department, phoneFax, accountName, website);
        
        clp.setAddress(primaryAddress, primaryCity, primaryState, primaryZip, primaryCountry, email, description);
        
        clp.setLeadStatus(status, leadSource, statusDescription, leadSourceDescription, opportunityAmt, referredBy);
        
        clp.clickSave();
        System.out.println("Lead created successfully!");
    }
}