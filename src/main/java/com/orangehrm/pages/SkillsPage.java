package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SkillsPage {
    private WebDriver driver;

    private By addButton = By.xpath("//button[contains(@class,'oxd-button') and contains(.,'Add')]");
    private By nameField = By.xpath("//label[normalize-space()='Name']/following::input[1]");
    private By descriptionField = By.xpath("//label[normalize-space()='Description']/following::textarea[1]");
    private By saveButton = By.xpath("//button[@type='submit' and contains(.,'Save')]");

    public SkillsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addSkill(String skillName, String description) {
        driver.findElement(addButton).click();
        driver.findElement(nameField).sendKeys(skillName);
        driver.findElement(descriptionField).sendKeys(description);
        driver.findElement(saveButton).click();
    }

    public void deleteSkill(String skillName) {
        By deleteButton = By.xpath("//div[contains(.,'" + skillName + "')]/ancestor::div[contains(@class,'oxd-table-row')]//button[contains(@class,'oxd-icon-button')]");
        driver.findElement(deleteButton).click();
        driver.findElement(By.xpath("//button[contains(.,'Yes, Delete')]")).click();
    }
}
