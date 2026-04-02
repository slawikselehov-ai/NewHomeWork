package driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    public static AndroidDriver driver;

    public static AndroidDriver createDriver() {
        try {

            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName("Android Emulator")
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setAppPackage("com.google.android.calculator")
                    .setAppActivity("com.android.calculator2.Calculator")
                    .setNoReset(true);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723"),
                    options
            );

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

        } catch (Exception e) {
            throw new RuntimeException("Driver init failed", e);
        }

        return driver;
    }
}