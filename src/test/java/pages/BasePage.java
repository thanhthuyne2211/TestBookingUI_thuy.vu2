package pages;

import config.Config;
import driver.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Các thao tác dùng chung cho mọi trang. */
abstract class BasePage {

    /**
     * Trang dùng Bootstrap nên cuộn mượt: nếu bấm khi trang còn đang cuộn thì sẽ bấm trượt.
     * Vì vậy phải cuộn ngay lập tức, rồi kiểm tra giữa phần tử không bị phần tử khác che.
     */
    private static final String SCROLL_AND_CHECK_NOT_COVERED = """
            const element = arguments[0];
            element.scrollIntoView({block: 'center', behavior: 'instant'});
            const box = element.getBoundingClientRect();
            const top = document.elementFromPoint(box.left + box.width / 2, box.top + box.height / 2);
            return element.contains(top);
            """;

    protected final WebDriver driver = Browser.driver();
    protected final FluentWait<WebDriver> wait =
            new WebDriverWait(driver, Duration.ofSeconds(Config.timeoutSeconds()))
                    .ignoring(StaleElementReferenceException.class);

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(d -> {
            WebElement element = ExpectedConditions.elementToBeClickable(locator).apply(d);
            boolean ready = element != null && (Boolean) runScript(SCROLL_AND_CHECK_NOT_COVERED, element);
            return ready ? element : null;
        });
    }

    protected Object runScript(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }
}
