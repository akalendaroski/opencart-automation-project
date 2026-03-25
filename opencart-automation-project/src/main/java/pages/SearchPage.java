package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage {
    private WebDriver driver;

    private By searchResults = By.cssSelector(".product-thumb");
    private By noResultsMessage = By.xpath("//p[contains(text(),'no product')]");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getSearchResultsCount() {
        List<WebElement> results = driver.findElements(searchResults);
        return results.size();
    }

    public boolean isNoResultsMessageDisplayed() {
        return !driver.findElements(noResultsMessage).isEmpty();
    }

    public void clickProductByIndex(int index) {
        driver.findElements(searchResults).get(index).click();
    }
}