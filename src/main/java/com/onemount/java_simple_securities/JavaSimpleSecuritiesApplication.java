package com.onemount.java_simple_securities;

import com.github.javafaker.Faker;
import com.onemount.java_simple_securities.application.enums.StatusEnums;
import com.onemount.java_simple_securities.domain.model.User;
import com.onemount.java_simple_securities.domain.repo.UserRepo;
import com.onemount.java_simple_securities.domain.repo.impl.BaseRepoImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.ArrayList;
import java.util.UUID;

@SpringBootApplication
@EnableJpaRepositories(
    basePackages = "com.onemount.java_simple_securities.domain.repo",
    repositoryBaseClass = BaseRepoImpl.class
)
public class JavaSimpleSecuritiesApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaSimpleSecuritiesApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UserRepo userRepo) {
        return args -> {
            if (userRepo.count() == 0) { // only seed if empty
                Faker faker = new Faker();
                var users = new ArrayList<User>();
                for (int i = 1; i <= 10000; i++) {
                    users.add(new User()
                            .setFullName(faker.name().fullName())
                            .setEmail(faker.internet().emailAddress() + i)
                            .setPhoneNumber(faker.phoneNumber().subscriberNumber(10))
                            .setPasswordHash(faker.internet().password())
                            .setImageUrl(faker.internet().avatar()));
                }
                userRepo.baseSaveAll(users, 50);
                userRepo.baseSave(new User()
                        .setFullName(faker.name().fullName())
                        .setEmail("abc@gmail.com")
                        .setPhoneNumber(faker.phoneNumber().phoneNumber())
                        .setPasswordHash(faker.internet().password())
                        .setImageUrl(faker.internet().avatar()));

                var user = userRepo.findByEmail("abc@gmail.com");

                System.out.println("✅ Seeded 10 random users into H2 database!");
            }
        };
    }
}
