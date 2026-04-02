package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CalculatorPage {

    AndroidDriver driver;

    public CalculatorPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private By btn(String value) {
        return AppiumBy.accessibilityId(value);
    }

    private By result = AppiumBy.id(
            "com.google.android.calculator:id/result_final"
    );

    public void click(String value) {
        driver.findElement(btn(value)).click();
    }

    public String getResult() {
        return driver.findElement(result).getText();
    }

    private void type(int number) {
        for (char c : String.valueOf(number).toCharArray()) {
            click(String.valueOf(c));
        }
    }

    public void add(int a, int b) {
        type(a);
        click("+");
        type(b);
        click("=");
    }

    public void subtract(int a, int b) {
        type(a);
        click("−");
        type(b);
        click("=");
    }

    public void multiply(int a, int b) {
        type(a);
        click("×");
        type(b);
        click("=");
    }

    public void divide(int a, int b) {
        type(a);
        click("÷");
        type(b);
        click("=");
    }
}