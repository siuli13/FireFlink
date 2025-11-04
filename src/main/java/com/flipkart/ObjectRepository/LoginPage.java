package com.flipkart.ObjectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//SPAN[.='Login']")
	private WebElement login;

	public WebElement getlogin() {
		return login;
	}
	
	@FindBy(xpath = "(//input[@type='text'])[2]")
	private WebElement mobileNo;

	public WebElement getMobileNo() {
		return mobileNo;
	}
	
	@FindBy(xpath = "//button[text()='Request OTP']")
	private WebElement reqOtp;

	public WebElement getReqOtp() {
		return reqOtp;
	}
	
	
//	public void loginToCRM(String username, String password) throws InterruptedException {
//		mobileNo.click();
//		mobileNo.sendKeys(username);
//		reqOtp.click();
//		Thread.sleep(10000);
//	}
	
}