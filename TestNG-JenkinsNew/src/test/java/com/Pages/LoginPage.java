package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {

    WebDriver driver;

    By userName = By.name("username");
    By password = By.name("password");
    By titleText = By.xpath("//h5[normalize-space()='Login']");
    By login = By.xpath("//button[normalize-space()='Login']");
    By errorMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
    By dashboard = By.xpath("//h6[text()='Dashboard']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Set user name in textbox
    public void setUserName(String strUserName) {
        driver.findElement(userName).sendKeys(strUserName);
    }

    // Set password in password textbox
    public void setPassword(String strPassword) {
        driver.findElement(password).sendKeys(strPassword);
    }

    // Click login button
    public void clickLogin() {
        driver.findElement(login).click();
    }

    // Verify login page title
    public void verifyLoginPageTitle() {
        String title = driver.findElement(titleText).getText();
        Assert.assertTrue(title.contains("Login"));
    }

    // Verify error message
    public void verifyErrorMessage() {
        String error = driver.findElement(errorMessage).getText();
        Assert.assertTrue(error.length() > 0);
    }

    // Verify dashboard after login
    public void verifyDashboard() {
        String dash = driver.findElement(dashboard).getText();
        Assert.assertTrue(dash.contains("Dashboard"));
    }
    public void login(String strUserName, String strPassword) {
    	//Fill user name
    	this.setUserName(strUserName);
    	//Fill password
    	this.setPassword(strPassword);
    	//ClickLogin button
    	this.clickLogin();
    }
}