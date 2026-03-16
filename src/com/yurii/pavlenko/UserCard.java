package com.yurii.pavlenko;

/**
 * Represents a secure digital business card.
 */
public class UserCard {
    // Encapsulated data
    private String userName;

    /**
     * Constructor for initial name assignment.
     */
    public UserCard(String name) {
        this.userName = name;
    }

    /**
     * Public getter to read the protected name.
     */
    public String getUserName() {
        return userName;
    }
}