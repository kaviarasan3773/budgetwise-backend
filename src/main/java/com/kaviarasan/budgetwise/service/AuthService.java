package com.kaviarasan.budgetwise.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.kaviarasan.budgetwise.dto.ChangePasswordRequest;
import com.kaviarasan.budgetwise.dto.ForgotPasswordRequest;
import com.kaviarasan.budgetwise.dto.LoginRequest;
import com.kaviarasan.budgetwise.dto.RegisterRequest;
import com.kaviarasan.budgetwise.dto.ResetPasswordRequest;
import com.kaviarasan.budgetwise.entity.User;
import com.kaviarasan.budgetwise.exception.EmailAlreadyExistsException;
import com.kaviarasan.budgetwise.exception.InvalidCredentialsException;
import com.kaviarasan.budgetwise.exception.UserInactiveException;
import com.kaviarasan.budgetwise.repository.UserRepository;
import com.kaviarasan.budgetwise.security.JwtUtil;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	// default security in spring security
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	@Autowired
	private EmailService emailService;
	
	public String registerUser(RegisterRequest request) {

	    if (userRepo.existsByEmail(request.getEmail())) {
	        throw new EmailAlreadyExistsException("Email already registered.");
	    }

	    User user = new User();

	    user.setUserName(request.getUserName());
	    user.setEmail(request.getEmail());
	    user.setPassword(encoder.encode(request.getPassword()));
	    user.setRole("USER");
	    user.setStatus("ACTIVE");
	    user.setCreatedDate(LocalDateTime.now());

	    userRepo.save(user);

	    // Automatically log the user in after successful registration
	    return jwtUtil.generateToken(user.getEmail());
	}

    public String validateUser(LoginRequest request) {
    	
    	Optional<User> optionalUser = userRepo.findByEmail(request.getEmail());
    	if(optionalUser.isEmpty())
    		throw new InvalidCredentialsException("Invalid Email or Password");
    	
    	User user = optionalUser.get();
    	
    	boolean passwordMatch = encoder.matches(request.getPassword(), user.getPassword());
    	if(!passwordMatch)
    		throw new InvalidCredentialsException("Invalid Email or Password");
    	
    	if(!"ACTIVE".equalsIgnoreCase(user.getStatus()))
    		throw new UserInactiveException("User Account Is Inactive"); ;
    	
    	return jwtUtil.generateToken(user.getEmail());
    }
    
    public String forgotPassword(
            ForgotPasswordRequest request) {

        Optional<User> optionalUser =
                userRepo.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {

            return "If the email is registered, a password reset link has been sent.";
        }

        User user = optionalUser.get();

        SecureRandom secureRandom =
                new SecureRandom();

        byte[] tokenBytes = new byte[32];

        secureRandom.nextBytes(tokenBytes);

        String resetToken =
                Base64.getUrlEncoder()
                        .withoutPadding()
                        .encodeToString(tokenBytes);

        user.setResetToken(resetToken);

        user.setResetTokenExpiry(
                LocalDateTime.now().plusMinutes(15)
        );

        userRepo.save(user);

        String resetLink =
                "http://localhost:5173/reset-password?token="
                + resetToken;

        emailService.sendPasswordResetEmail(
                user.getEmail(),
                resetLink
        );

        return "If the email is registered, a password reset link has been sent.";
    }
    
    public String resetPassword(
            ResetPasswordRequest request) {

        Optional<User> optionalUser =
                userRepo.findByResetToken(
                        request.getToken()
                );


        if (optionalUser.isEmpty()) {

            throw new InvalidCredentialsException(
                    "Invalid or expired password reset token."
            );
        }


        User user = optionalUser.get();


        if (user.getResetTokenExpiry() == null ||
            user.getResetTokenExpiry()
                .isBefore(LocalDateTime.now())) {

            throw new InvalidCredentialsException(
                    "Invalid or expired password reset token."
            );
        }


        user.setPassword(
                encoder.encode(
                        request.getNewPassword()
                )
        );


        user.setResetToken(null);

        user.setResetTokenExpiry(null);


        userRepo.save(user);


        return "Password reset successful.";
    }
    
    public String changePassword(ChangePasswordRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Optional<User> optionalUser =
                userRepo.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new InvalidCredentialsException(
                    "User not found."
            );
        }

        User user = optionalUser.get();

        // Check current password
        if (!encoder.matches(
                request.getCurrentPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Current password is incorrect."
            );
        }

        // Check new and confirm password
        if (!request.getNewPassword()
                .equals(request.getConfirmPassword())) {

            throw new IllegalArgumentException(
                    "New password and confirm password do not match."
            );
        }

        // Basic password validation
        if (request.getNewPassword().length() < 4) {

            throw new IllegalArgumentException(
                    "New password must be at least 4 characters."
            );
        }

        // Prevent same password
        if (encoder.matches(
                request.getNewPassword(),
                user.getPassword())) {

            throw new IllegalArgumentException(
                    "New password must be different from the current password."
            );
        }

        user.setPassword(
                encoder.encode(request.getNewPassword())
        );

        userRepo.save(user);

        return "Password changed successfully.";
    }
}