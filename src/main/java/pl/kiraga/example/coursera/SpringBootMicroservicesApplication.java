package pl.kiraga.example.coursera;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import pl.kiraga.example.coursera.module1.webservicejpa.UserEntity;
import pl.kiraga.example.coursera.module1.webservicejpa.UserService;
import pl.kiraga.example.coursera.utils.RandomStringGenerator;

import java.util.Random;

@SpringBootApplication
public class SpringBootMicroservicesApplication {

    // @Value("${spring.profiles.active}")
    // private String activeProfile;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootMicroservicesApplication.class, args);
    }

    /**
     * Generates DEV environment sample data
     */
    @Bean
    // instead of @ConditionalOnProperty(name = "spring.profiles.active", havingValue = "dev")
    // instead of @Value("${spring.profiles.active}")
    @Profile("dev")
    CommandLineRunner initUsers(UserService userService) {
        return args -> {
            for (int i = 0; i < new Random().nextInt(20, 50); i++) {
                String firstName = RandomStringGenerator.capitalizedAlphabetic(new Random().nextInt(3, 10));
                String lastName = RandomStringGenerator.capitalizedAlphabetic(new Random().nextInt(3, 15));
                String domain = RandomStringGenerator.alphabetic(new Random().nextInt(2, 20));
                String domainSuffix = RandomStringGenerator.alphabetic(new Random().nextInt(2, 5));
                UserEntity user = new UserEntity();
                user.setEmail(String.format("%s.%s@%s.%s", firstName, lastName, domain, domainSuffix));
                user.setName(String.format("%s %s", firstName, lastName));
                userService.save(user);
            }
        };
    }

}
