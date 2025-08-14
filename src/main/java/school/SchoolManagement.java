package school;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "repository")
@EntityScan(basePackages = "entity")
@ComponentScan(basePackages = {"config", "controller", "service"})

public class SchoolManagement {

	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		
       return builder.sources(SchoolManagement.class);
    }
	public static void main(String[] args) {
		
		SpringApplication.run(SchoolManagement.class, args);

	}

}
