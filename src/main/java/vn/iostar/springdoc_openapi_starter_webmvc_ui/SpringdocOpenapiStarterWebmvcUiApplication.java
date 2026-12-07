package vn.iostar.springdoc_openapi_starter_webmvc_ui;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import vn.iostar.config.StorageProperties;
import vn.iostar.service.IStorageService;

@SpringBootApplication(scanBasePackages = "vn.iostar")
@EntityScan(basePackages = "vn.iostar.entity")
@EnableJpaRepositories(basePackages = "vn.iostar.repository")
@EnableConfigurationProperties(StorageProperties.class)
public class SpringdocOpenapiStarterWebmvcUiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringdocOpenapiStarterWebmvcUiApplication.class, args);
    }

    @Bean
    CommandLineRunner init(IStorageService storageService) {
        return (args -> {
            storageService.init();
        });
    }
}