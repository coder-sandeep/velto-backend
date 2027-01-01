package org.example.velto.service;

import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;

@Service
@AllArgsConstructor
public class OtpService {

    private final StringRedisTemplate redisTemplate;
    private final SecureRandom secureRandom = new SecureRandom();

    public String generateAndStoreOtp(String email) {

        String otp = String.format(
                "%06d",
                secureRandom.nextInt(1_000_000)
        );

        String key = "otp:" + email;

        redisTemplate.opsForValue().set(
                key,
                otp,
                Duration.ofMinutes(10)
        );

        return otp;
    }

    public boolean verifyOtp(String email, String enteredOtp) {

        String key = "otp:" + email;

        String storedOtp = redisTemplate.opsForValue().get(key);

        if (storedOtp == null) {
            return false;
        }

        if (!storedOtp.equals(enteredOtp)) {
            return false;
        }

        redisTemplate.delete(key);

        return true;
    }
}