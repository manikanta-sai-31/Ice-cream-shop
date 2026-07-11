package com.mani.catalog.config;

import com.mani.catalog.model.IceCream;
import com.mani.catalog.repository.IceCreamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(IceCreamRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new IceCream("Vanilla Dream", "Vanilla", 4.50, 10));
                repository.save(new IceCream("Choco Chunk", "Chocolate", 5.00, 5));
                System.out.println("Sample ice cream flavors loaded into the database!");
            }
        };
    }
}