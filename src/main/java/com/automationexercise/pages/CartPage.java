package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//li[@class='active' and text()='Shopping Cart']")
    private WebElement shoppingCartBreadcrumb;

    @FindBy(id = "cart_info")
    private WebElement cartInfoTable;

    @FindBy(css = "#cart_info_table tbody tr")
    private List<WebElement> cartProductRows;

    @FindBy(css = "a.check_out")
    private WebElement proceedToCheckoutButton;

    public boolean isCartPageDisplayed() {
        return TestUtil.isDisplayed(shoppingCartBreadcrumb, "Shopping Cart Page Breadcrumb");
    }

    public boolean isCartTableDisplayed() {
        return TestUtil.isDisplayed(cartInfoTable, "Cart Info Table");
    }

    public List<CartProductDetails> getCartProductDetails() {
        TestUtil.waitForElementVisible(cartInfoTable, "Cart Info Table");

        List<CartProductDetails> cartProducts = new ArrayList<>();

        for (WebElement row : cartProductRows) {
            String productName = row.findElement(By.cssSelector(".cart_description h4 a")).getText();
            String priceText = row.findElement(By.cssSelector(".cart_price p")).getText();
            String quantityText = row.findElement(By.cssSelector(".cart_quantity button")).getText();
            String totalText = row.findElement(By.cssSelector(".cart_total_price")).getText();

            int price = extractPrice(priceText);
            int quantity = Integer.parseInt(quantityText.trim());
            int total = extractPrice(totalText);

            CartProductDetails cartProduct = new CartProductDetails(productName, price, quantity, total);
            cartProducts.add(cartProduct);

            logInfo("Cart product found: "
                    + productName
                    + " | Price: Rs. "
                    + price
                    + " | Quantity: "
                    + quantity
                    + " | Total: Rs. "
                    + total);
        }

        logInfo("Total products available in cart: " + cartProducts.size());
        return cartProducts;
    }

    public boolean isProductAvailableInCart(String expectedProductName) {
        List<CartProductDetails> cartProducts = getCartProductDetails();

        boolean status = cartProducts.stream()
                .anyMatch(product -> product.getName().equalsIgnoreCase(expectedProductName));

        logInfo("Product availability in cart for '" + expectedProductName + "': " + status);
        return status;
    }

    public void clickProceedToCheckout() {
        TestUtil.click(proceedToCheckoutButton, "Proceed To Checkout Button");
    }

    private int extractPrice(String priceText) {
        return Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
    }

    public static class CartProductDetails {

        private String name;
        private int price;
        private int quantity;
        private int total;

        public CartProductDetails(String name, int price, int quantity, int total) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.total = total;
        }

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }

        public int getTotal() {
            return total;
        }
    }
}