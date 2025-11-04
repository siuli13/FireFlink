package com.flipkart.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//DIV[@class='KzDlHZ' and text()='Apple iPhone 15 (Black, 128 GB)']")
	private WebElement Product;

	public WebElement getProduct() {
		return Product;
	}

}


