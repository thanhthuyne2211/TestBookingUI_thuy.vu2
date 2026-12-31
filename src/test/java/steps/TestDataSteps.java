package steps;

import api.TestData;
import com.thoughtworks.gauge.Step;
import driver.Browser;

/** Các step chuẩn bị điều kiện, giả lập tình huống và dọn dữ liệu. */
public class TestDataSteps {

    @Step("thiết lập phòng <room> đã có booking từ <checkIn> đến <checkOut>")
    public void givenExistingBooking(String room, String checkIn, String checkOut) {
        TestData.createBooking(room, "Dat Truoc", checkIn, checkOut);
    }

    @Step("khách khác đặt thành công phòng <room> từ <checkIn> đến <checkOut>")
    public void anotherGuestBooks(String room, String checkIn, String checkOut) {
        TestData.createBooking(room, "Nhanh Tay", checkIn, checkOut);
    }

    @Step("ngắt mạng của trình duyệt")
    public void disconnect() {
        Browser.goOffline();
    }

    @Step("kết nối lại mạng của trình duyệt")
    public void reconnect() {
        Browser.goOnline();
    }

    @Step("xóa các booking do test tạo")
    public void deleteCreatedBookings() {
        TestData.deleteCreatedBookings();
    }
}
