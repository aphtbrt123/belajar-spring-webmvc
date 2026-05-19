package programmerzamannow.webmvc;

import org.apache.hc.core5.util.Timeout;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@SpringBootApplication
@ServletComponentScan
public class BelajarSpringWebMvcApplication {

	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder) {
		HttpComponentsClientHttpRequestFactory factory =
				new HttpComponentsClientHttpRequestFactory();

		factory.setConnectTimeout(Duration.ofSeconds(2L));
		factory.setReadTimeout(Duration.ofSeconds(2L));

		return builder
				.requestFactory(() -> factory)
				.build();
	}


	public static void main(String[] args) {
		SpringApplication.run(BelajarSpringWebMvcApplication.class, args);
	}

}
