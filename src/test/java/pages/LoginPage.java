package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    private By allowPermission =
            By.id("com.android.permissioncontroller:id/permission_allow_button");

    private By googleSignIn =
            By.xpath("//android.widget.ImageView[@content-desc='sign in google']");

    public LoginPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void acceptPermissionIfPresent() {
        try { click(allowPermission); } catch (Exception ignored) {}
    }

    public void clickGoogleSignIn() {
        click(googleSignIn);
    }
}