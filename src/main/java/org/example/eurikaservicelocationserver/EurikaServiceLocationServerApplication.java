package org.example.eurikaservicelocationserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurikaServiceLocationServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurikaServiceLocationServerApplication.class, args);
    }

}
