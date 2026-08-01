package e_commerce.codes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class CodesApplication {

	public static void main(String[] args) {
		SpringApplication.run(CodesApplication.class, args);
	}

}
