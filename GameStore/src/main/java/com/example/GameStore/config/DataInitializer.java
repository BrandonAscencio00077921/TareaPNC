package com.example.GameStore.config;

import com.example.GameStore.model.Platforms;
import com.example.GameStore.repositories.PlatformsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initPlatforms(PlatformsRepository platformsRepository){
        return args -> {
            if (platformsRepository.count() == 0) {

                List<Platforms> platforms = List.of(
                        new Platforms("PlayStation 5", "Sony"),
                        new Platforms("Xbox Series X", "Microsoft"),
                        new Platforms("Nintendo Switch", "Nintendo"),
                        new Platforms("PC", "Various"),
                        new Platforms("Mobile", "Various")
                );
                platformsRepository.saveAll(platforms);

            }
        };
    }


}
