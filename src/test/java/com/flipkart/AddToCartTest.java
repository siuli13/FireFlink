package com.flipkart;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.flipkart.BaseClassUtility.BaseClass;
import com.flipkart.Generic.FileUtility.ExcelFileUtility;
import com.flipkart.Generic.webDriverUtility.WebDriverUtility;
import com.flipkart.ObjectRepository.HomePage;
import com.flipkart.ObjectRepository.ProductChildPage;
import com.flipkart.ObjectRepository.ProductPage;

public class AddToCartTest extends BaseClass{
	
	HomePage hp = new HomePage(driver);
	ExcelFileUtility eUtil = new ExcelFileUtility();

	WebDriverUtility wUtil = new WebDriverUtility();
	
	@Test
	public void addToCartTest() throws EncryptedDocumentException, IOException {
		
		String prodName = eUtil.toReadDataFromExcelFile("Product", 1, 0);
		hp.getSearchBar().sendKeys(prodName);
		hp.getSearchIcon().click();
		
		ProductPage pp = new ProductPage(driver);

		
		String parentID = driver.getWindowHandle();
		pp.getProduct().click();
		

		wUtil.switchToChildWindow(driver);;
		ProductChildPage pcp = new ProductChildPage(driver);
		wUtil.toScrollWindow(driver, pcp.getAddToCart());
		pcp.getAddToCart().click();
		
		
		
		
		
		
	}
}

