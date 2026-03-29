package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;
import pages.CartPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class WildberriesTest {

    WebDriver driver;
    MainPage mainPage;
    CartPage cartPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.wildberries.ru/");

        mainPage = new MainPage(driver);
        cartPage = new CartPage(driver);
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void testAddToCartAndCheck() {

        // добавляем товары
        mainPage.addFirstProductsToCart(2);

        // переходим в корзину
        mainPage.openCart();

        // проверка
        assertTrue(cartPage.hasItems(), "Корзина пустая!");
    }
}