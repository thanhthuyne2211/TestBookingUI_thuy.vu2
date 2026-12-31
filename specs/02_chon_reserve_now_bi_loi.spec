# Chọn Reserve Now bị lỗi

tags: S2, A2, ui, business, booking, validation, fail, R3, R4

* mở form đặt phòng "Single" từ "2027-03-20" đến "2027-03-22"
* nhập thông tin khách hợp lệ

## Khi để trống họ, tên, email hoặc số điện thoại

   |field    |error                        |
   |---------|-----------------------------|
   |Firstname|Firstname should not be blank|
   |Lastname |Lastname should not be blank |
   |Email    |must not be empty            |
   |Phone    |must not be empty            |

* xóa nội dung ô <field>
* bấm button "Reserve Now"
* kiểm tra form hiển thị lỗi <error>
* kiểm tra vẫn ở form và nhập lại được
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi để trống tất cả các ô

* xóa nội dung ô "Firstname"
* xóa nội dung ô "Lastname"
* xóa nội dung ô "Email"
* xóa nội dung ô "Phone"
* bấm button "Reserve Now"
* kiểm tra form hiển thị lỗi "Firstname should not be blank"
* kiểm tra form hiển thị lỗi "Lastname should not be blank"
* kiểm tra form hiển thị lỗi "must not be empty"
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi họ, tên, email hoặc số điện thoại chỉ có khoảng trắng

   |field    |length|note                          |
   |---------|------|------------------------------|
   |Firstname|5     |Đủ độ dài, chỉ có khoảng trắng|
   |Lastname |5     |Đủ độ dài, chỉ có khoảng trắng|
   |Email    |5     |Chỉ có khoảng trắng           |
   |Phone    |11    |Đủ độ dài, chỉ có khoảng trắng|

* sửa ô <field> thành <length> khoảng trắng
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi email sai định dạng

   |email       |
   |------------|
   |abc         |
   |abc@        |
   |@example.com|

* sửa ô "Email" thành <email>
* bấm button "Reserve Now"
* kiểm tra form hiển thị lỗi "must be a well-formed email address"
* kiểm tra vẫn ở form và nhập lại được
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi họ, tên hoặc số điện thoại sai độ dài

   |field    |length|error                         |
   |---------|------|------------------------------|
   |Firstname|2     |size must be between 3 and 18 |
   |Firstname|19    |size must be between 3 and 18 |
   |Lastname |2     |size must be between 3 and 30 |
   |Lastname |31    |size must be between 3 and 30 |
   |Phone    |10    |size must be between 11 and 21|
   |Phone    |22    |size must be between 11 and 21|

* sửa ô <field> thành chuỗi dài <length> ký tự
* bấm button "Reserve Now"
* kiểm tra form hiển thị lỗi <error>
* kiểm tra vẫn ở form và nhập lại được
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

## Khi số điện thoại có chữ

* sửa ô "Phone" thành "0901234567a"
* bấm button "Reserve Now"
* kiểm tra hiển thị thông báo lỗi
* kiểm tra lịch phòng "Single" còn trống từ "2027-03-20" đến "2027-03-22"

___
* xóa các booking do test tạo
