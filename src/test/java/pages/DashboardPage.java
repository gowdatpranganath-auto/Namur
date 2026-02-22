package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage extends BasePage {

    private By dashboardTitle =
            By.id("com.inkaanalysis.namur:id/dashboardTitle");

    public DashboardPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isDashboardLoaded() {
        return isVisible(dashboardTitle);
    }
}