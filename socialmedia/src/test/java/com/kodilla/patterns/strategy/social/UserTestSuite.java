package com.kodilla.patterns.strategy.social;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class UserTestSuite {

    User adam;
    User bob;
    User charlie;

    @BeforeEach
     void setup() {
        adam = new Millenials("Adam");
        bob = new YGeneration("Bob");
        charlie = new ZGeneration("Charlie");
    }

    @Test
    void testDefaultSharingStrategies() {
        String adamSharingPost = bob.sharePost("Adam post");
        String adamUse = adam.socialPublisher.share();
        System.out.println("Adam use: " + adamUse);

        String bobSharingPost = bob.sharePost("Bob post");
        String bobUse = bob.socialPublisher.share();
        System.out.println("Bob use: " + bobUse);

        String charlieSharingPost = charlie.sharePost("Charlie post");
        String charlieUse = charlie.socialPublisher.share();
        System.out.println("Charlie use: " + charlieUse);

        assertEquals("Adam post", adamSharingPost);
        assertEquals("Bob post", bobSharingPost);
        assertEquals("Charlie post", charlieSharingPost);
    }

    @Test
    void testIndividualSharingStrategy() {
        String adamUse = adam.socialPublisher.share();
        System.out.println("Adam use: " + adamUse);
        assertEquals("Facebook.com", adamUse);

        adam.socialPublisher = new TwitterPublisher();
        adamUse = adam.socialPublisher.share();
        System.out.println("Adam use: " + adamUse);
        assertNotEquals("Facebook.com", adamUse);
    }
}