package com.yurii.pavlenko;

/**
 * Demonstrating simple read-only access to a UserCard.
 */
public class SolutionApp {

    public static void main(String[] args) {
        // Create a new card for "Daniel"
        UserCard card = new UserCard("Daniel");

        // Access and print the owner's name using the getter
        System.out.println("User name: " + card.getUserName());
    }
}