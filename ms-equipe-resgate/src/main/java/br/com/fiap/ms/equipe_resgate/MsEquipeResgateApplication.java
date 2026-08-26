package br.com.fiap.ms.equipe_resgate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MsEquipeResgateApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsEquipeResgateApplication.class, args);
	}

}
