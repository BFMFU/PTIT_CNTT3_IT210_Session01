package app.product.session01;

public class Bai1 {
//	Đoạn code sai: this.gateway = new InternalPaymentGateway();
//	Dòng này làm RechargeService tự khởi tạo InternalPaymentGateway, tạo ra phụ thuộc chặt (tight coupling) giữa hai lớp.
//	Theo nguyên lý IoC (Inversion of Control), service không nên tự tạo dependency mà nên nhận từ bên ngoài (inject).
//	Vì bị hard-code nên khi muốn thêm cổng thanh toán như MoMo hoặc ZaloPay, phải sửa code của RechargeService, làm hệ thống kém linh hoạt và khó bảo trì.
}
