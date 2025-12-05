package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage extends Utility {

    public AdminPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="menu_admin_UserManagement")
    WebElement userManagementTab;

    @FindBy(id="menu_admin_Job")
    WebElement jobTab;

    @FindBy(id="menu_admin_Organization")
    WebElement organizationTab;


    public void clickUserManagement() { clickOnElement(userManagementTab); }
    public void clickJobTab() { clickOnElement(jobTab); }
    public void clickOrganizationTab() { clickOnElement(organizationTab); }

}
