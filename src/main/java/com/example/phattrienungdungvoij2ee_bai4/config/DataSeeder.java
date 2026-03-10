package com.example.phattrienungdungvoij2ee_bai4.config;

import com.example.phattrienungdungvoij2ee_bai4.model.Account;
import com.example.phattrienungdungvoij2ee_bai4.model.Role;
import com.example.phattrienungdungvoij2ee_bai4.repository.AccountRepository;
import com.example.phattrienungdungvoij2ee_bai4.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Seed Roles
        Role adminRole = findOrCreateRole("ADMIN");
        Role userRole = findOrCreateRole("USER");

        // Seed Admin Account
        if (accountRepository.findByLoginName("admin").isEmpty()) {
            Account admin = new Account("admin", passwordEncoder.encode("admin"));
            admin.setRoles(Set.of(adminRole));
            accountRepository.save(admin);
        }

        // Seed User Account
        if (accountRepository.findByLoginName("user1").isEmpty()) {
            Account user1 = new Account("user1", passwordEncoder.encode("user1"));
            user1.setRoles(Set.of(userRole));
            accountRepository.save(user1);
        }
    }

    private Role findOrCreateRole(String roleName) {
        Optional<Role> roleOpt = roleRepository.findByName(roleName);
        if (roleOpt.isPresent()) {
            return roleOpt.get();
        }
        return roleRepository.save(new Role(roleName));
    }
}
