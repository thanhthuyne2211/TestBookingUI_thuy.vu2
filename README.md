# Kiểm thử UI tạo booking bằng Gauge

Project tự động hóa các Test Scenario của luồng tạo booking trên trang [Shady Meadows B&B](https://automationintesting.online), viết bằng Gauge, Java và Selenium.

## Phạm vi kiểm thử

Hình thức đã chọn: **UI Automation Testing**.

| File spec | Nội dung | Số scenario | Ưu tiên |
| --- | --- | --- | --- |
| `01_mo_form_dat_phong_thanh_cong.spec` | Mở form đặt phòng, kiểm tra giá của 3 loại phòng | 1 | P1 |
| `02_chon_reserve_now_bi_loi.spec` | Kiểm tra dữ liệu nhập của họ, tên, email, số điện thoại | 6 | P2 |
| `03_quay_lai_lich_phong.spec` | Bấm Cancel để quay lại lịch phòng | 1 | P4 |
| `04_dat_phong_thanh_cong.spec` | Đặt phòng thành công và các giá trị biên | 9 | P1 |
| `05_dat_phong_that_bai.spec` | Ngày không hợp lệ, trùng lịch, mất mạng | 4 | P2 |
| `06_mo_form_dat_phong_that_bai.spec` | Phòng không tồn tại, thiếu ngày nhận hoặc ngày trả | 2 | P2 |

Tổng cộng 23 scenario. Trong đó 9 scenario có bảng dữ liệu, mỗi dòng trong bảng là một lượt chạy, nên tổng số lượt chạy là 45.

Ngoài phạm vi: method, Content-Type, cấu trúc JSON và token (đã kiểm tra bằng API ở tuần 3); tìm phòng ở trang chủ và chọn ngày trên lịch.

Project có gọi API, nhưng chỉ để tạo booking có sẵn và dọn dữ liệu sau khi chạy.

## Yêu cầu cài đặt

- JDK 17 trở lên, có biến môi trường `JAVA_HOME`
- Google Chrome
- Gauge, cùng plugin `java` 1.0.5 và `html-report`
- Maven, hoặc IntelliJ IDEA (có sẵn Maven)

```
gauge install java --version 1.0.5
gauge install html-report
gauge version
```

## Cấu hình

1. Copy file `env/default/secret.properties.example` thành `env/default/secret.properties`.
2. Điền tài khoản trang Admin vào file vừa tạo. File này nằm trong `.gitignore` nên không bị đưa lên GitHub.

Địa chỉ trang web, chế độ ẩn trình duyệt và thời gian chờ nằm trong `env/default/booking.properties`.

## Cách chạy

| Mục đích | Lệnh |
| --- | --- |
| Chạy tất cả | `mvn test` |
| Chạy một spec | `mvn test -DspecsDir=specs/03_quay_lai_lich_phong.spec` |
| Chạy theo tag | `mvn test -Dtags="S1"` |

Mỗi scenario mở trình duyệt mới và xóa booking do test tạo, nên có thể chạy lại nhiều lần.

## Báo cáo

Sau khi chạy, mở file `reports/html-report/index.html` bằng trình duyệt. Báo cáo của lần chạy nộp bài nằm trong thư mục `report/html-report`.

## Kết quả lần chạy nộp bài

Ngày chạy: 31/12/2026, lúc 11:45.

| Đếm theo | Pass | Fail | Tổng |
| --- | --- | --- | --- |
| Scenario | 14 | 9 | 23 |
| Lượt chạy | 30 | 15 | 45 |

Scenario có bảng dữ liệu chỉ cần một dòng fail là cả scenario tính là fail.

Báo cáo Gauge gộp hai cách đếm trên cùng một hàng: "Total Scenario" 45 là số lượt chạy, còn "Failed" 9 và "Passed" 14 là số scenario.

Các scenario fail:

| Scenario fail | Kết quả mong đợi | Kết quả thực tế |
| --- | --- | --- |
| Chọn Reserve Now bị lỗi: khi số điện thoại có chữ | Form báo lỗi, không tạo booking | Vẫn tạo booking, hiện "Booking Confirmed" |
| Chọn Reserve Now bị lỗi: khi họ, tên, email hoặc số điện thoại chỉ có khoảng trắng | Form báo lỗi, không tạo booking | Riêng ô Phone: vẫn tạo booking. Ba ô còn lại báo lỗi đúng |
| Đặt phòng thành công: khi ngày trả trùng ngày nhận của khách sau | Đặt phòng thành công | Trang bị crash |
| Đặt phòng thất bại: khi ngày trả trùng hoặc trước ngày nhận | Hiện thông báo lỗi, lịch giữ nguyên | Trang bị crash, lịch giữ nguyên |
| Đặt phòng thất bại: khi có ít nhất một đêm trùng với booking đã có | Hiện thông báo lỗi, lịch giữ nguyên | Trang bị crash ở cả 5 kiểu trùng. Lịch giữ nguyên ở 4 kiểu, xem ghi chú bên dưới |
| Đặt phòng thất bại: khi khách khác đặt cùng ngày trong lúc đang điền form | Hiện thông báo lỗi, không tạo thêm booking | Trang bị crash, không tạo thêm booking |
| Đặt phòng thất bại: khi mất mạng lúc bấm Reserve Now | Hiện thông báo lỗi, lịch giữ nguyên | Vẫn ở form nhưng không có thông báo nào, lịch giữ nguyên |
| Mở form đặt phòng thất bại: khi phòng không tồn tại | Hiện thông báo lỗi, không có nút "Reserve Now" | Trang tải mãi, không có thông báo, không có nút "Reserve Now" |
| Mở form đặt phòng thất bại: khi thiếu ngày nhận hoặc ngày trả | Hiện thông báo lỗi, không có nút "Reserve Now" | Không có thông báo, không có nút "Reserve Now" |

Khi trang bị crash, màn hình hiện "This page couldn't load". Báo cáo ghi các trường hợp này là "không ở form đặt phòng", kèm ảnh chụp màn hình.

Ghi chú: ở dòng dữ liệu từ 2027-03-08 đến 2027-03-12, booking có sẵn không còn trên lịch lúc kiểm tra. Lần chạy lúc 11:17 thì dòng này vẫn giữ nguyên lịch. Trang demo dùng chung và có thể tự xóa dữ liệu giữa chừng, nên chưa kết luận đây là lỗi.

Cần làm rõ yêu cầu: số điện thoại có bắt buộc chỉ gồm chữ số không, và giao diện cần hiện thông báo gì khi mất mạng, khi phòng không tồn tại hoặc khi thiếu ngày.

## Cấu trúc project

```
env/default/          cấu hình
specs/                các file .spec
specs/concepts/       concept dùng chung (.cpt)
src/test/java/
  steps/              nối câu step trong spec với code Java
  pages/              thao tác trên từng trang (Page Object)
  api/                chuẩn bị và dọn dữ liệu test
  hooks/              việc chạy trước, sau mỗi scenario và chụp ảnh khi fail
  driver/             mở, đóng trình duyệt
  config/             đọc cấu hình
report/html-report/   báo cáo kết quả thực thi
```
