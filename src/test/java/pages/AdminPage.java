package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/** Trang Admin: đăng nhập và xem danh sách booking của một phòng. */
public class AdminPage extends BasePage {

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN = By.id("doLogin");
    private static final By BOOKING_ROWS = By.cssSelector(".detail .row");

    public void login() {
        driver.get(Config.baseUrl() + "/admin");
        waitVisible(USERNAME).sendKeys(Config.adminUsername());
        waitVisible(PASSWORD).sendKeys(Config.adminPassword());
        waitClickable(LOGIN).click();
        wait.until(ExpectedConditions.urlContains("/admin/rooms"));
    }

    public void openRoom(int roomId) {
        driver.get(Config.baseUrl() + "/admin/room/" + roomId);
    }

    /** Mỗi dòng gồm: họ, tên, giá, đã đặt cọc, ngày nhận, ngày trả. */
    public boolean hasBooking(String firstname, String lastname, String checkIn, String checkOut) {
        try {
            return wait.until(d -> bookingRows().stream().anyMatch(cells ->
                    cells.containsAll(List.of(firstname, lastname, checkIn, checkOut))));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public List<List<String>> bookingRows() {
        return driver.findElements(BOOKING_ROWS).stream()
                .map(row -> row.findElements(By.tagName("p")).stream()
                        .map(WebElement::getText).map(String::trim).toList())
                .toList();
    }
}
