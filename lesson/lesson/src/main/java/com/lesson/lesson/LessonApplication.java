package com.lesson.lesson;

import com.lesson.lesson.models.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LessonApplication {

	public static void main(String[] args) {
		SpringApplication.run(LessonApplication.class, args);

		User user  = new User(1L, "Alina", "alina@gmail.com", "12345",
				3, true);
	}

}
