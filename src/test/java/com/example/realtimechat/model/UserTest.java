package com.example.realtimechat.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserCreation() {
        User user = new User("testUser");

        assertEquals("testUser", user.getUsername());
        assertNotNull(user.getJoinedAt());
    }

    @Test
    void testDefaultConstructor() {
        User user = new User();
        assertNull(user.getUsername());
    }

    @Test
    void testSetters() {
        User user = new User();
        user.setUsername("newUser");

        assertEquals("newUser", user.getUsername());
    }
}

