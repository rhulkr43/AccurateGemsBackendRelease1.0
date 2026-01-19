package com.pratham;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
@EnableAsync
public class LoginPanelApplication {

	@Value("${BASE_URL}")
	private  String BASE_URL;

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
	 @Bean                                       
	 public WebClient webClient(WebClient.Builder builder) {
		 return builder.baseUrl(BASE_URL) // optional base URL
                 .build();
	 }
	public static void main(String[] args) {
		SpringApplication.run(LoginPanelApplication.class, args);
	}
	
}
