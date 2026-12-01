package advent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// TODO: when AocProperties becomes a @ConfigurationProperties record,
//       add @ConfigurationPropertiesScan here so Spring finds it.
@SpringBootApplication
public class CodeAdvent2026Application {

	public static void main(String[] args) {
		SpringApplication.run(CodeAdvent2026Application.class, args);
	}

}
