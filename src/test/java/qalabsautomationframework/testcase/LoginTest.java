package qalabsautomationframework.testcase;

public class LoginTest
{
	void browserOpen(String browser)
	{
		System.out.println(browser);
	}
	void urlHit(String url)
	{
		System.out.println(url);
	}
	void enterUsername(String username)
	{
		System.out.println(username);
	}
	void enterPassword(String password)
	{
		System.out.println(password);
	}
	void clickonLogin()
	{
		System.out.println("click on login button");
	}
	
	public static void main(String[] args) 
	{
		LoginTest a1=new LoginTest();
		a1.browserOpen("msedge");
		a1.urlHit("https://www.fb.com");
		a1.enterUsername("ravi");
		a1.enterPassword("123332dfff");
		a1.clickonLogin();
		
	}
	
}


