package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(xpath = "//h2[text()='Address Details']")
    private WebElement addressDetailsTitle;

    @FindBy(xpath = "//h2[text()='Review Your Order']")
    private WebElement reviewYourOrderTitle;

    @FindBy(css = ".address_firstname.address_lastname")
    private WebElement deliveryName;

    @FindBy(css = ".address_address1.address_address2")
    private WebElement deliveryAddress;

    @FindBy(css = "textarea[name='message']")
    private WebElement commentTextArea;

    @FindBy(xpath = "//a[text()='Place Order']")
    private WebElement placeOrderButton;

    public boolean isCheckoutPageDisplayed() {
        return TestUtil.isDisplayed(addressDetailsTitle, "Address Details Title")
                && TestUtil.isDisplayed(reviewYourOrderTitle, "Review Your Order Title");
    }

    public String getDeliveryName() {
        return TestUtil.getText(deliveryName, "Delivery Name");
    }

    public String getDeliveryAddress() {
        return TestUtil.getText(deliveryAddress, "Delivery Address");
    }

    public void enterOrderComment(String comment) {
        TestUtil.type(commentTextArea, comment, "Order Comment Text Area");
    }

    public void clickPlaceOrder() {
        TestUtil.click(placeOrderButton, "Place Order Button");
    }

    public void reviewOrderAndPlaceOrder(String comment) {
        isCheckoutPageDisplayed();
        enterOrderComment(comment);
        clickPlaceOrder();
    }
}