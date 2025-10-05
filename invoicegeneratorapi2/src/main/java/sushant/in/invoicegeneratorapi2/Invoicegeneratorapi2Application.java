package sushant.in.invoicegeneratorapi2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class Invoicegeneratorapi2Application {

	public static void main(String[] args) {
		SpringApplication.run(Invoicegeneratorapi2Application.class, args);
	}

}
