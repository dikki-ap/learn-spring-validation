package dikki_dev.learn_spring_validation;

import dikki_dev.learn_spring_validation.properties.DatabaseProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({
        DatabaseProperties.class
})
public class LearnSpringValidationApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearnSpringValidationApplication.class, args);
	}

}
