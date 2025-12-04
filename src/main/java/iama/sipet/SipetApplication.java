package iama.sipet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SipetApplication {

	public static void main(String[] args) {
		SpringApplication.run(SipetApplication.class, args);
		System.out.println("🚀 Alma Viajera API iniciada correctamente");
		System.out.println("📖 Documentación: http://localhost:8080/swagger-ui.html");
	}

}
