package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.pages.HomePage;
import com.orangehrmlive.demo.pages.LoginPage;
import com.orangehrmlive.demo.testbase.TestBase;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

    // ------------------------------ //
    // Test 1: Already implemented
    // ------------------------------ //
    @Test(groups = {"sanity","regression"})
    public void verifyUserShouldLoginSuccessfully() {
        LoginPage login = new LoginPage();
        HomePage home = new HomePage();

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

//        Assert.assertTrue(home.getwelcomeText().contains("Welcome"));
    }

    // ------------------------------ //
    // Test 2: verify logo displayed
    // ------------------------------ //
    @Test(groups = {"smoke","regression"})
    public void verifyThatTheLogoDisplayOnHomePage() {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

        // Verify logo is displayed
//        Assert.assertEquals(home.isLogoDisplayed(), "Logo is NOT displayed!");

    }
    // ------------------------------ //
    // Test 3: Logout functionality
    // ------------------------------ //
    @Test(groups = "regression")
    public void verifyUserShouldLogOutSuccessfully() {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

        // Click Welcome → logout
//        home.clickOnElement(home.welcomeText);  // opening dropdown using Utility’s click
//        Utility.sleep(1000); // small wait (optional)

        // Hover & click Logout
        home.mouseHoverToElementAndClick(home.logoutLink);

        // Verify login panel text
        Assert.assertEquals(login.getLoginPanelText(), "LOGIN Panel");
    }


    // ------------------------------ //
    // Test 4: Invalid Credentials using DataProvider
    // ------------------------------ //

    @DataProvider(name = "InvalidLogin")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"", "test123", "Required"},
                {"test123@gmail.com", "", "Required"},
                {"test123", "test123", "Invalid credentials"},
                {"test123@gmail.com", "test123", "Invalid credentials"}
        };
    }

    @Test(groups = "regression")

    public void verifyErrorMessageWithInvalidCredentials(String username, String password, String expectedMessage) {

        LoginPage login = new LoginPage();

        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLoginButton();
        org.testng.Assert.assertEquals(login.getErrorMessage(), expectedMessage);
    }

}