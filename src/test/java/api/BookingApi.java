package api;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import config.Config;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Gọi API để chuẩn bị và dọn dữ liệu test. Phần cần kiểm thử vẫn thao tác trên giao diện. */
public class BookingApi {

    public record Booking(int id, int roomId, String firstname, String lastname) {
    }

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(20))
            .build();

    private String token;

    public int findRoomId(String roomType) {
        for (JsonElement element : rooms()) {
            JsonObject room = element.getAsJsonObject();
            if (room.get("type").getAsString().equals(roomType)) {
                return room.get("roomid").getAsInt();
            }
        }
        throw new IllegalStateException("Không tìm thấy phòng loại " + roomType);
    }

    public void createBooking(int roomId, String firstname, String lastname, String checkIn, String checkOut) {
        JsonObject dates = new JsonObject();
        dates.addProperty("checkin", checkIn);
        dates.addProperty("checkout", checkOut);

        JsonObject body = new JsonObject();
        body.addProperty("roomid", roomId);
        body.addProperty("firstname", firstname);
        body.addProperty("lastname", lastname);
        body.addProperty("depositpaid", false);
        body.add("bookingdates", dates);
        body.addProperty("email", "setup@example.com");
        body.addProperty("phone", "09099999999");

        HttpResponse<String> response = send(request("/api/booking")
                .header("Content-Type", "application/json")
                .POST(BodyPublishers.ofString(body.toString())));
        if (response.statusCode() == 409) {
            throw new IllegalStateException("Phòng " + roomId + " đã có booking khác trong khoảng "
                    + checkIn + " đến " + checkOut + ". Trang demo dùng chung nhiều người, hãy đợi rồi chạy lại.");
        }
        requireSuccess(response, "Tạo booking chuẩn bị dữ liệu");
    }

    public List<Booking> allBookings() {
        List<Booking> bookings = new ArrayList<>();
        for (JsonElement room : rooms()) {
            int roomId = room.getAsJsonObject().get("roomid").getAsInt();
            HttpResponse<String> response = sendAsAdmin(request("/api/booking?roomid=" + roomId).GET());
            requireSuccess(response, "Lấy danh sách booking");
            for (JsonElement element : parse(response).getAsJsonArray("bookings")) {
                JsonObject booking = element.getAsJsonObject();
                bookings.add(new Booking(booking.get("bookingid").getAsInt(), roomId,
                        booking.get("firstname").getAsString(), booking.get("lastname").getAsString()));
            }
        }
        return bookings;
    }

    public void deleteBooking(int bookingId) {
        requireSuccess(sendAsAdmin(request("/api/booking/" + bookingId).DELETE()), "Xóa booking " + bookingId);
    }

    private JsonArray rooms() {
        HttpResponse<String> response = send(request("/api/room").GET());
        requireSuccess(response, "Lấy danh sách phòng");
        return parse(response).getAsJsonArray("rooms");
    }

    /** Tùy phiên bản, trang trả token trong cookie hoặc trong nội dung JSON. */
    private String token() {
        if (token == null) {
            JsonObject body = new JsonObject();
            body.addProperty("username", Config.adminUsername());
            body.addProperty("password", Config.adminPassword());
            HttpResponse<String> response = send(request("/api/auth/login")
                    .header("Content-Type", "application/json")
                    .POST(BodyPublishers.ofString(body.toString())));
            requireSuccess(response, "Đăng nhập Admin (kiểm tra file secret.properties)");
            Optional<String> cookie = response.headers().allValues("set-cookie").stream()
                    .filter(value -> value.startsWith("token=")).findFirst();
            token = cookie.map(value -> value.substring("token=".length()).split(";")[0])
                    .orElseGet(() -> parse(response).get("token").getAsString());
        }
        return token;
    }

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(URI.create(Config.baseUrl() + path)).timeout(Duration.ofSeconds(30));
    }

    /** Token có thể mất hiệu lực giữa chừng. Khi bị từ chối thì đăng nhập lại và gửi lại một lần. */
    private HttpResponse<String> sendAsAdmin(HttpRequest.Builder request) {
        HttpResponse<String> response = send(request.setHeader("Cookie", "token=" + token()));
        if (response.statusCode() == 401 || response.statusCode() == 403) {
            token = null;
            response = send(request.setHeader("Cookie", "token=" + token()));
        }
        return response;
    }

    private HttpResponse<String> send(HttpRequest.Builder request) {
        try {
            return CLIENT.send(request.build(), BodyHandlers.ofString());
        } catch (IOException e) {
            throw new IllegalStateException("Không kết nối được tới " + Config.baseUrl(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Bị ngắt khi gọi API", e);
        }
    }

    private void requireSuccess(HttpResponse<String> response, String action) {
        if (response.statusCode() / 100 != 2) {
            throw new IllegalStateException(action + " thất bại, HTTP " + response.statusCode());
        }
    }

    private JsonObject parse(HttpResponse<String> response) {
        return JsonParser.parseString(response.body()).getAsJsonObject();
    }
}
