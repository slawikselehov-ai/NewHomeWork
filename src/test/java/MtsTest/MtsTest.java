import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest {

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

    // закрываем cookie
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

    // 1. Проверка заголовка блока
    @Test
    void checkBlockTitle() {

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Онлайн пополнение')]")
                )
        );

        assertTrue(title.isDisplayed());
    }

    // 2. Проверка логотипов
    @Test
    void checkPaymentLogos() {

        List<WebElement> logos = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//img")
                )
        );

        assertTrue(logos.size() > 0);
    }

    // 3. Проверка ссылки
    @Test
    void checkMoreInfoLink() {

        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(text(),'Подробнее')]")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", link);

        link.click();

        assertTrue(driver.getCurrentUrl().contains("help"));
    }

    // 4. Проверка формы
    @Test
    void checkForm() {

        WebElement phone = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[contains(@placeholder,'телефон')]")
                )
        );
        phone.sendKeys("297777777");

        WebElement sum = driver.findElement(
                By.xpath("//input[contains(@placeholder,'Сумма')]")
        );
        sum.sendKeys("10");

        WebElement button = driver.findElement(
                By.xpath("//button[contains(text(),'Продолжить')]")
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", button);

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();

        // проверка действия
        assertTrue(driver.getPageSource().contains("Оплата"));
    }
}