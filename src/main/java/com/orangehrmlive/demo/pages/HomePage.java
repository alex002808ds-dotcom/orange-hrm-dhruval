package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends Utility {

    public HomePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//img[@alt='OrangeHRM']")
    WebElement logo;

    @FindBy(xpath = "//li[1]//a[1]//span[1]")
    WebElement adminTab;

    @FindBy(xpath = "//span[normalize-space()='PIM']")
    WebElement pimTab;

    @FindBy(xpath = "//span[normalize-space()='Leave']")
    WebElement leaveTab;

    @FindBy(id="menu_dashboard_index")
    WebElement dashboardTab;

    @FindBy(id = "welcome")
    public WebElement welcomeText;

    @FindBy(xpath = "//a[text()='Logout']")
    public WebElement logoutLink;


    public void clickAdminTab() { clickOnElement(adminTab); }
    public void clickPIMTab() { clickOnElement(pimTab); }
    public void clickLeaveTab() { clickOnElement(leaveTab); }
    public void clickDashboardTab() { clickOnElement(dashboardTab); }

    public String getwelcomeText() { return getTextFromElement(welcomeText); }

    public boolean isLogoDisplayed() { return verifyThatElementIsDisplayed(logo); }
}