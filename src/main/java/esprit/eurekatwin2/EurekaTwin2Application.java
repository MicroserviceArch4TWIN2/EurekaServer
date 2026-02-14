package esprit.eurekatwin2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EurekaTwin2Application {

	public static void main(String[] args) {
		SpringApplication.run(EurekaTwin2Application.class, args);
	}

}
