package com.example.smarthub;

import java.util.HashMap;
import java.util.Map;

/**
 * Simulated local "database". No backend is needed (as allowed by the assignment).
 * A default account is hardcoded; new users added via Register live in memory.
 *
 * Demo login  ->  email: user@example.com   password: Pass@123
 */
public final class UserStore {

    public static class User {
        public final String name;
        public final String email;
        public String password;

        User(String name, String email, String password) {
            this.name = name;
            this.email = email;
            this.password = password;
        }
    }

    private static final Map<String, User> USERS = new HashMap<>();

    static {
        USERS.put("user@example.com", new User("AYESHA EMAN", "user@example.com", "Pass@123"));
    }

    private UserStore() { }

    private static String key(String email) {
        return email.trim().toLowerCase();
    }

    public static boolean exists(String email) {
        return USERS.containsKey(key(email));
    }

    /** @return false if the email is already registered. */
    public static boolean register(String name, String email, String password) {
        if (exists(email)) return false;
        USERS.put(key(email), new User(name.trim(), key(email), password));
        return true;
    }

    /** @return the matching user, or null when credentials are wrong. */
    public static User authenticate(String email, String password) {
        User u = USERS.get(key(email));
        return (u != null && u.password.equals(password)) ? u : null;
    }

    public static boolean updatePassword(String email, String newPassword) {
        User u = USERS.get(key(email));
        if (u == null) return false;
        u.password = newPassword;
        return true;
    }
}
