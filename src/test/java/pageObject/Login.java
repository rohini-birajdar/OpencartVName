package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends Basepage{
	
	//constructor
	
	   public Login(WebDriver driver){
		 super(driver); 
	  }
	  
	  
	  
	  //Locators
	  @FindBy(xpath="//input[@name='email']")
	  WebElement email;
	  
	  @FindBy(xpath="//input[@name='password']")
	  WebElement password;
	  
	  @FindBy(xpath="//input[@class='btn btn-primary']")
	  WebElement button;
	  
	  
	  //Actions
	  
	  public void Emailid(String emailid) {
		  email.sendKeys(emailid);
	  }
	  public void Password(String pass) {
		  password.sendKeys(pass);
	  }
	  public void Loginemail() {
		  button.click();
	  }
	  

}
