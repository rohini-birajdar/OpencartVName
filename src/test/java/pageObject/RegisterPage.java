package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage  extends Basepage {
	
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	//Locators
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement FirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement Email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement Telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement Password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement CPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement Agree;
	
	@FindBy(xpath="//input[@class='btn btn-primary']")
	WebElement Continue;
	
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement MsgConfirmation;
	
	//Actions
	
	public void initialname(String fname) {
		FirstName.sendKeys(fname);
	}
	public void Lastname(String Lname) {
		lastName.sendKeys(Lname);
	}
	
	public void Emailid(String Emails) {
		Email.sendKeys(Emails);
	}
	
	public void Tlephone(String tel) {
		Telephone.sendKeys(tel);
	}
	
	public void Pass(String pass) {
		Password.sendKeys(pass);
	}
	
	public void Cpassword(String pass) {
		CPassword.sendKeys(pass);
	}
	
	public void Agreeg1() {
		Agree.click();
	}
	
	public void Conti() {
		Continue.click();
	}
	
	public String getConfirmMasg() {
		try {
			return(MsgConfirmation.getText());
		}catch(Exception e) {
			return (e.getMessage());
		}
	}
	

}
