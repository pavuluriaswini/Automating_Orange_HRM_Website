package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobCategoriesPage {
    private WebDriver driver;

    private By addButton = By.xpath("//button[contains(@class,'oxd-button') and contains(.,'Add')]");
    private By nameField = By.xpath("//label[text()='Name']/following::input[1]");
    private By saveButton = By.xpath("//button[@type='submit' and contains(.,'Save')]");

    public JobCategoriesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addJobCategory(String categoryName) {
        driver.findElement(addButton).click();
        driver.findElement(nameField).sendKeys(categoryName);
        driver.findElement(saveButton).click();
    }

    public void deleteJobCategory(String categoryName) {
        By deleteButton = By.xpath("//div[contains(text(),'" + categoryName + "')]/ancestor::div[contains(@class,'oxd-table-row')]//button[contains(@class,'oxd-icon-button')]");
        driver.findElement(deleteButton).click();
        driver.findElement(By.xpath("//button[contains(.,'Yes, Delete')]")).click();
    }
}
