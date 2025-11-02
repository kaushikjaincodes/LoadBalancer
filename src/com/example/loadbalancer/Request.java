package com.example.loadbalancer;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents an incoming client request.
 * Each request has a unique ID to track its journey through the system.
 */
public class Request {
    private static final AtomicInteger idGenerator = new AtomicInteger(0);
    private final int id;

    /**
     * Constructs a new Request with a unique, auto-incremented ID.
     */
    public Request() {
        this.id = idGenerator.incrementAndGet();
    }

    /**
     * Gets the unique ID of the request.
     * @return The request ID.
     */
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Request-" + id;
    }
}
