import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest2 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.mts.by/");

        closeCookies();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    // закрытие cookie (ВАЖНО)
    void closeCookies() {
        try {
            WebElement btn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Принять')]")
                    )
            );
            btn.click();
        } catch (Exception ignored) {}
    }

    // 1. Проверка placeholder
    @Test
    void checkPlaceholders() {

        WebElement phone = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[contains(@placeholder,'телефон')]")
                )
        );

        assertTrue(phone.getAttribute("placeholder").toLowerCase().contains("телефон"));
    }

    // 2. Проверка формы
    @Test
    void checkPaymentFlow() {

        WebElement phoneInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[contains(@placeholder,'телефон')]")
                )
        );
        phoneInput.sendKeys("297777777");

        WebElement sumInput = driver.findElement(
                By.xpath("//input[contains(@placeholder,'Сумма')]")
        );
        sumInput.sendKeys("10");

        WebElement button = driver.findElement(
                By.xpath("//button[contains(text(),'Продолжить')]")
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();

        // ✅ ЖДЁМ ИЗМЕНЕНИЕ URL (вместо модалки)
        wait.until(driver -> driver.getCurrentUrl().contains("payment"));

        assertTrue(driver.getCurrentUrl().contains("payment"));
    }
}