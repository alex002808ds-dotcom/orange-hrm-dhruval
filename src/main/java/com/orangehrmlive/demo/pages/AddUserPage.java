package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddUserPage extends Utility {

    public AddUserPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="systemUser_userType")
    WebElement userRole;

    @FindBy(id="systemUser_employeeName_empName")
    WebElement employeeName;

    @FindBy(id="systemUser_userName")
    WebElement username;

    @FindBy(id="systemUser_status")
    WebElement status;

    @FindBy(id="systemUser_password")
    WebElement password;

    @FindBy(id="systemUser_confirmPassword")
    WebElement confirmPassword;

    @FindBy(id="btnSave")
    WebElement saveButton;


    public void selectUserRole(String role) { selectByVisibleTextFromDropDown(userRole, role); }

    public void enterEmployeeName(String emp) { sendTextToElement(employeeName, emp); }

    public void enterUsername(String user) { sendTextToElement(username, user); }

    public void selectStatus(String text) { selectByVisibleTextFromDropDown(status, text); }

    public void enterPassword(String pass) { sendTextToElement(password, pass); }

    public void enterConfirmPassword(String confirm) { sendTextToElement(confirmPassword, confirm); }

    public void clickSave() { clickOnElement(saveButton); }
}
