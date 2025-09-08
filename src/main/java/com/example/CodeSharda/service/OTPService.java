package com.example.CodeSharda.service;

public interface OTPService {
    /** Generate & send an OTP for the given mobile. */
    void generateOtp(String mobile);

    /** Validate the OTP; returns true if it matches & is unexpired. */
    boolean validateOtp(String mobile, String otp);
}
