package com.example.chatapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class UserAuthTest {

    @Test
    public void validUsernameShouldPass() {
        UserAuth auth = new UserAuth();
        assertTrue(auth.isUsernameValid("ab_1"));
    }

    @Test
    public void invalidUsernameShouldFail() {
        UserAuth auth = new UserAuth();
        assertFalse(auth.isUsernameValid("abcdef"));
    }

    @Test
    public void validPasswordShouldPass() {
        UserAuth auth = new UserAuth();
        assertTrue(auth.isPasswordValid("Test@123"));
    }

    @Test
    public void invalidPasswordShouldFail() {
        UserAuth auth = new UserAuth();
        assertFalse(auth.isPasswordValid("12345"));
    }

    @Test
    public void validPhoneShouldPass() {
        UserAuth auth = new UserAuth();
        assertTrue(auth.isPhoneValid("+27838968976"));
    }

    @Test
    public void invalidPhoneShouldFail() {
        UserAuth auth = new UserAuth();
        assertFalse(auth.isPhoneValid("08123"));
    }

    @Test
    public void signupShouldWork() {
        UserAuth auth = new UserAuth();

        String response = auth.signUp("ab_1", "Test@123", "+27838968976");

        assertEquals("Account created successfully.", response);
    }

    @Test
    public void loginShouldPass() {
        UserAuth auth = new UserAuth();

        auth.signUp("ab_1", "Test@123", "+27838968976");

        assertTrue(auth.signIn("ab_1", "Test@123"));
    }

    @Test
    public void loginShouldFail() {
        UserAuth auth = new UserAuth();

        auth.signUp("ab_1", "Test@123", "+27838968976");

        assertFalse(auth.signIn("ab_1", "Wrong1!"));
    }

    @Test
    public void successMessageShouldDisplay() {
        UserAuth auth = new UserAuth();

        String text = auth.displayLoginMessage(true, "ab_1");

        assertTrue(text.contains("Welcome back"));
    }

    @Test
    public void failureMessageShouldDisplay() {
        UserAuth auth = new UserAuth();

        String text = auth.displayLoginMessage(false, "ab_1");

        assertEquals("Login unsuccessful. Please check your details.", text);
    }
}