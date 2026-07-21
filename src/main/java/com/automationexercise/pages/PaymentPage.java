package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

    @FindBy(xpath = "//h2[text()='Payment']")
    private WebElement paymentTitle;

    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    @FindBy(id = "submit")
    private WebElement payAndConfirmOrderButton;

    public boolean isPaymentPageDisplayed() {
        return TestUtil.isDisplayed(paymentTitle, "Payment Page Title");
    }

    public void enterNameOnCard(String nameOnCard) {
        TestUtil.type(nameOnCardInput, nameOnCard, "Name On Card Input");
    }

    public void enterCardNumber(String cardNumber) {
        TestUtil.type(cardNumberInput, cardNumber, "Card Number Input");
    }

    public void enterCvc(String cvc) {
        TestUtil.type(cvcInput, cvc, "CVC Input");
    }

    public void enterExpiryMonth(String expiryMonth) {
        TestUtil.type(expiryMonthInput, expiryMonth, "Expiry Month Input");
    }

    public void enterExpiryYear(String expiryYear) {
        TestUtil.type(expiryYearInput, expiryYear, "Expiry Year Input");
    }

    public void clickPayAndConfirmOrder() {
        TestUtil.click(payAndConfirmOrderButton, "Pay And Confirm Order Button");
    }

    public void completePayment(String nameOnCard, String cardNumber, String cvc, String expiryMonth, String expiryYear) {
        isPaymentPageDisplayed();
        enterNameOnCard(nameOnCard);
        enterCardNumber(cardNumber);
        enterCvc(cvc);
        enterExpiryMonth(expiryMonth);
        enterExpiryYear(expiryYear);
        clickPayAndConfirmOrder();
    }
}