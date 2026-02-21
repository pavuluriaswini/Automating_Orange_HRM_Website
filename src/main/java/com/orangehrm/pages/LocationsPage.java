package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LocationsPage {
    private WebDriver driver;

    private By addButton = By.xpath("//button[contains(@class,'oxd-button') and contains(.,'Add')]");
    private By nameField = By.xpath("//label[text()='Name']/following::input[1]");
    private By cityField = By.xpath("//label[normalize-space()='City']/following::input[1]");
    private By stateField = By.xpath("//label[normalize-space()='State/Province']/following::input[1]");
    private By zipField = By.xpath("//label[normalize-space()='Zip/Postal Code']/following::input[1]");
    private By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'oxd-select-wrapper')]");
    private By phoneField = By.xpath("//label[normalize-space()='Phone']/following::input[1]");
    private By addressField = By.xpath("//label[normalize-space()='Address']/following::textarea[1]");
    private By saveButton = By.xpath("//button[@type='submit' and contains(.,'Save')]");

    public LocationsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addLocation(String name, String city, String state, String zip, String country, String phone, String address) {
        driver.findElement(addButton).click();
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(zipField).sendKeys(zip);
        driver.findElement(countryDropdown).click();
        driver.findElement(By.xpath("//span[normalize-space()='" + country + "']")).click();
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(saveButton).click();
    }

    public void deleteLocation(String name) {
        By deleteButton = By.xpath("//div[contains(.,'" + name + "')]/ancestor::div[contains(@class,'oxd-table-row')]//button[contains(@class,'oxd-icon-button')]");
        driver.findElement(deleteButton).click();
        driver.findElement(By.xpath("//button[contains(.,'Yes, Delete')]")).click();
    }
}
