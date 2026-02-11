package com.crio.coderhack.service;

import com.crio.coderhack.dto.UserRequest;
import com.crio.coderhack.model.User;
import java.util.List;

public interface UserService {
    User createUser(UserRequest request);
    User getUserById(String userId);
    User updateUserScore(String userId, int score);
    void deleteUserById(String userId);
    List<User> getAllUsersSortedByScore();
}
