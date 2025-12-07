package mobile.factory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import mobile.enums.PLatformType;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class DriverFactory {

    private static final ThreadLocal<Object> driver = new ThreadLocal<>();
    private static PLatformType currentPLatform;

    private DriverFactory() {}
    public static void initDriver(PLatformType pLatformType) throws MalformedURLException, URISyntaxException {

        if(driver.get() != null) {
            return;
        }

        currentPLatform = pLatformType;
        switch (currentPLatform) {
            case ANDROID -> initAndroid();
            case IOS -> initIOS();
        }
    }

    private static void initAndroid() throws URISyntaxException, MalformedURLException {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");
        options.setAppPackage("com.wdiodemoapp");
        options.setAppActivity("com.wdiodemoapp.MainActivity");

        AndroidDriver androidDriver =
                new AndroidDriver(
                new URI("http://127.0.0.1:4723").toURL(), options);

        driver.set(androidDriver);
    }

    private static void initIOS() throws URISyntaxException, MalformedURLException {

        XCUITestOptions options = new XCUITestOptions();
        options.setPlatformName("IOS");
        options.setAutomationName("XCUITest");
        options.setDeviceName("iPhone 15");
        options.setBundleId("com.wdiodemoapp.ios"); // mock


        IOSDriver iosDriver =
                        new IOSDriver(
                        new URI("http://127.0.0.1:4723").toURL(), options);

        driver.set(iosDriver);
    }

    public static Object getDriver() {
        return driver;
    }

    public static PLatformType getCurrentPLatform() {
        return currentPLatform;
    }

    public static void quitDriver() {

    }
}
