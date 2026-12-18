package com.example.bank_backend.seeder;

import com.example.bank_backend.entity.Account;
import com.example.bank_backend.entity.AccountStatus;
import com.example.bank_backend.entity.Role;
import com.example.bank_backend.entity.User;
import com.example.bank_backend.repository.AccountRepository;
import com.example.bank_backend.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DummyDataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DummyDataSeeder.class);

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public DummyDataSeeder(UserRepository userRepository,
                           AccountRepository accountRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedAdminUser();
    }

    private void seedAdminUser() {
        String adminEmail = "admin@bank.com";

        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setFullName("System Admin");
            admin.setEmail(adminEmail);
            admin.setPhoneNumber("+919999999999");
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRole(Role.ROLE_ADMIN);
            admin.setPhoneVerified(true);
            admin.setActive(true);

            User savedAdmin = userRepository.save(admin);

            // Create a system reserve account for the bank/admin
            Account adminAccount = new Account();
            adminAccount.setAccountNumber("100000000001");
            adminAccount.setBalance(1000000.0);
            adminAccount.setStatus(AccountStatus.ACTIVE);
            adminAccount.setUser(savedAdmin);

            accountRepository.save(adminAccount);

            log.info("DummyDataSeeder: Default admin created (email: admin@bank.com / pass: Admin@123)");
        } else {
            log.info("DummyDataSeeder: Admin account already exists. Skipping seed.");
        }
    }
}