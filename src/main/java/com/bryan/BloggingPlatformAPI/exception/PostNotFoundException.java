package com.bryan.BloggingPlatformAPI.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(int id) {
        super("Post with id " + id + " does not exist");
    }
}
