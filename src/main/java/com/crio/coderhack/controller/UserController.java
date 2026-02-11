package com.crio.coderhack.controller;

import com.crio.coderhack.dto.ScoreUpdateRequest;
import com.crio.coderhack.dto.UserRequest;
import com.crio.coderhack.model.User;
import com.crio.coderhack.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coderhack/api/v1/users")
public class UserController {

    @Autowired
    private UserService svc;

    @PostMapping
public ResponseEntity<User> createUser(@RequestBody UserRequest r) {
    return ResponseEntity.ok(svc.createUser(r));
}
 //comment

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId) {
        User u = svc.getUserById(userId);
        return (u != null) ? ResponseEntity.ok(u) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateScore(@PathVariable String userId,
                                            @RequestBody ScoreUpdateRequest request) {
        int score = request.getScore();
        if (score < 0 || score > 100) {
            return ResponseEntity.badRequest().build();
        }
        User u = svc.updateUserScore(userId, score);
        if (u == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(u);
    }

    @GetMapping
    public ResponseEntity<List<User>> list() {
        return ResponseEntity.ok(svc.getAllUsersSortedByScore());
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable String userId) {
        svc.deleteUserById(userId);
        return ResponseEntity.noContent().build();
    }
}
