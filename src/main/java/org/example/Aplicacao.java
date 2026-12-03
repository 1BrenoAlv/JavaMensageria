package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableCaching
public class Aplicacao {
    @Bean
    CacheManager gerenciadorCache() {
        return new ConcurrentMapCacheManager("produtos");
    }

    public static void main(String[] args) {
        SpringApplication.run(Aplicacao.class, args);
    }
}
