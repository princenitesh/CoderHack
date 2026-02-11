package com.crio.coderhack.service.impl;

import com.crio.coderhack.dto.UserRequest;
import com.crio.coderhack.model.User;
import com.crio.coderhack.repository.UserRepository;
import com.crio.coderhack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Override
    public User createUser(UserRequest r) {
        User u = new User(r.getUserId(), r.getUsername());
        return repo.save(u);
    }

    @Override
    public User getUserById(String id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public User updateUserScore(String id, int score) {
        User user = getUserById(id);
        if (user == null) return null;

        user.setScore(score);
        Set<String> badges = new LinkedHashSet<>();
        if (user.getBadges() != null) {
            badges.addAll(user.getBadges());
        }

        if (score >= 1) badges.add("CODE_NINJA");
        if (score >= 30) badges.add("CODE_CHAMP");
        if (score >= 60) badges.add("CODE_MASTER");

        // Ensure max 3 unique badges
        List<String> finalBadges = new ArrayList<>(badges);
        user.setBadges(finalBadges.subList(0, Math.min(3, finalBadges.size())));

        return repo.save(user);
    }

    @Override
    public void deleteUserById(String id) {
        repo.deleteById(id);
    }

    @Override
    public List<User> getAllUsersSortedByScore() {
        List<User> all = repo.findAll();
        all.sort(Comparator.comparingInt(User::getScore)); // ASCENDING
        return all;
    }
}
