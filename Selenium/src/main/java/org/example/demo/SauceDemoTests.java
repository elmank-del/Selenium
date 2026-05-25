package org.example.demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoTests {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    void test1_testPageTitle() {
        assertEquals("Swag Labs", driver.getTitle());
    }

    @Test
    void test2_testLogoVisibility() {
        assertTrue(driver.findElement(By.className("login_logo")).isDisplayed());
    }

    @Test
    void test3_testUsernameField() {
        assertTrue(driver.findElement(By.id("user-name")).isEnabled());
    }

    @Test
    void test4_testPasswordField() {
        String placeholder = driver.findElement(By.id("password")).getAttribute("placeholder");
        assertEquals("Password", placeholder);
    }

    @Test
    void test5_testLoginButtonVisible() {
        assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
    }


    @Test
    void test6_testHeaderNavigation() {
        login();
        assertTrue(driver.findElement(By.className("app_logo")).isDisplayed());
    }

    @Test
    void test7_testInventoryItemsCount() {
        login();
        int itemsCount = driver.findElements(By.className("inventory_item")).size();
        assertEquals(6, itemsCount);
    }

    @Test
    void test8_testCartIconEmpty() {
        login();

        assertTrue(driver.findElements(By.className("shopping_cart_badge")).isEmpty());
    }

    @Test
    void test9_testFooterElements() {
        login();
        assertTrue(driver.findElement(By.className("social_twitter")).isDisplayed());
        assertTrue(driver.findElement(By.className("social_facebook")).isDisplayed());
    }

    @Test
    void test10_testSidebarToggle() {
        login();
        driver.findElement(By.id("react-burger-menu-btn")).click();
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("bm-menu-wrap")));
        assertTrue(menu.isDisplayed());
    }

    private void login() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}