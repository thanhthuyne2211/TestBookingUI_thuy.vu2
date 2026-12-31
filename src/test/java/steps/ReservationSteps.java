package steps;

import api.TestData;
import com.thoughtworks.gauge.ContinueOnFailure;
import com.thoughtworks.gauge.Step;
import com.thoughtworks.gauge.Table;
import com.thoughtworks.gauge.TableRow;
import pages.ReservationPage;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Các step thao tác và kiểm tra trên trang chi tiết phòng. */
public class ReservationSteps {

    // ---------- Mở trang và bấm nút ----------

    @Step("mở trang chi tiết phòng <room> từ <checkIn> đến <checkOut>")
    public void openRoom(String room, String checkIn, String checkOut) {
        page().open(TestData.roomId(room), checkIn, checkOut);
    }

    /** Dùng cho phòng không tồn tại hoặc thiếu ngày. Phòng có thể là loại phòng ("Single") hoặc id ("999999"). */
    @Step("thử mở trang chi tiết phòng <room> từ <checkIn> đến <checkOut>")
    public void tryOpenRoom(String room, String checkIn, String checkOut) {
        int roomId = room.matches("\\d+") ? Integer.parseInt(room) : TestData.roomId(room);
        page().load(roomId, checkIn, checkOut);
    }

    @Step("bấm button <name>")
    public void clickButton(String name) {
        page().clickButton(name);
    }

    @Step("bấm hai lần liên tiếp button <name>")
    public void doubleClickButton(String name) {
        page().doubleClickButton(name);
    }

    // ---------- Nhập thông tin khách ----------

    @Step("nhập thông tin khách <table>")
    public void fillGuest(Table table) {
        for (TableRow row : table.getTableRows()) {
            fill(row.getCell("field"), row.getCell("value"));
        }
    }

    @Step("sửa ô <field> thành <value>")
    public void changeField(String field, String value) {
        fill(field, value);
    }

    @Step("sửa ô <field> thành chuỗi dài <length> ký tự")
    public void changeFieldToLength(String field, int length) {
        String source = field.equals("Phone") ? "0123456789" : "abcdefghij";
        fill(field, source.repeat(length / source.length() + 1).substring(0, length));
    }

    @Step("sửa ô <field> thành <length> khoảng trắng")
    public void changeFieldToSpaces(String field, int length) {
        fill(field, " ".repeat(length));
    }

    @Step("xóa nội dung ô <field>")
    public void clearField(String field) {
        fill(field, "");
    }

    // ---------- Kiểm tra hiển thị ----------

    @Step("kiểm tra hiển thị <heading>")
    public void verifyHeading(String heading) {
        assertThat(page().hasHeading(heading))
                .as("Phải hiển thị \"" + heading + "\", thực tế " + page().describeScreen()).isTrue();
    }

    @Step("kiểm tra không hiển thị button <name>")
    public void verifyNoButton(String name) {
        assertThat(page().hasButton(name)).as("Hiển thị button \"" + name + "\"").isFalse();
    }

    @Step("kiểm tra hiển thị form đặt phòng")
    public void verifyForm() {
        page().waitForForm();
    }

    @Step("kiểm tra hiển thị lịch phòng")
    public void verifyCalendar() {
        page().waitForCalendar();
    }

    @Step("kiểm tra giá phòng một đêm là <price>")
    public void verifyPricePerNight(String price) {
        assertThat(page().pricePerNight()).as("Giá phòng một đêm").isEqualTo(price);
    }

    @Step("kiểm tra mục <line> trong Price Summary là <value>")
    public void verifyPriceSummary(String line, String value) {
        assertThat(page().priceSummaryValue(line)).as("Price Summary, mục " + line).isEqualTo(value);
    }

    @Step("kiểm tra ngày đã đặt từ <checkIn> đến <checkOut>")
    public void verifyConfirmedDates(String checkIn, String checkOut) {
        assertThat(page().confirmedDates()).as("Ngày trên màn hình xác nhận")
                .isEqualTo(checkIn + " - " + checkOut);
    }

    // ---------- Kiểm tra lỗi ----------

    /** Vẫn chạy tiếp khi fail, để biết thêm lịch phòng có bị thay đổi hay không. */
    @ContinueOnFailure
    @Step("kiểm tra form hiển thị lỗi <error>")
    public void verifyError(String error) {
        List<String> messages = page().errorMessages();
        assertThat(messages).as("Phải có lỗi \"" + error + "\", thực tế " + page().describeScreen()).contains(error);
    }

    @ContinueOnFailure
    @Step("kiểm tra hiển thị thông báo lỗi")
    public void verifyAnyError() {
        List<String> messages = page().errorMessages();
        assertThat(messages).as("Phải có thông báo lỗi, thực tế " + page().describeScreen()).isNotEmpty();
    }

    @Step("kiểm tra vẫn ở form và nhập lại được")
    public void verifyFormEditable() {
        ReservationPage page = page();
        page.waitForForm();
        String oldValue = page.fieldValue("Email");
        page.fillField("Email", "nhap.lai@example.com");
        assertThat(page.fieldValue("Email")).as("Ô Email sau khi nhập lại").isEqualTo("nhap.lai@example.com");
        page.fillField("Email", oldValue);
    }

    private void fill(String field, String value) {
        page().fillField(field, value);
        TestData.rememberInput(field, value);
    }

    private ReservationPage page() {
        return new ReservationPage();
    }
}
