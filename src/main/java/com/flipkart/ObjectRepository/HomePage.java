package com.flipkart.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "q")
	private WebElement SearchBar;

	public WebElement getSearchBar() {
		return SearchBar;
	}

	@FindBy(xpath = "//button[@class='MJG8Up']")
	private WebElement SearchIcon;

	public WebElement getSearchIcon() {
		return SearchIcon;
	}
}
