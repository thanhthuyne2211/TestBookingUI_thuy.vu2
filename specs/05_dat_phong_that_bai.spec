# Đặt phòng thất bại

tags: S2, A2, ui, business, booking, conflict, fail, R1, R2, R4

* thiết lập phòng "Single" đã có booking từ "2027-03-10" đến "2027-03-15"

## Khi ngày trả trùng hoặc trước ngày nhận

   |checkIn   |checkOut  |note                    |
   |----------|----------|------------------------|
   |2027-03-20|2027-03-20|Ngày trả trùng ngày nhận|
   |2027-03-22|2027-03-20|Ngày trả trước ngày nhận|

* mở form đặt phòng "Single" từ <checkIn> đến <checkOut>
* nhập thông tin khách hợp lệ
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi có ít nhất một đêm trùng với booking đã có

   |checkIn   |checkOut  |note                               |
   |----------|----------|-----------------------------------|
   |2027-03-10|2027-03-15|Trùng hoàn toàn khoảng ngày gốc    |
   |2027-03-08|2027-03-12|Trùng một phần (gối đầu phía trước)|
   |2027-03-13|2027-03-17|Trùng một phần (gối đầu phía sau)  |
   |2027-03-11|2027-03-13|Nằm trong khoảng ngày gốc          |
   |2027-03-08|2027-03-17|Bao trùm toàn bộ khoảng ngày gốc   |

* mở form đặt phòng "Single" từ <checkIn> đến <checkOut>
* nhập thông tin khách hợp lệ
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra lịch phòng "Single" chỉ có "1" booking "Unavailable" từ "2027-03-10" đến "2027-03-15"

## Khi khách khác đặt cùng ngày trong lúc đang điền form

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* khách khác đặt thành công phòng "Single" từ "2027-03-20" đến "2027-03-22"
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra lịch phòng "Single" chỉ có "1" booking "Unavailable" từ "2027-03-20" đến "2027-03-22"

## Khi mất mạng lúc bấm Reserve Now

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* ngắt mạng của trình duyệt
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kết nối lại mạng của trình duyệt
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

___
* xóa các booking do test tạo
