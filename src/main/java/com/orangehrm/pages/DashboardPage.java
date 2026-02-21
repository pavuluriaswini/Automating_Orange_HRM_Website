package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;

    private By adminTab = By.xpath("//span[text()='Admin']");
    private By jobTab = By.xpath("//span[normalize-space()='Job']");
    private By jobCategoriesLink = By.xpath("//a[normalize-space()='Job Categories']");
    private By organizationTab = By.xpath("//span[normalize-space()='Organization']");
    private By locationsLink = By.xpath("//a[normalize-space()='Locations']");
    private By qualificationsTab = By.xpath("//span[normalize-space()='Qualifications']");
    private By skillsLink = By.xpath("//a[normalize-space()='Skills']");
    private By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToJobCategories() {
        driver.findElement(adminTab).click();
        driver.findElement(jobTab).click();
        driver.findElement(jobCategoriesLink).click();
    }

    public void goToLocations() {
        driver.findElement(organizationTab).click();
        driver.findElement(locationsLink).click();
    }

    public void goToSkills() {
        driver.findElement(qualificationsTab).click();
        driver.findElement(skillsLink).click();
    }

    public void logout() {
        driver.findElement(userDropdown).click();
        driver.findElement(logoutLink).click();
    }
}
