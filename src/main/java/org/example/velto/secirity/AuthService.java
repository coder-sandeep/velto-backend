package org.example.velto.secirity;

import lombok.RequiredArgsConstructor;
import org.example.velto.dto.*;
import org.example.velto.entity.User;
import org.example.velto.repository.UserRespository;
import org.example.velto.service.EmailService;
import org.example.velto.service.JwtService;
import org.example.velto.service.OtpService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRespository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final OtpService otpService;
    private final EmailService emailService;

    public UserResponse signup(SignupRequest request) {

        Optional<User> foundUser = userRepository.findByEmail(request.getEmail());

        if (foundUser.isPresent() && foundUser.get().getEmailVerified()) {
            throw new RuntimeException("Email already registered");
        }

        User user = foundUser.orElseGet(User::new);

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        User savedUser = userRepository.save(user);

        String otp = otpService.generateAndStoreOtp(savedUser.getEmail());
        emailService.sendOtp(savedUser.getEmail(), otp);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail()
        );
    }

    public void verifyOtp(VerifyOtpRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getEmailVerified()) {
            throw new RuntimeException("Email already verified");
        }

        boolean isValid = otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        if (!isValid) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        user.setEmailVerified(true);

        userRepository.save(user);
    }

    public AuthResponse signIn(SigninRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!user.getEmailVerified()) {
            throw new RuntimeException("Please verify your email first");
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        //return JWT token
        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token, "Bearer");
    }
}
