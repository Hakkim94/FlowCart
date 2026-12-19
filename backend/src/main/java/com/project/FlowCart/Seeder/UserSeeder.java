package com.project.FlowCart.Seeder;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.project.FlowCart.entity.User;
import com.project.FlowCart.repository.UserRepository;

@Component
public class UserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserSeeder(UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        List<User> users = List.of(
            createUser("Arun", "Kumar", "arun@gmail.com", "9876543210", "CUSTOMER"),
            createUser("Rahul", "Sharma", "rahul@gmail.com", "9876543211", "CUSTOMER"),
            createUser("Priya", "Raj", "priya@gmail.com", "9876543212", "CUSTOMER"),
            createUser("Vikram", "Singh", "vikram@gmail.com", "9876543213", "CUSTOMER"),
            createUser("Sneha", "Patel", "sneha@gmail.com", "9876543214", "CUSTOMER"),
            createUser("Karthik", "Rajan", "karthik@gmail.com", "9876543215", "CUSTOMER"),
            createUser("Divya", "Mohan", "divya@gmail.com", "9876543216", "CUSTOMER"),
            createUser("Aakash", "Verma", "aakash@gmail.com", "9876543217", "CUSTOMER"),
            createUser("Meera", "Krishnan", "meera@gmail.com", "9876543218", "CUSTOMER"),
            createUser("Admin", "FlowCart", "admin@flowcart.com", "9876543219", "ADMIN")
        );

        for (User user : users) {
            if (userRepository.findByEmail(user.getEmail()).isEmpty() &&
                userRepository.findByPhoneNumber(user.getPhoneNumber()).isEmpty()) {

                userRepository.save(user);
}
        }

        System.out.println("User Seeder Completed!");
    }

    private User createUser(String firstName, String lastName,
                            String email, String phone, String role) {

        User user = new User();

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("User@123"));
        user.setPhoneNumber(phone);
        user.setRole(role);

        return user;
    }
}