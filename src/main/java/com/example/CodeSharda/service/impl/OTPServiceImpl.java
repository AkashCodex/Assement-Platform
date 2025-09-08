package com.example.CodeSharda.service.impl;

import com.example.CodeSharda.entity.UserEntity;
import com.example.CodeSharda.repository.UserServiceRepo;
import com.example.CodeSharda.service.OTPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OTPServiceImpl implements OTPService {

    private static final int TTL_SECONDS = 300; // 5 minutes

    private final Map<String, OtpEntry> otpCache = new ConcurrentHashMap<>();
    private final Random random = new Random();

    @Autowired
    private UserServiceRepo userRepo;

    // Simple holder for code + expiry
    private static class OtpEntry {
        final String code;
        final Instant expiresAt;
        OtpEntry(String code, Instant expiresAt) {
            this.code = code;
            this.expiresAt = expiresAt;
        }
    }

    @Override
    public void generateOtp(String mobile) {
        // Verify the user exists
        UserEntity user = userRepo.findByMobile(mobile)
                .orElseThrow(() -> new IllegalArgumentException("Mobile not registered"));

        // Generate 6-digit code
        String code = String.format("%06d", random.nextInt(1_000_000));
        Instant expiry = Instant.now().plusSeconds(TTL_SECONDS);
        otpCache.put(mobile, new OtpEntry(code, expiry));

        // TODO: integrate with your SMS gateway here
        System.out.printf("Sending OTP %s to %s (expires %s)%n", code, mobile, expiry);
    }


    @Override
    public boolean validateOtp(String mobile, String otp) {
        OtpEntry entry = otpCache.get(mobile);
        if (entry == null || Instant.now().isAfter(entry.expiresAt)) {
            otpCache.remove(mobile);
            return false;
        }
        boolean valid = entry.code.equals(otp);
        if (valid) {
            otpCache.remove(mobile);
            // Optionally: mark user as “verified”
            UserEntity user = userRepo.findByMobile(mobile).get();
            user.setVerified(true);
            userRepo.save(user);
        }
        return valid;
    }
}
