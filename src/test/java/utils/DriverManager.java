package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URL;

public class DriverManager {

    public static AndroidDriver createDriver() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("AndroidDevice");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setAutoGrantPermissions(true);

        options.setAppPackage("com.inkaanalysis.namur");
        options.setAppActivity("com.inkaanalysis.namur.MainActivity");

        return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }
}