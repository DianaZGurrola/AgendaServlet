package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AgendaDianaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendaDianaApplication.class, args);
	}
    @Bean
    public ServletRegistrationBean<MiServetel> miServletRegistration() {
        return new ServletRegistrationBean<>(new MiServetel(), "/holicrayoli");
    }

    @Bean
    public ServletRegistrationBean<MiServetel2> miServlet2Registration() {
        return new ServletRegistrationBean<>(new MiServetel2(), "/holiravioli");
    }
}

