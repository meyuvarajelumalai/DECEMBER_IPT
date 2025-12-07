package com.pageobjectmanager;

import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchProductPage;
import com.utlity.FileReaderManager;

public class PageObjectManager {
	
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private static PageObjectManager pageObjectManager;
	private SearchProductPage searchProduct;

	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}
	public SearchProductPage getSearchProduct() {
		if (searchProduct == null) {
			searchProduct = new SearchProductPage();
		}
		return searchProduct;
	}

	
}
