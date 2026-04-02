
package tests;

import driver.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.*;
        import org.junit.jupiter.api.*;
        import pages.CalculatorPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Mobile Testing")
@Feature("Google Calculator")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CalculatorTest {

    AndroidDriver driver;
    CalculatorPage calculator;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.createDriver();
        calculator = new CalculatorPage(driver);
    }

    @Test
    @Order(1)
    @Story("Addition")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddition() {
        calculator.add(1, 2);
        assertEquals("3", calculator.getResult());
    }

    @Test
    @Order(2)
    @Story("Subtraction")
    @Severity(SeverityLevel.NORMAL)
    public void testSubtraction() {
        calculator.subtract(4, 2);
        assertEquals("2", calculator.getResult());
    }
    @Test
    @Order(3)
    @Story("Multiplication")
    @Severity(SeverityLevel.CRITICAL)
    public void testMultiplication() {
        calculator.multiply(2, 3);
        assertEquals("6", calculator.getResult());
    }

    @Test
    @Order(4)
    @Story("Division")
    @Severity(SeverityLevel.CRITICAL)
    public void testDivision() {
        calculator.divide(4, 2);
        assertEquals("2", calculator.getResult());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}