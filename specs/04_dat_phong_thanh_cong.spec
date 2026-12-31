# Đặt phòng thành công

tags: S1, A2, ui, business, booking, create, success, R1, R2, R3, R4

* thiết lập phòng "Single" đã có booking từ "2027-03-10" đến "2027-03-15"

## Khi thông tin khách, ngày và phòng đều hợp lệ

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách

   |field    |value              |
   |---------|-------------------|
   |Firstname|Nguyen Van         |
   |Lastname |Anh                |
   |Email    |trainee@example.com|
   |Phone    |09012345678        |

* bấm button "Reserve Now"
* kiểm tra hiển thị "Booking Confirmed"
* kiểm tra ngày đã đặt từ "2027-03-20" đến "2027-03-22"
* kiểm tra trang Admin hiện booking của khách vừa nhập ở phòng "Single" từ "2027-03-20" đến "2027-03-22"
* kiểm tra lịch phòng "Single" chỉ có "1" booking "Unavailable" từ "2027-03-20" đến "2027-03-22"

## Khi thời gian lưu trú là một đêm

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-21"
* kiểm tra mục "£100 x 1 nights" trong Price Summary là "£100"
* kiểm tra mục "Total" trong Price Summary là "£140"
* nhập thông tin khách hợp lệ
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-21"

## Khi ngày nhận trùng ngày trả của khách trước

* mở form đặt phòng "Single" từ "2027-03-15" đến "2027-03-17"
* nhập thông tin khách hợp lệ
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-15" đến "2027-03-17"

## Khi ngày trả trùng ngày nhận của khách sau

* mở form đặt phòng "Single" từ "2027-03-08" đến "2027-03-10"
* nhập thông tin khách hợp lệ
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-08" đến "2027-03-10"

## Khi họ, tên, số điện thoại dài bằng mức tối thiểu

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* sửa ô "Firstname" thành chuỗi dài "3" ký tự
* sửa ô "Lastname" thành chuỗi dài "3" ký tự
* sửa ô "Phone" thành chuỗi dài "11" ký tự
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-22"

## Khi họ, tên, số điện thoại dài bằng mức tối đa

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* sửa ô "Firstname" thành chuỗi dài "18" ký tự
* sửa ô "Lastname" thành chuỗi dài "30" ký tự
* sửa ô "Phone" thành chuỗi dài "21" ký tự
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-22"

## Khi họ tên có dấu hoặc ký tự đặc biệt

   |firstname |lastname|
   |----------|--------|
   |Thúy      |Nguyễn  |
   |Anne-Marie|O'Brien |

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* sửa ô "Firstname" thành <firstname>
* sửa ô "Lastname" thành <lastname>
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-22"

## Khi nhập lại thông tin đã sai trước đó

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* sửa ô "Email" thành "abc"
* bấm button "Reserve Now"
* kiểm tra form hiển thị lỗi "must be a well-formed email address"
* sửa ô "Email" thành "trainee@example.com"
* bấm button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-22"

## Khi bấm Reserve Now hai lần liên tiếp

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ
* bấm hai lần liên tiếp button "Reserve Now"
* kiểm tra đặt phòng thành công ở phòng "Single" từ "2027-03-20" đến "2027-03-22"
* kiểm tra lịch phòng "Single" chỉ có "1" booking "Unavailable" từ "2027-03-20" đến "2027-03-22"

___
* xóa các booking do test tạo
