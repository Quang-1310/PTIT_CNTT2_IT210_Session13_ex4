Đối tượng thao tác
HQL: Entity và các thuộc tính của nó trong Java.
Native Query: Bảng và các cột trong Database.

Tính phụ thuộc DB
HQL: Độc lập: Một câu HQL có thể chạy trên MySQL, Oracle, PostgreSQL mà không cần sửa
Native Query: Phụ thuộc: Câu lệnh phải tuân theo cú pháp riêng của từng loại DB

Cú pháp
HQL: Viết với các class
Native Query: viết với các cột trong db

Tính an toàn
HQL: Cao hơn vì Hibernate kiểm tra được tên thuộc tính ngay khi ứng dụng khởi chạy.
Native Query: Thấp hơn vì Hibernate chỉ gửi chuỗi String xuống DB, nếu sai tên cột thì chỉ khi chạy lệnh đó mới báo lỗi.

Hiệu năng
HQL: Thấp hơn một chút do mất công "dịch" từ HQL sang SQL.
Native Query: Tối ưu nhất vì gửi lệnh trực tiếp xuống DB xử lý.

Tại sao HQL lại giúp mã nguồn an toàn hơn khi cấu hình Database thay đổi?
HQL làm việc với các thuộc tính trong class
Khi bạn dùng HQL, Hibernate sẽ thực hiện "quét" các câu truy vấn ngay khi ứng dụng Start. Nếu ta gõ sai tên thuộc tính Hibernate sẽ báo lỗi ngay lập tức