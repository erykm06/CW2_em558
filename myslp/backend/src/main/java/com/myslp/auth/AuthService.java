package com.myslp.auth;

import com.myslp.customer.Customer;
import com.myslp.customer.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AccountRepository accountRepository, CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegisterRequest registerRequest) {
        if (accountRepository.existsByEmail(registerRequest.email())) {
            throw new EmailUsedException();
        }
        String passwordHash = passwordEncoder.encode(registerRequest.password());

        Account account = new Account(registerRequest.email(), passwordHash, Role.CUSTOMER);
        accountRepository.save(account);

        Customer customer = new Customer(registerRequest.fullName(), registerRequest.address(),
                                         registerRequest.postcode(), registerRequest.propertyType(), account);
        customerRepository.save(customer);
    }
}
