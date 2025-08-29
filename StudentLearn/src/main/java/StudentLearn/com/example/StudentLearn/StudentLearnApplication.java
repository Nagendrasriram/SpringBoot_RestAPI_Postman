package StudentLearn.com.example.StudentLearn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


// This annotation tells Spring Boot:
// 1. Enable auto-configuration
// 2. Enable component scanning (it will search @Component, @Service, @Repository, @Controller classes)
// 3. Mark this class as the main entry point
@SpringBootApplication
public class StudentLearnApplication {

	public static void main(String[] args)
	{

		SpringApplication.run(StudentLearnApplication.class, args);
		System.out.print("Hellio");
	}

}
