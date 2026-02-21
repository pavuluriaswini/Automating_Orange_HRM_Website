package com.orangehrm.tests;

import com.orangehrm.pages.*;
import com.orangehrm.utils.ExcelUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OrangeHRMTest extends BaseTest {
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private JobCategoriesPage jobCategoriesPage;
    private LocationsPage locationsPage;
    private SkillsPage skillsPage;

    @BeforeClass
    public void initPages() throws Exception {
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        jobCategoriesPage = new JobCategoriesPage(driver);
        locationsPage = new LocationsPage(driver);
        skillsPage = new SkillsPage(driver);
        ExcelUtils.loadExcel("src/test/resources/TestData.xlsx");
    }

    @Test(priority = 1)
    public void testLogin() {
        String username = ExcelUtils.getCellData("LoginData", 1, 0);
        String password = ExcelUtils.getCellData("LoginData", 1, 1);
        loginPage.login(username, password);
        captureScreenshot("Login_Verification"); // Takes screenshot after login
    }

    @Test(priority = 2)
    public void testJobCategoryCRUD() {
        String categoryName = ExcelUtils.getCellData("JobCategories", 1, 0);
        dashboardPage.goToJobCategories();
        jobCategoriesPage.addJobCategory(categoryName);
        captureScreenshot("JobCategory_Added"); // Takes screenshot after adding
        jobCategoriesPage.deleteJobCategory(categoryName);
    }

    @Test(priority = 3)
    public void testLocationCRUD() {
        String name = ExcelUtils.getCellData("Locations", 1, 0);
        String city = ExcelUtils.getCellData("Locations", 1, 1);
        String state = ExcelUtils.getCellData("Locations", 1, 2);
        String zip = ExcelUtils.getCellData("Locations", 1, 3);
        String country = ExcelUtils.getCellData("Locations", 1, 4);
        String phone = ExcelUtils.getCellData("Locations", 1, 5);
        String address = ExcelUtils.getCellData("Locations", 1, 6);

        dashboardPage.goToLocations();
        locationsPage.addLocation(name, city, state, zip, country, phone, address);
        captureScreenshot("Location_Added");
        locationsPage.deleteLocation(name);
    }

    @Test(priority = 4)
    public void testSkillCRUD() {
        String skillName = ExcelUtils.getCellData("Skills", 1, 0);
        String description = ExcelUtils.getCellData("Skills", 1, 1);

        dashboardPage.goToSkills();
        skillsPage.addSkill(skillName, description);
        captureScreenshot("Skill_Added");
        skillsPage.deleteSkill(skillName);
    }

    @Test(priority = 5)
    public void testLogout() {
        captureScreenshot("Before_Logout");
        dashboardPage.logout();
    }
}