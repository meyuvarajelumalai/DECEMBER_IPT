package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.SearchProductInterFcaeElements;

public class SearchProductPage extends Base_Class implements SearchProductInterFcaeElements{
	
	@FindBy(linkText = laptop_lintext)
	private WebElement laptop;
	
	public SearchProductPage() {
		PageFactory.initElements(driver, this);
	}

	public void searchProduct() {
		elementClick(laptop);
	}
}
