package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/** Lịch trên trang chi tiết phòng. Dùng để đếm booking theo từng đêm. */
public class RoomCalendar extends BasePage {

    private static final By MONTH_LABEL = By.cssSelector(".rbc-toolbar-label");
    private static final DateTimeFormatter MONTH_FORMAT =
            DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);

    /**
     * Với mỗi ngày trong tháng đang hiện, đếm số thanh sự kiện có nhãn cần tìm phủ lên ngày đó.
     * Lịch chỉ đủ chỗ cho một vài thanh, phần còn lại gộp thành "+2 more" nên phải cộng thêm.
     */
    private static final String COUNT_EVENTS_PER_DAY = """
            const label = arguments[0];
            const result = {};
            document.querySelectorAll('.rbc-month-row').forEach(row => {
              const segments = [...row.querySelectorAll('.rbc-row-segment')];
              row.querySelectorAll('.rbc-date-cell:not(.rbc-off-range)').forEach(cell => {
                const box = cell.getBoundingClientRect();
                const middle = box.left + box.width / 2;
                let count = 0;
                segments.forEach(segment => {
                  const s = segment.getBoundingClientRect();
                  if (s.left > middle || s.right < middle) return;
                  const more = segment.querySelector('.rbc-show-more');
                  if (more) count += parseInt(more.textContent.replace(/[^0-9]/g, ''), 10);
                  else if (segment.textContent.trim() === label) count += 1;
                });
                result[parseInt(cell.textContent, 10)] = count;
              });
            });
            return result;
            """;

    /** Trả về số booking của từng đêm, từ ngày nhận đến trước ngày trả. */
    public Map<LocalDate, Integer> countPerNight(String label, LocalDate checkIn, LocalDate checkOut) {
        waitForBookingsLoaded();
        Map<LocalDate, Integer> nights = new TreeMap<>();
        for (LocalDate night = checkIn; night.isBefore(checkOut); night = night.plusDays(1)) {
            goToMonth(YearMonth.from(night));
            Map<?, ?> counts = (Map<?, ?>) runScript(COUNT_EVENTS_PER_DAY, label);
            Number count = (Number) counts.get(String.valueOf(night.getDayOfMonth()));
            nights.put(night, count.intValue());
        }
        return nights;
    }

    private void goToMonth(YearMonth target) {
        while (!currentMonth().equals(target)) {
            String button = currentMonth().isBefore(target) ? "Next" : "Back";
            String oldLabel = driver.findElement(MONTH_LABEL).getText();
            WebElement element = waitClickable(
                    By.xpath("//div[contains(@class,'rbc-toolbar')]//button[normalize-space()='" + button + "']"));
            element.click();
            wait.until(ExpectedConditions.not(
                    ExpectedConditions.textToBe(MONTH_LABEL, oldLabel)));
        }
    }

    private YearMonth currentMonth() {
        return YearMonth.parse(waitVisible(MONTH_LABEL).getText().trim(), MONTH_FORMAT);
    }

    /** Lịch hiện ra trước, booking tải về sau. Phải đợi tải xong, nếu không lịch luôn trông như còn trống. */
    private void waitForBookingsLoaded() {
        wait.until(d -> (Boolean) runScript(
                "return performance.getEntriesByType('resource')"
                        + ".some(r => r.name.includes('/report/room/') && r.responseEnd > 0);"));
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
