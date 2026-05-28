Phần 1 – Lý thuyết
So sánh POST và PUT
        Tiêu chí	            POST	                        PUT
    Mục đích	        Tạo mới tài nguyên	        Cập nhật hoặc thay thế tài nguyên
    Idempotent	        Không	                    Có
    Gửi nhiều lần	    Tạo nhiều tài nguyên mới	Kết quả vẫn như cũ
    Khi nào dùng	    Tạo dữ liệu mới	            Update dữ liệu đã tồn tại
    Server sinh ID	    Thường có	                Thường client biết ID trước

Idempotent là gì?
Một request được gọi là idempotent khi:
Gửi nhiều lần vẫn cho cùng một kết quả trên server

Đồng nghiệp A nói: 'Dùng PUT /api/v1/orders vì chúng ta đang đưa dữ liệu lên server.'
Đồng nghiệp B phản bác: 'Phải dùng POST /api/v1/orders vì chúng ta đang tạo tài nguyên mới.'

Đồng nghiệp nào đúng?
Đồng nghiệp B đúng.
Vì bài toán yêu cầu:
Tạo đơn hàng mới
Server tự sinh orderId
Client không biết ID trước

Nên phải dùng:
POST /api/v1/orders