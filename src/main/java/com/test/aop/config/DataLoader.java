package com.test.aop.config;

import com.test.aop.entity.Role;
import com.test.aop.entity.User;
import com.test.aop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        User u1 = new User("aijay", passwordEncoder.encode("123456"), Role.ROLE_ADMIN);
        User u2 = new User("vijay", passwordEncoder.encode("123456"), Role.ROLE_DEV);
        if(userRepository.findByUsername("aijay").isEmpty()){
            userRepository.save(u1);
        }

        if(userRepository.findByUsername("vijay").isEmpty()){
            userRepository.save(u2);
        }
    }
}
