package driver;

import config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumNetworkConditions;

/** Mở, đóng và điều khiển mạng của trình duyệt. Mỗi scenario dùng một trình duyệt mới. */
public final class Browser {

    private static ChromeDriver driver;

    private Browser() {
    }

    public static void open() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    public static WebDriver driver() {
        if (driver == null) {
            throw new IllegalStateException("Trình duyệt chưa được mở");
        }
        return driver;
    }

    public static boolean isOpen() {
        return driver != null;
    }

    public static void goOffline() {
        ChromiumNetworkConditions offline = new ChromiumNetworkConditions();
        offline.setOffline(true);
        driver.setNetworkConditions(offline);
    }

    public static void goOnline() {
        driver.deleteNetworkConditions();
    }

    public static void close() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
