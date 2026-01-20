package com.example.VHS.config;

import com.example.VHS.model.User;
import com.example.VHS.model.VHS;
import com.example.VHS.repository.UserRepository;
import com.example.VHS.repository.VhsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               VhsRepository vhsRepository) {

        return args -> {

            User user1 = new User("Alice", "alice@demo.com");
            User user2 = new User("Bob", "bob@demo.com");

            userRepository.save(user1);
            userRepository.save(user2);

            VHS vhs1 = new VHS("The Matrix", "Sci-Fi", 1999);
            VHS vhs2 = new VHS("Jurassic Park", "Adventure", 1993);
            VHS vhs3 = new VHS("Back to the Future", "Sci-Fi", 1985);

            vhsRepository.save(vhs1);
            vhsRepository.save(vhs2);
            vhsRepository.save(vhs3);
        };
    }
}
