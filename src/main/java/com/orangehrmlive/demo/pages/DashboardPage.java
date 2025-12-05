package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends Utility {

    public DashboardPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//h1[text()='Dashboard']")
    WebElement dashboardHeading;

    public String getDashboardText() {
        return getTextFromElement(dashboardHeading);
    }
}
