# Mở form đặt phòng thất bại

tags: S2, A2, ui, business, booking, open-form, validation, fail, R1, R2

## Khi phòng không tồn tại

* thử mở trang chi tiết phòng "999999" từ "2027-03-20" đến "2027-03-22"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra không hiển thị button "Reserve Now"

## Khi thiếu ngày nhận hoặc ngày trả

   |checkIn   |checkOut  |note           |
   |----------|----------|---------------|
   |          |2027-03-22|Thiếu ngày nhận|
   |2027-03-20|          |Thiếu ngày trả |

* thử mở trang chi tiết phòng "Single" từ <checkIn> đến <checkOut>
* kiểm tra hiển thị thông báo lỗi
* kiểm tra không hiển thị button "Reserve Now"
