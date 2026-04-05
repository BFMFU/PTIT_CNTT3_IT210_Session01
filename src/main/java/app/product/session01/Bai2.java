package app.product.session01;

public class Bai2 {
//	Trong Spring, Bean mặc định có scope là Singleton, nghĩa là chỉ có một instance duy nhất của PlaySession trong toàn bộ ứng dụng.
//	Vì PlaySession được khai báo:
//	@Component
//	public class PlaySession {
//	nên tất cả các máy trạm đều dùng chung một đối tượng PlaySession.
//	Khi máy số 01 gọi addTime(), biến playTime sẽ tăng và máy số 02 cũng đọc cùng giá trị đó, dẫn đến mọi máy cùng dùng chung bộ đếm thời gian.
//	Do đó xảy ra hiện tượng một máy chơi nhưng các máy khác cũng bị trừ tiền, vì Bean Singleton chia sẻ trạng thái cho toàn hệ thống.
}
