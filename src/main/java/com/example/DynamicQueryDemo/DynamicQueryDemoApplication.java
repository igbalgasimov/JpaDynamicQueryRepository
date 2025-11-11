package com.example.DynamicQueryDemo;


import com.beyt.jdq.jpa.annotation.EnableJpaDynamicQuery;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaDynamicQuery
@SpringBootApplication
public class DynamicQueryDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DynamicQueryDemoApplication.class, args);
	}

}
