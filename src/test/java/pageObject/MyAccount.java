package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends Basepage{
	
	public MyAccount(WebDriver driver) {
		super(driver);
	}
	
	//Locatores
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement MyAccount;
	@FindBy(linkText="Logout")
	WebElement Logout;
	
	
   public boolean isMyAccountExist() {
	   try {
	   return MyAccount.isDisplayed();
	   
   }
	   catch(Exception e) {
		   return false;
	   }
   }
	public void Logout() {
		Logout.click();
}}
