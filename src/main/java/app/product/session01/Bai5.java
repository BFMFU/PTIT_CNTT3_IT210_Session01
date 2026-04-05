package app.product.session01;

import app.product.session01.configure.AppConfig;
import app.product.session01.model.SystemConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Bai5 {

	public static void main(String[] args) {

		ApplicationContext context =
				new AnnotationConfigApplicationContext(AppConfig.class);

		SystemConfig config = context.getBean(SystemConfig.class);

		System.out.println("Chi nhánh: " + config.getBranchName());
		System.out.println("Giờ mở cửa: " + config.getOpeningHour());
	}
}