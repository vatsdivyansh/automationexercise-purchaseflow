package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'Home')]")
    private WebElement homeLink;

    @FindBy(xpath = "//a[contains(text(),'Signup / Login')]")
    private WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(text(),'Products')]")
    private WebElement productsLink;

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    private WebElement cartLink;

    @FindBy(xpath = "//a[contains(text(),'Logout')]")
    private WebElement logoutLink;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    private WebElement loggedInAsText;

    public boolean isHomePageDisplayed() {
        return TestUtil.isDisplayed(homeLink, "Home Link");
    }

    public void clickSignupLoginLink() {
        TestUtil.click(signupLoginLink, "Signup / Login Link");
    }

    public void clickProductsLink() {
        TestUtil.click(productsLink, "Products Link");
    }

    public void clickCartLink() {
        TestUtil.click(cartLink, "Cart Link");
    }

    public boolean isUserLoggedIn() {
        return TestUtil.isDisplayed(loggedInAsText, "Logged in as Text");
    }

    public String getLoggedInUserText() {
        return TestUtil.getText(loggedInAsText, "Logged in as Text");
    }

    public void clickLogoutLink() {
        TestUtil.click(logoutLink, "Logout Link");
    }
}