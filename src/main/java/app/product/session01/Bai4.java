package app.product.session01;

public class Bai4 {
/*
	1. Mô tả bài toán

NotificationService cần gửi thông báo cho khách hàng qua Email và SMS, nên cần phụ thuộc vào:

EmailSender
SmsSender

Các dependency này sẽ được tiêm bằng Dependency Injection (DI) của Spring.

2. Hai giải pháp Dependency Injection
Tiêu chí	           Constructor Injection	                Field Injection
Cách hoạt động	       Dependency được truyền qua               Dependency được Spring tự tiêm trực tiếp vào field bằng @Autowired
						constructor khi tạo object
Mức độ an toàn	       Cao – đảm bảo dependency                 Thấp hơn – dependency có thể null nếu Spring không inject
						luôn tồn tại khi object được tạo
Khả năng test	       Dễ unit test vì có thể truyền            Khó test hơn vì phải dùng Spring context
						mock object vào constructor
Tính rõ ràng	       Dependency được thể hiện                 Dependency bị ẩn trong class, khó nhìn ra
						rõ trong constructor
Tính linh hoạt	       Có thể tạo object ngoài Spring	        Phụ thuộc hoàn toàn vào Spring
Khả năng xử lý lỗi
(ví dụ SMS service
mất kết nối)	       Dễ kiểm soát logic và                    Khó thay thế hoặc mock nhanh khi test lỗi
						thay thế implementation
3. Ví dụ minh họa
Constructor Injection
@Service
public class NotificationService {

    private final EmailSender emailSender;
    private final SmsSender smsSender;

    public NotificationService(EmailSender emailSender, SmsSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }
}
Field Injection
@Service
public class NotificationService {

    @Autowired
    private EmailSender emailSender;

    @Autowired
    private SmsSender smsSender;
}
4. Phân tích bẫy dữ liệu (SMS service bị đứt mạng)
Nếu dịch vụ SMS bị lỗi:
Hệ thống cần xử lý exception và vẫn có thể gửi Email thay thế
Khi test tình huống lỗi, ta cần mock SmsSender
Constructor Injection dễ mock dependency hơn, nên thuận lợi cho việc kiểm tra lỗi mạng.
5. Kết luận (giải pháp tối ưu)
Chọn: Constructor Injection
Lý do:
Đảm bảo dependency luôn tồn tại khi khởi tạo service
Dễ unit test và mock dịch vụ SMS khi bị lỗi mạng
Minh bạch dependency
Được Spring khuyến nghị sử dụng
Phù hợp với hệ thống Cyber Center cần ổn định, dễ bảo trì và xử lý lỗi dịch vụ bên ngoài.
*/
}
