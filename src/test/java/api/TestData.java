package api;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Dữ liệu của một scenario: khách vừa nhập và những booking test đã tạo.
 * Trang demo dùng chung nhiều người nên chỉ xóa booking mới xuất hiện trong lúc chạy và đúng tên khách của test.
 */
public final class TestData {

    /** Họ riêng của khách trong booking chuẩn bị, để nhận ra booking còn sót khi lần chạy trước bị dừng ngang. */
    private static final String SETUP_FIRSTNAME = "Khach AutoTest";

    private static BookingApi api;
    private static Set<Integer> idsBefore;
    private static Map<String, String> guest;
    private static Set<String> firstnames = new HashSet<>();
    private static Set<String> lastnames = new HashSet<>();

    private TestData() {
    }

    /** Gọi trước mỗi scenario. Dọn booking còn sót trước, để scenario trước lỗi không làm scenario sau fail theo. */
    public static void start() {
        if (!firstnames.isEmpty()) {
            deleteCreatedBookings();
        }
        api = new BookingApi();
        guest = new HashMap<>();
        firstnames = new HashSet<>();
        lastnames = new HashSet<>();
        idsBefore = new HashSet<>();
        for (BookingApi.Booking booking : api.allBookings()) {
            if (booking.firstname().equals(SETUP_FIRSTNAME)) {
                api.deleteBooking(booking.id());
            } else {
                idsBefore.add(booking.id());
            }
        }
    }

    public static int roomId(String roomType) {
        return api.findRoomId(roomType);
    }

    public static void rememberInput(String field, String value) {
        guest.put(field, value);
        if (field.equals("Firstname")) {
            firstnames.add(value);
        }
        if (field.equals("Lastname")) {
            lastnames.add(value);
        }
    }

    public static String guest(String field) {
        return guest.get(field);
    }

    public static void createBooking(String roomType, String lastname, String checkIn, String checkOut) {
        firstnames.add(SETUP_FIRSTNAME);
        lastnames.add(lastname);
        api.createBooking(roomId(roomType), SETUP_FIRSTNAME, lastname, checkIn, checkOut);
    }

    public static void deleteCreatedBookings() {
        for (BookingApi.Booking booking : api.allBookings()) {
            boolean isNew = !idsBefore.contains(booking.id());
            boolean isOurs = firstnames.contains(booking.firstname()) && lastnames.contains(booking.lastname());
            if (isNew && isOurs) {
                api.deleteBooking(booking.id());
            }
        }
        firstnames.clear();
        lastnames.clear();
    }
}
