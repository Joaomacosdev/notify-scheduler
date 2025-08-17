package br.com.joao.notifyscheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling

public class  NotifyschedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotifyschedulerApplication.class, args);
	}

}
