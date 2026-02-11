package com.crio.coderhack;

import com.crio.coderhack.dto.UserRequest;
import com.crio.coderhack.model.User;
import com.crio.coderhack.repository.UserRepository;
import com.crio.coderhack.service.UserService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CoderhackApplicationTests {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    private static final String TEST_USER_ID = "test123";
    private static final String TEST_USERNAME = "test_user";

    @Test
    @Order(1)
    void testCreateUser() {
        UserRequest request = new UserRequest(TEST_USER_ID, TEST_USERNAME);
        User user = userService.createUser(request);
        assertEquals(TEST_USER_ID, user.getUserId());
        assertEquals(TEST_USERNAME, user.getUsername());
        assertEquals(0, user.getScore());
        assertTrue(user.getBadges().isEmpty());
    }

    @Test
    @Order(2)
    void testGetUserById() {
        User user = userService.getUserById(TEST_USER_ID);
        assertNotNull(user);
        assertEquals(TEST_USERNAME, user.getUsername());
    }

    @Test
    @Order(3)
    void testUpdateScoreAndBadges() {
        User updatedUser = userService.updateUserScore(TEST_USER_ID, 35);
        assertEquals(35, updatedUser.getScore());
        assertTrue(updatedUser.getBadges().contains("CODE_NINJA"));
        assertTrue(updatedUser.getBadges().contains("CODE_CHAMP"));
        assertFalse(updatedUser.getBadges().contains("CODE_MASTER"));
    }

    @Test
    @Order(4)
    void testGetAllUsersSorted() {
        userService.createUser(new UserRequest("user_low", "low_score"));
        userService.updateUserScore("user_low", 10);

        userService.createUser(new UserRequest("user_high", "high_score"));
        userService.updateUserScore("user_high", 80);

        List<User> users = userService.getAllUsersSortedByScore();
        for (int i = 0; i < users.size() - 1; i++) {
            assertTrue(users.get(i).getScore() <= users.get(i + 1).getScore());
        }
    }

    @Test
    @Order(5)
    void testDeleteUser() {
        userService.deleteUserById(TEST_USER_ID);
        assertFalse(userRepository.existsById(TEST_USER_ID));
    }

    @AfterAll
    static void cleanUp(@Autowired UserRepository userRepository) {
        userRepository.deleteAll();
    }
}
