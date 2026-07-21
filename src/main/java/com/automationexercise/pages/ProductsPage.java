package com.automationexercise.pages;

import com.automationexercise.utils.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(xpath = "//h2[text()='All Products']")
    private WebElement allProductsTitle;

    @FindBy(css = ".features_items .product-image-wrapper")
    private List<WebElement> productCards;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartLink;

    @FindBy(xpath = "//button[text()='Continue Shopping']")
    private WebElement continueShoppingButton;

    public boolean isProductsPageDisplayed() {
        return TestUtil.isDisplayed(allProductsTitle, "All Products Title");
    }

    public List<ProductDetails> getAllProductDetails() {
        TestUtil.waitForElementVisible(allProductsTitle, "All Products Title");

        List<ProductDetails> products = new ArrayList<>();

        for (WebElement productCard : productCards) {
            String priceText = productCard.findElement(By.cssSelector(".productinfo h2")).getText();
            String productName = productCard.findElement(By.cssSelector(".productinfo p")).getText();

            int price = extractPrice(priceText);

            ProductDetails productDetails = new ProductDetails(productName, price);
            products.add(productDetails);

            logInfo("Product scraped: " + productName + " | Rs. " + price);
        }

        logInfo("Total products scraped: " + products.size());
        return products;
    }

    public ProductDetails getMinimumPriceProduct() {
        List<ProductDetails> products = getAllProductDetails();

        ProductDetails minimumPriceProduct = products.stream()
                .min(Comparator.comparingInt(ProductDetails::getPrice))
                .orElseThrow(() -> new RuntimeException("No products found on Products Page"));

        logInfo("Minimum price product found: "
                + minimumPriceProduct.getName()
                + " | Rs. "
                + minimumPriceProduct.getPrice());

        return minimumPriceProduct;
    }

    public void addMinimumPriceProductToCart() {
        ProductDetails minimumPriceProduct = getMinimumPriceProduct();

        for (WebElement productCard : productCards) {
            String productName = productCard.findElement(By.cssSelector(".productinfo p")).getText();

            if (productName.equalsIgnoreCase(minimumPriceProduct.getName())) {
                WebElement addToCartButton = productCard.findElement(By.cssSelector(".productinfo a.add-to-cart"));

                TestUtil.scrollToElement(addToCartButton, "Add To Cart Button for " + productName);
                TestUtil.clickUsingJS(addToCartButton, "Add To Cart Button for " + productName);

                logInfo("Added minimum price product to cart: "
                        + minimumPriceProduct.getName()
                        + " | Rs. "
                        + minimumPriceProduct.getPrice());
                break;
            }
        }
    }

    public void clickViewCart() {
        TestUtil.click(viewCartLink, "View Cart Link");
    }

    public void clickContinueShopping() {
        TestUtil.click(continueShoppingButton, "Continue Shopping Button");
    }

    private int extractPrice(String priceText) {
        return Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
    }

    public static class ProductDetails {

        private String name;
        private int price;

        public ProductDetails(String name, int price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }
    }
}