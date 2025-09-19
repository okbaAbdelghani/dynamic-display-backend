package com.askme.pakmanager;

import com.askme.pakmanager.model.Role;
import com.askme.pakmanager.model.User;
import com.askme.pakmanager.repository.RoleRepository;
import com.askme.pakmanager.repository.UserRepository;
import com.askme.pakmanager.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;

@SpringBootApplication
public class PakmanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(PakmanagerApplication.class, args);
	}


    @Bean
    CommandLineRunner seed(RoleRepository roleRepository, UserRepository userRepository) {
        return args -> {
            if (roleRepository.findByName("ADMIN").isEmpty())  {
                roleRepository.save(new Role(null,"ADMIN", null));
            }
            if (roleRepository.findByName("CUSTOMER").isEmpty())  {
                roleRepository.save(new Role(null,"CUSTOMER", null));
            }

            if (userRepository.findByEmail("admin@example.com").isEmpty())  {
                Role admin = roleRepository.findByName("ADMIN").get();
                User adminUser = new User();
                adminUser.setName("admin");
                adminUser.setEmail("admin@example.com");
                String hashed = new BCryptPasswordEncoder().encode("admin123");
                adminUser.setPassword(hashed);
                adminUser.setRoles(new HashSet<>());
                adminUser.getRoles().add(admin);
                userRepository.save(adminUser);
            }
        };
    }
}
