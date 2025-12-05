package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewSystemUsersPage extends Utility {

    public ViewSystemUsersPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[text()='System Users']")
    WebElement systemUsersText;

    @FindBy(id = "searchSystemUser_userName")
    WebElement usernameField;

    @FindBy(id = "searchSystemUser_userType")
    WebElement userRoleDropdown;

    @FindBy(id = "searchSystemUser_employeeName_empName")
    WebElement employeeNameField;

    @FindBy(id = "searchSystemUser_status")
    WebElement statusDropdown;

    @FindBy(id = "searchBtn")
    WebElement searchBtn;

    @FindBy(id = "resetBtn")
    WebElement resetBtn;

    @FindBy(id = "btnAdd")
    WebElement addBtn;

    @FindBy(id = "btnDelete")
    WebElement deleteBtn;


    public void enterUsername(String username) {
        sendTextToElement(usernameField, username);
    }

    public void selectUserRole(String role) {
        selectByVisibleTextFromDropDown(userRoleDropdown, role);
    }

    public void enterEmployeeName(String name) {
        sendTextToElement(employeeNameField, name);
    }

    public void selectStatus(String status) {
        selectByVisibleTextFromDropDown(statusDropdown, status);
    }

    public void clickSearchButton() {
        clickOnElement(searchBtn);
    }

    public void clickResetButton() {
        clickOnElement(resetBtn);
    }

    public void clickAddButton() {
        clickOnElement(addBtn);
    }

    public void clickDeleteButton() {
        clickOnElement(deleteBtn);
    }

    public boolean verifyUserInSearchResult(String username) {
        return driver.getPageSource().contains(username);
    }
}