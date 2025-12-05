package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.pages.AddUserPage;
import com.orangehrmlive.demo.pages.HomePage;
import com.orangehrmlive.demo.pages.LoginPage;
import com.orangehrmlive.demo.pages.ViewSystemUsersPage;
import com.orangehrmlive.demo.testbase.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsersTest extends TestBase {

    String createdUsername = "User" + System.currentTimeMillis();

    @Test
    public void adminShouldAddUserSuccessfully() {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();
        ViewSystemUsersPage users = new ViewSystemUsersPage();
        AddUserPage addUser = new AddUserPage();

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

        home.clickAdminTab();

        Assert.assertTrue(driver.getPageSource().contains("System Users"));

        users.clickAddButton();

        addUser.selectUserRole("Admin");
        addUser.enterEmployeeName("Ananya Dash");
        addUser.enterUsername(createdUsername);
        addUser.selectStatus("Disabled");
        addUser.enterPassword("Pass1234!");
        addUser.enterConfirmPassword("Pass1234!");
        addUser.clickSave();

        Assert.assertTrue(driver.getPageSource().contains("Successfully Saved"));
    }
}
