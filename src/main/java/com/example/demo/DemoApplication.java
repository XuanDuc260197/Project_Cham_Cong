package com.example.demo;

import com.example.demo.Service.GreetingService;
//import org.apache.catalina.core.ApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(DemoApplication.class, args);
		GreetingService service = ctx.getBean(GreetingService.class);
		System.out.println(service.greet());
		System.out.println("tong so beam: "+ ctx.getBeanDefinitionCount());
	}
}
