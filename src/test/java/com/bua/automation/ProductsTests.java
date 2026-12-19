package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Automated UI tests for Products Catalog, Search & Product Review on Automation Exercise.
 * Author: Mohamed Raafat
 * Target Branch in Main Team Repo: feature/mohamed-raafat-products
 */
class ProductsTests {

    WebDriver driver;
    WebDriverWait wait;

    private static final String PRODUCTS_URL = "https://automationexercise.com/products";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(PRODUCTS_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * TC-PRD-01 (Positive - Catalog & Product Details Verification):
     * Verify that the All Products catalog loads properly and clicking "View Product"
     * opens the Product Details page with visible name, category, price, and availability.
     */
    @Test
    void viewAllProductsAndOpenProductDetailsTest() {
        WebElement productsContainer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        assertTrue(productsContainer.isDisplayed(),
                "All Products catalog container should be visible on /products.");

        WebElement viewFirstProductLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href='/product_details/1']")));
        safeClick(viewFirstProductLink);

        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/product_details/1");
        }

        WebElement productInfoSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("product-information")));
        String detailsText = productInfoSection.getText();

        assertTrue(driver.getCurrentUrl().contains("/product_details/1"),
                "Browser should navigate to /product_details/1.");
        assertTrue(detailsText.contains("Blue Top"),
                "Product details should display the product name 'Blue Top'.");
        assertTrue(detailsText.contains("Category:"),
                "Product details should display the product category.");
        assertTrue(detailsText.contains("Rs."),
                "Product details should display the product price.");
        assertTrue(detailsText.contains("Availability:"),
                "Product details should display stock availability.");
    }

    /**
     * TC-PRD-02 (Positive - EP Valid Matching Search Keyword):
     * Verify that searching for an existing product keyword ("Dress") displays
     * the "SEARCHED PRODUCTS" section with matching product items.
     */
    @Test
    void searchExistingProductReturnsMatchingResultsTest() {
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        searchInput.clear();
        searchInput.sendKeys("Dress");

        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("submit_search")));
        safeClick(searchButton);

        WebElement searchedHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(@class,'title') and contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SEARCHED PRODUCTS')]")));
        assertTrue(searchedHeading.isDisplayed(),
                "'SEARCHED PRODUCTS' heading should appear after submitting a search.");

        List<WebElement> resultTitles = driver.findElements(
                By.cssSelector(".features_items .productinfo p"));
        assertFalse(resultTitles.isEmpty(),
                "Searching for 'Dress' should return at least one matching product.");

        boolean hasMatchingTitle = resultTitles.stream()
                .anyMatch(item -> item.getText().toLowerCase().contains("dress"));
        assertTrue(hasMatchingTitle,
                "Returned search results should include products matching 'Dress'.");
    }

    /**
     * TC-PRD-03 (Negative - EP Invalid Non-Existent Search Keyword):
     * Verify that searching for a non-existent keyword ("NonExistentItemXYZ999")
     * displays "SEARCHED PRODUCTS" with zero product cards returned.
     */
    @Test
    void searchNonExistentProductReturnsEmptyListTest() {
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        searchInput.clear();
        searchInput.sendKeys("NonExistentItemXYZ999");

        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("submit_search")));
        safeClick(searchButton);

        WebElement searchedHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(@class,'title') and contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SEARCHED PRODUCTS')]")));
        assertTrue(searchedHeading.isDisplayed(),
                "'SEARCHED PRODUCTS' heading should still render for unmatched queries.");

        List<WebElement> productCards = driver.findElements(
                By.cssSelector(".features_items .product-image-wrapper"));
        assertTrue(productCards.isEmpty(),
                "Searching for a non-existent product keyword must return 0 product cards.");
    }

    /**
     * TC-PRD-04 (Negative / Boundary - Product Review Empty Required Field, Length = 0):
     * Verify on /product_details/1 that submitting "Write Your Review" with an empty
     * required email field (0 characters, below minimum boundary of 1) triggers browser
     * required-field validation and prevents the success banner from appearing.
     */
    @Test
    void productReviewRejectedWhenEmailEmptyBoundaryTest() {
        driver.get("https://automationexercise.com/product_details/1");

        WebElement reviewerName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        reviewerName.sendKeys("Mohamed Raafat");

        // Boundary value: 0 characters (empty string) on required email input
        WebElement reviewerEmail = driver.findElement(By.id("email"));
        reviewerEmail.clear();

        WebElement reviewText = driver.findElement(By.name("review"));
        reviewText.sendKeys("Automated boundary test review on product details page.");

        WebElement submitReviewBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("button-review")));
        safeClick(submitReviewBtn);

        String validationMessage = reviewerEmail.getAttribute("validationMessage");
        assertFalse(
                validationMessage == null || validationMessage.isEmpty(),
                "Empty required email field in Write Your Review must report a validation error.");

        WebElement successAlert = driver.findElement(
                By.cssSelector("#review-section .alert-success"));
        assertFalse(
                successAlert.isDisplayed(),
                "Review success message must NOT appear when required email is empty.");
    }

    private void safeClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}
