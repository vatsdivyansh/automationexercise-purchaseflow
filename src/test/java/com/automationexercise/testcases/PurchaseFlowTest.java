package com.automationexercise.testcases;

import com.automationexercise.base.BaseTest;
import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.CheckoutPage;
import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.LoginPage;
import com.automationexercise.pages.OrderPlacedPage;
import com.automationexercise.pages.PaymentPage;
import com.automationexercise.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void verifyUserCanPurchaseMinimumPriceProductAndDownloadInvoice() {

        HomePage homePage = new HomePage();

        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page is not displayed");
        logInfo("Home page displayed successfully");

        homePage.clickSignupLoginLink();

        LoginPage loginPage = new LoginPage();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
        logInfo("Login page displayed successfully");

        loginPage.login(getProperty("loginEmail"), getProperty("loginPassword"));

        Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");
        logInfo("User logged in successfully");

        homePage.clickProductsLink();

        ProductsPage productsPage = new ProductsPage();

        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed");
        logInfo("Products page displayed successfully");

        ProductsPage.ProductDetails minimumPriceProduct = productsPage.getMinimumPriceProduct();

        logInfo("Minimum price product selected for purchase: "
                + minimumPriceProduct.getName()
                + " | Rs. "
                + minimumPriceProduct.getPrice());

        productsPage.addMinimumPriceProductToCart();
        productsPage.clickViewCart();

        CartPage cartPage = new CartPage();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed");
        logInfo("Cart page displayed successfully");

        Assert.assertTrue(
                cartPage.isProductAvailableInCart(minimumPriceProduct.getName()),
                "Minimum price product is not available in cart"
        );

        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage();

        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Checkout page is not displayed");
        logInfo("Checkout page displayed successfully");

        checkoutPage.reviewOrderAndPlaceOrder("Please deliver this order safely.");

        PaymentPage paymentPage = new PaymentPage();

        Assert.assertTrue(paymentPage.isPaymentPageDisplayed(), "Payment page is not displayed");
        logInfo("Payment page displayed successfully");

        paymentPage.completePayment(
                getProperty("cardName"),
                getProperty("cardNumber"),
                getProperty("cvc"),
                getProperty("expiryMonth"),
                getProperty("expiryYear")
        );

        OrderPlacedPage orderPlacedPage = new OrderPlacedPage();

        Assert.assertTrue(orderPlacedPage.isOrderPlacedPageDisplayed(), "Order placed page is not displayed");
        logInfo("Order placed page displayed successfully");

        String confirmationMessage = orderPlacedPage.getOrderConfirmationMessage();
        logInfo("Order confirmation message: " + confirmationMessage);

        orderPlacedPage.clickDownloadInvoice();

        Assert.assertTrue(orderPlacedPage.isInvoiceDownloaded(), "Invoice was not downloaded");
        logInfo("Invoice downloaded successfully");

        orderPlacedPage.clickContinueButton();

        logPass("Purchase flow completed successfully with minimum price product and invoice download");
    }
}