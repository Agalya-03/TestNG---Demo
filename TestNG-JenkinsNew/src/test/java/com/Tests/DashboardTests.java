package com.Tests;

import org.testng.annotations.Test;
import com.Pages.DashboardPage;
import com.Pages.LoginPage;
import com.Utilities.DPExcel;

public class DashboardTests extends BaseTest {
    @Test(dataProvider = "excelData", dataProviderClass = DPExcel.class, description = "Verify Dashboard Page using Data Driven approach")
    public void dashboardTest(String username, String password) {
        // Use ThreadLocal driver
        LoginPage objLogin = new LoginPage(getDriver());
        // Login using Excel data
        objLogin.login(username, password);
        // Validate only for valid credentials
        if (username.equalsIgnoreCase("Admin")) {
            DashboardPage objDashboard = new DashboardPage(getDriver());
         // Verify dashboard elements
            objDashboard.verifyDashboardPageTitle();
            objDashboard.verifyQuickLaunchOptions();
            }
            else {
                // Optional: skip invalid users for dashboard test
                System.out.println("Skipping username dashboard validation for invalid user: " + username);
            }
        }
    }