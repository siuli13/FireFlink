package com.flipkart.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductChildPage {
	WebDriver driver;

	public ProductChildPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//BUTTON[.='Add to cart']")
	private WebElement AddToCart;

	public WebElement getAddToCart() {
		return AddToCart;
	}
	
}

