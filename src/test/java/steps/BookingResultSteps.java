package steps;

import api.TestData;
import com.thoughtworks.gauge.Step;
import pages.AdminPage;
import pages.ReservationPage;
import pages.RoomCalendar;

import java.time.LocalDate;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/** Các step kiểm tra booking đã được lưu hay chưa, trên lịch phòng và trang Admin. */
public class BookingResultSteps {

    private static final String BOOKED = "Unavailable";

    @Step("kiểm tra lịch phòng <room> còn trống từ <checkIn> đến <checkOut>")
    public void verifyRoomIsFree(String room, String checkIn, String checkOut) {
        assertThat(countPerNight(room, BOOKED, checkIn, checkOut).values())
                .as("Số booking từng đêm từ " + checkIn + " đến " + checkOut).containsOnly(0);
    }

    @Step("kiểm tra lịch phòng <room> chỉ có <count> booking <label> từ <checkIn> đến <checkOut>")
    public void verifyBookingCount(String room, int count, String label, String checkIn, String checkOut) {
        assertThat(countPerNight(room, label, checkIn, checkOut).values())
                .as("Số booking từng đêm từ " + checkIn + " đến " + checkOut).containsOnly(count);
    }

    @Step("kiểm tra trang Admin hiện booking của khách vừa nhập ở phòng <room> từ <checkIn> đến <checkOut>")
    public void verifyAdminHasBooking(String room, String checkIn, String checkOut) {
        AdminPage admin = new AdminPage();
        admin.login();
        admin.openRoom(TestData.roomId(room));

        String firstname = TestData.guest("Firstname");
        String lastname = TestData.guest("Lastname");
        assertThat(admin.hasBooking(firstname, lastname, checkIn, checkOut))
                .as("Trang Admin phải có booking của " + firstname + " " + lastname
                        + " từ " + checkIn + " đến " + checkOut + ", đang có: " + admin.bookingRows())
                .isTrue();
    }

    /**
     * Mở lại trang phòng để lấy lịch mới nhất. Chọn sẵn ngày cách xa 2 tháng,
     * nhờ vậy thanh "Selected" không che các thanh "Unavailable" cần đếm.
     */
    private Map<LocalDate, Integer> countPerNight(String room, String label, String checkIn, String checkOut) {
        LocalDate from = LocalDate.parse(checkIn);
        LocalDate to = LocalDate.parse(checkOut);
        LocalDate farAway = to.plusMonths(2);
        new ReservationPage().open(TestData.roomId(room), farAway.toString(), farAway.plusDays(1).toString());
        return new RoomCalendar().countPerNight(label, from, to);
    }
}
