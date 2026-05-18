Lỗi 1 – Sai HTTP Method
Khai báo sai: @PostMapping("/products/{productId}")
POST được thiết kế để tạo mới tài nguyên, không phải để cập nhật. Khi client muốn cập nhật toàn bộ một sản phẩm đã tồn tại, 
phải dùng PUT hoặc PATCH. Trong trường hợp này, nghiệp vụ yêu cầu "cập nhật toàn bộ thông tin" nên phải dùng @PutMapping. 
Dùng POST cho cập nhật vi phạm chuẩn REST và gây nhầm lẫn cho người dùng API.

--> Thay @PostMapping bằng @PutMapping.

Lỗi 2 – URL không nhất quán với tham số nhận vào
Khai báo: @PostMapping("/products/{productId}") nhưng bên trong không sử dụng @PathVariable nào?
Giải thích:
Quên khai báo @PathVariable tham số productId trong method, thì Spring sẽ không biết lấy giá trị từ URL để gán vào đâu.

Nếu viết đúng cú pháp @PathVariable String productId thì:
PUT yêu cầu ID nằm trên URL ({productId}) để xác định tài nguyên cần cập nhật.

Đồng thời, @RequestBody Product p chứa dữ liệu mới để cập nhật.
→ Hai nguồn dữ liệu này cần được xử lý riêng: ID lấy từ URL, dữ liệu mới lấy từ body. Nếu vô tình lấy ID từ body của Product 
(trong class Product cũng có trường productId) mà không đối chiếu với ID trên URL, có thể dẫn đến lỗi nghiệp vụ: 
cập nhật nhầm sản phẩm hoặc bỏ qua ID trên URL.

--> Sai annotation method (@PostMapping thay vì @PutMapping).