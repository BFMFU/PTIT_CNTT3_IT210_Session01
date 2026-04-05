package app.product.session01;

public class Bai3 {
	/*
1. Input và Output
Input
username : tên tài khoản người chơi
foodName : tên món ăn (ví dụ: Mì xào bò)
quantity : số lượng món cần gọi
Ví dụ input:
username = "player01"
foodName = "Mì xào bò"
quantity = 1
Output
Kết quả trả về cho hệ thống:
Thành công: tạo đơn gọi món và trừ tiền tài khoản
Thất bại: trả thông báo lỗi
Các trường hợp lỗi:
Kho hết món ăn
Tài khoản không đủ tiền
Ví dụ output:
Order success: Mì xào bò đã được gửi tới máy player01
hoặc
Order failed: Mì xào bò đã hết trong kho
2. Thiết kế kiến trúc (Loose Coupling + Dependency Injection)
Các thành phần chính:
OrderFoodService
      │
 ┌────┴──────────────┐
 ▼                   ▼
InventoryRepository  UserAccountRepository
(Kiểm tra kho)       (Quản lý tiền người dùng)
OrderFoodService chỉ phụ thuộc vào interface của Repository
Spring tiêm dependency thông qua DI
Giảm phụ thuộc cứng giữa các module (Loose Coupling)
Ví dụ cấu trúc:
service
 └─ OrderFoodService
repository
 ├─ InventoryRepository
 └─ UserAccountRepository
3. Logic xử lý (các bước)
Quy trình khi người chơi gọi đồ ăn:
Nhận yêu cầu gọi món từ máy trạm
OrderFoodService gọi InventoryRepository để kiểm tra số lượng trong kho
Nếu số lượng = 0
→ trả lỗi "Món ăn đã hết"
Nếu còn hàng
→ lấy giá món ăn
OrderFoodService gọi UserAccountRepository để kiểm tra số dư tài khoản
Nếu số dư < giá món ăn
→ trả lỗi "Tài khoản không đủ tiền"
Nếu đủ tiền
Trừ tiền tài khoản
Giảm số lượng trong kho
Tạo đơn hàng
Trả kết quả Order thành công
4. Lưu đồ logic (dạng đơn giản)
Người dùng gọi món
        │
        ▼
Kiểm tra tồn kho
        │
   còn hàng?
   │       │
  Không    Có
   │        ▼
Thông báo  Kiểm tra số dư
  hết món       │
             đủ tiền?
            │        │
           Không     Có
            │        ▼
     Báo không đủ tiền
                     │
                     ▼
              Trừ tiền + tạo order
                     │
                     ▼
               Trả kết quả thành công
5. Kết luận
Giải pháp sử dụng Dependency Injection của Spring giúp:
Tách biệt Service và Repository
Giảm phụ thuộc cứng (Loose Coupling)
Dễ mở rộng và bảo trì hệ thống
Kiểm soát lỗi khi hết hàng hoặc tài khoản không đủ tiền.
*/
}
