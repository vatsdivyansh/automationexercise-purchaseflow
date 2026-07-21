package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//h2[text()='Login to your account']")
    private WebElement loginToYourAccountText;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(text(),'Your email or password is incorrect!')]")
    private WebElement invalidLoginErrorMessage;

    public boolean isLoginPageDisplayed() {
        return TestUtil.isDisplayed(loginToYourAccountText, "Login To Your Account Text");
    }

    public void enterEmail(String email) {
        TestUtil.type(emailInput, email, "Login Email Input");
    }

    public void enterPassword(String password) {
        TestUtil.type(passwordInput, password, "Login Password Input");
    }

    public void clickLoginButton() {
        TestUtil.click(loginButton, "Login Button");
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isInvalidLoginErrorDisplayed() {
        return TestUtil.isDisplayed(invalidLoginErrorMessage, "Invalid Login Error Message");
    }

    public String getInvalidLoginErrorText() {
        return TestUtil.getText(invalidLoginErrorMessage, "Invalid Login Error Message");
    }
}