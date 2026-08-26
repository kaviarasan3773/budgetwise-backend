package com.kaviarasan.budgetwise.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kaviarasan.budgetwise.dto.ProfileResponse;
import com.kaviarasan.budgetwise.dto.UpdateProfileRequest;
import com.kaviarasan.budgetwise.entity.User;
import com.kaviarasan.budgetwise.repository.UserRepository;
import com.kaviarasan.budgetwise.security.SecurityUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private SecurityUtil securityUtil;


    public ProfileResponse getProfile() {

        User currentUser =
                securityUtil.getCurrentLoggedInUser();

        return new ProfileResponse(
                currentUser.getUserId(),
                currentUser.getUserName(),
                currentUser.getEmail(),
                currentUser.getRole(),
                currentUser.getStatus(),
                currentUser.getCreatedDate()
        );
    }


    public ProfileResponse updateProfile(
            UpdateProfileRequest request) {

        User currentUser =
                securityUtil.getCurrentLoggedInUser();

        if (request.getUserName() == null
                || request.getUserName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "User Name is required"
            );
        }

        currentUser.setUserName(
                request.getUserName().trim()
        );

        userRepo.save(currentUser);

        return new ProfileResponse(
                currentUser.getUserId(),
                currentUser.getUserName(),
                currentUser.getEmail(),
                currentUser.getRole(),
                currentUser.getStatus(),
                currentUser.getCreatedDate()
        );
    }
}