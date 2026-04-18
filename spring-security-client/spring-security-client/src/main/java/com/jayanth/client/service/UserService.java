package com.jayanth.client.service;

import com.jayanth.client.entity.User;
import com.jayanth.client.entity.VerificationToken;
import com.jayanth.client.model.PasswordModel;
import com.jayanth.client.model.UserModel;

import java.util.Optional;

public interface UserService {
     User registerUser(UserModel userModel);

     void saveVerificationTokenForUser(String token, User user);

     String validateVerificationToken(String token);

     VerificationToken generateNewVerificationToken(String oldToken);


    User findByEmail(String email);

    void createPasswordResetTokenForUser(User user, String token);

    String validatePasswordResetToken(String token);

    Optional<User> getUserByPasswordResetToken(String token);

    void changePassword(User user, String newPassword);

    boolean checkIfValidOldPassword(User user, String oldPassword);
}
