package com.cryptolearn.service;

import com.cryptolearn.dto.LoginRequestDTO;
import com.cryptolearn.dto.UserRequestDTO;
import com.cryptolearn.entity.User;
import com.cryptolearn.entity.Portfolio;
import com.cryptolearn.repository.UserRepository;
import com.cryptolearn.repository.PortfolioRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final PortfolioRepository portfolioRepository;

    public UserService(UserRepository userRepository,
                   BCryptPasswordEncoder passwordEncoder,
                   PortfolioRepository portfolioRepository) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.portfolioRepository = portfolioRepository;
    }

    public User registerUser(UserRequestDTO request) {

    User user = new User();
    User existingUser =
    userRepository.findByEmail(
        request.getEmail()
    );

if (existingUser != null) {

    throw new RuntimeException(
        "Email already registered"
    );
}
    user.setEmail(request.getEmail());


    user.setPassword(
        passwordEncoder.encode(request.getPassword())
    );

    user.setCreatedAt(LocalDateTime.now());

    User savedUser = userRepository.save(user);

    Portfolio portfolio = new Portfolio();

    portfolio.setUserId(savedUser.getUserId());

    portfolio.setCurrentBalance(200000.0);

    portfolioRepository.save(portfolio);

    return savedUser;
}

    public User loginUser(LoginRequestDTO request) {

        User user =
            userRepository.findByEmail(request.getEmail());

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        boolean isValid =
            passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
            );

        if (!isValid) {
            throw new RuntimeException("Invalid password");
        }

        user.setLastLoginAt(LocalDateTime.now());

        userRepository.save(user);

        return user;
    }
}