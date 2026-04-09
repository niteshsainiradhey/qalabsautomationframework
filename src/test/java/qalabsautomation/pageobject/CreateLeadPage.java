package qalabsautomation.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateLeadPage {
    public WebDriver ldriver;

    public CreateLeadPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }
    
    @FindBy(id = "salutation") WebElement salutation;
    @FindBy(id = "first_name") WebElement firstName;
    @FindBy(id = "last_name") WebElement lastName;
    @FindBy(id = "phone_work") WebElement phoneWork;
    @FindBy(id = "title") WebElement title;
    @FindBy(id = "phone_mobile") WebElement phoneMobile;
    @FindBy(id = "department") WebElement department;
    @FindBy(id = "phone_fax") WebElement phoneFax;
    @FindBy(id = "EditView_account_name") WebElement accountName;
    @FindBy(id = "website") WebElement website;
    @FindBy(id = "primary_address_street") WebElement primaryAddress;
    @FindBy(id = "primary_address_city") WebElement primaryCity;
    @FindBy(id = "primary_address_state") WebElement primaryState;
    @FindBy(id = "primary_address_postalcode") WebElement primaryZip;
    @FindBy(id = "primary_address_country") WebElement primaryCountry;
    @FindBy(id = "alt_checkbox") WebElement copyAddressCheck;
    @FindBy(id = "Leads0emailAddress0") WebElement email;
    @FindBy(id = "description") WebElement description;
    @FindBy(id = "status") WebElement status;
    @FindBy(id = "lead_source") WebElement leadSource;
    @FindBy(id = "status_description") WebElement statusDescription;
    @FindBy(id = "lead_source_description") WebElement leadSourceDescription;
    @FindBy(id = "opportunity_amount") WebElement opportunityAmt;
    @FindBy(id = "refered_by") WebElement referredBy;
    @FindBy(id = "SAVE") WebElement saveBtn;


    public void setSalutation(String text) {
        Select s = new Select(salutation);
        s.selectByVisibleText(text);
    }

    public void setFullName(String fname, String lname) {
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
    }

    public void setContactInfo(String work, String mobile, String jobTitle) {
        phoneWork.sendKeys(work);
        phoneMobile.sendKeys(mobile);
        title.sendKeys(jobTitle);
    }

    public void setCompanyInfo(String dept, String fax, String accName, String web) {
        department.sendKeys(dept);
        phoneFax.sendKeys(fax);
        accountName.sendKeys(accName);
        website.sendKeys(web);
    }

    public void setAddress(String street, String city, String state, String zip, String country, String mail, String desc) {
        primaryAddress.sendKeys(street);
        primaryCity.sendKeys(city);
        primaryState.sendKeys(state);
        primaryZip.sendKeys(zip);
        primaryCountry.sendKeys(country);
        copyAddressCheck.click();
        email.sendKeys(mail);
        description.sendKeys(desc);
    }

    public void setLeadStatus(String stat, String source, String sDesc, String lsDesc, String amt, String ref) {
        new Select(status).selectByVisibleText(stat);
        new Select(leadSource).selectByVisibleText(source);
        statusDescription.sendKeys(sDesc);
        leadSourceDescription.sendKeys(lsDesc);
        opportunityAmt.sendKeys(amt);
        referredBy.sendKeys(ref);
    }

    public void clickSave() {
        Actions act = new Actions(ldriver);
        act.click(saveBtn).build().perform();
    }
}













//public class CreateLeadPage {
//    public WebDriver ldriver;
//
//    public CreateLeadPage(WebDriver driver) {
//        ldriver = driver;
//    }
//
//    //locators
//    By salutation = By.id("salutation");
//    By firstName = By.id("first_name");
//    By lastName = By.id("last_name");
//    By phoneWork = By.id("phone_work");
//    By title = By.id("title");
//    By phoneMobile = By.id("phone_mobile");
//    By department = By.id("department");
//    By phoneFax = By.id("phone_fax");
//    By accountName = By.id("EditView_account_name");
//    By website = By.id("website");
//    By primaryAddress = By.id("primary_address_street");
//    By primaryCity = By.id("primary_address_city");
//    By primaryState = By.id("primary_address_state");
//    By primaryZip = By.id("primary_address_postalcode");
//    By primaryCountry = By.id("primary_address_country");
//    By copyAddressCheck = By.id("alt_checkbox");
//    By email = By.id("Leads0emailAddress0");
//    By description = By.id("description");
//    By status = By.id("status");
//    By leadSource = By.id("lead_source");
//    By StatusDescription = By.id("status_description");
//    By LeadSourceDescription = By.id("lead_source_description");
//    By opportunityAmt = By.id("opportunity_amount");
//    By referredBy = By.id("refered_by");
//    By saveBtn = By.id("SAVE");
//
//    // //methods
//    public void setSalutation(String text) {
//        Select s = new Select(ldriver.findElement(salutation));
//        s.selectByVisibleText(text);
//    }
//
//    public void setFullName(String fname, String lname) {
//        ldriver.findElement(firstName).sendKeys(fname);
//        ldriver.findElement(lastName).sendKeys(lname);
//    }
//
//    public void setContactInfo(String work, String mobile, String jobTitle) {
//        ldriver.findElement(phoneWork).sendKeys(work);
//        ldriver.findElement(phoneMobile).sendKeys(mobile);
//        ldriver.findElement(title).sendKeys(jobTitle);
//    }
//
//    public void setCompanyInfo(String dept, String fax, String accName, String web) {
//        ldriver.findElement(department).sendKeys(dept);
//        ldriver.findElement(phoneFax).sendKeys(fax);
//        ldriver.findElement(accountName).sendKeys(accName);
//        ldriver.findElement(website).sendKeys(web);
//    }
//
//    public void setAddress(String street, String city, String state, String zip, String country, String mail, String Description) {
//        ldriver.findElement(primaryAddress).sendKeys(street);
//        ldriver.findElement(primaryCity).sendKeys(city);
//        ldriver.findElement(primaryState).sendKeys(state);
//        ldriver.findElement(primaryZip).sendKeys(zip);
//        ldriver.findElement(primaryCountry).sendKeys(country);
//        ldriver.findElement(copyAddressCheck).click();
//        ldriver.findElement(email).sendKeys(mail);
//        ldriver.findElement(description).sendKeys(Description);
//    }
//
//    public void setLeadStatus(String stat, String source, String SDescription, String LSDescription, String amt, String ref) {
//        new Select(ldriver.findElement(status)).selectByVisibleText(stat);
//        new Select(ldriver.findElement(leadSource)).selectByVisibleText(source);
//        ldriver.findElement(StatusDescription).sendKeys(SDescription);
//        ldriver.findElement(LeadSourceDescription).sendKeys(LSDescription);
//        ldriver.findElement(opportunityAmt).sendKeys(amt);
//        ldriver.findElement(referredBy).sendKeys(ref);
//    }
//
//    public void clickSave() {
//        WebElement btn = ldriver.findElement(saveBtn);
//        Actions act = new Actions(ldriver);
//        act.click(btn).build().perform();
//    }
//}

