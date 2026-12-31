package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

/** Trang chi tiết phòng: lịch phòng, form đặt phòng và màn hình xác nhận. */
public class ReservationPage extends BasePage {

    private static final By CALENDAR = By.cssSelector(".booking-card .rbc-calendar");
    private static final By FORM = By.cssSelector(".booking-card input[name='firstname']");
    private static final By PRICE_PER_NIGHT = By.cssSelector(".booking-card .fs-2.text-primary");
    private static final By ERROR_BOX = By.cssSelector(".booking-card .alert-danger");
    private static final By ERROR_LINES = By.cssSelector(".booking-card .alert-danger li");
    private static final By CONFIRMED_DATES = By.cssSelector(".booking-card p strong");

    public void open(int roomId, String checkIn, String checkOut) {
        load(roomId, checkIn, checkOut);
        waitForCalendar();
    }

    /** Chỉ mở địa chỉ, không đợi lịch phòng. Dùng khi trang có thể không hiện được lịch. */
    public void load(int roomId, String checkIn, String checkOut) {
        driver.get(Config.baseUrl() + "/reservation/" + roomId
                + "?checkin=" + checkIn + "&checkout=" + checkOut);
    }

    public void waitForCalendar() {
        waitVisible(CALENDAR);
    }

    public void waitForForm() {
        waitVisible(FORM);
    }

    public boolean hasHeading(String text) {
        try {
            waitVisible(By.xpath("//*[self::h1 or self::h2][normalize-space()='" + text + "']"));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean hasButton(String name) {
        return driver.findElements(button(name)).stream().anyMatch(WebElement::isDisplayed);
    }

    public void clickButton(String name) {
        waitClickable(button(name)).click();
    }

    public void doubleClickButton(String name) {
        new Actions(driver).doubleClick(waitClickable(button(name))).perform();
    }

    /** Xóa bằng phím Backspace như người dùng, vì clear() không cập nhật được ô nhập của React. */
    public void clearField(String field) {
        WebElement input = waitClickable(input(field));
        input.sendKeys(Keys.END);
        int length = input.getDomProperty("value").length();
        input.sendKeys(Keys.BACK_SPACE.toString().repeat(length));
    }

    public void fillField(String field, String value) {
        clearField(field);
        waitClickable(input(field)).sendKeys(value);
    }

    public String fieldValue(String field) {
        return waitVisible(input(field)).getDomProperty("value");
    }

    public String pricePerNight() {
        return waitVisible(PRICE_PER_NIGHT).getText().trim();
    }

    public String priceSummaryValue(String line) {
        By value = By.xpath("//h3[normalize-space()='Price Summary']/following-sibling::div"
                + "[span[1][normalize-space()='" + line + "']]/span[2]");
        return waitVisible(value).getText().trim();
    }

    public String confirmedDates() {
        return waitVisible(CONFIRMED_DATES).getText().trim();
    }

    /** Trả về các dòng lỗi trên form. Danh sách rỗng nghĩa là giao diện không hiện lỗi nào. */
    public List<String> errorMessages() {
        try {
            waitVisible(ERROR_BOX);
        } catch (TimeoutException e) {
            return List.of();
        }
        return visibleErrors();
    }

    /** Mô tả ngắn màn hình đang hiện, để báo cáo nói rõ vì sao scenario fail. */
    public String describeScreen() {
        String text = driver.findElement(By.tagName("body")).getText();
        if (text.contains("Application error")) {
            return "trang bị crash (Application error)";
        }
        if (text.contains("Booking Confirmed")) {
            return "hệ thống vẫn tạo booking (Booking Confirmed)";
        }
        if (!visibleErrors().isEmpty()) {
            return "form hiện lỗi " + visibleErrors();
        }
        if (!driver.findElements(FORM).isEmpty()) {
            return "vẫn ở form, không có thông báo nào";
        }
        return "không ở form đặt phòng";
    }

    private List<String> visibleErrors() {
        return driver.findElements(ERROR_LINES).stream().map(WebElement::getText).toList();
    }

    private By button(String name) {
        return By.xpath("//button[normalize-space()='" + name + "']");
    }

    private By input(String field) {
        return By.cssSelector(".booking-card input[name='" + field.toLowerCase() + "']");
    }
}
