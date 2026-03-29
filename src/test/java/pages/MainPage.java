package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class MainPage {

    WebDriver driver;
    WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By addToCartButtons = By.xpath("//button");

    public void addFirstProductsToCart(int count) {

        // ждём загрузки кнопок
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(addToCartButtons)
        );

        int added = 0;

        for (WebElement btn : buttons) {
            try {
                if (btn.getText().contains("В корзину")) {
                    wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
                    added++;

                    Thread.sleep(1000); // небольшая пауза (для стабильности)

                    if (added == count) break;
                }
            } catch (Exception e) {
                // пропускаем не кликабельные элементы
            }
        }
    }

    public void openCart() {
        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'basket')]")
                )
        );
        cart.click();
    }
}