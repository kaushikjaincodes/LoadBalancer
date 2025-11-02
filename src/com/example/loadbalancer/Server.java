package com.example.loadbalancer;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents a backend server that processes requests.
 * Each server runs in its own thread and processes requests sequentially.
 */
public class Server implements Runnable {
    private final String name;
    private final AtomicInteger activeConnections = new AtomicInteger(0);
    private volatile boolean isRunning = true;
    private Request currentRequest = null;

    /**
     * Constructs a new Server with a given name.
     * @param name The name of the server (e.g., "Server-1").
     */
    public Server(String name) {
        this.name = name;
    }

    /**
     * Processes an incoming request.
     * Simulates work by sleeping for a short duration.
     * @param request The request to be processed.
     */
    public void processRequest(Request request) {
        this.currentRequest = request;
        activeConnections.incrementAndGet();
        System.out.println(name + " started processing " + request + ". Active Connections: " + activeConnections.get());
        try {
            // Simulate processing time
            Thread.sleep((long) (Math.random() * 1000) + 500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(name + " was interrupted while processing " + request);
        } finally {
            System.out.println(name + " finished processing " + request + ". Active Connections: " + activeConnections.get());
            activeConnections.decrementAndGet();
            this.currentRequest = null;
        }
    }

    /**
     * The main loop for the server thread. This method is intended to be run by an ExecutorService.
     * In this simulation, the processing is triggered by the LoadBalancer, so this run method
     * is kept simple. For a more advanced simulation with an internal queue, this would be more complex.
     */
    @Override
    public void run() {
        // In this simulation, the LoadBalancer directly invokes processRequest.
        // A more advanced server might have its own internal queue and loop here.
        // For now, this thread represents the server's availability.
        while(isRunning) {
            // Keep the server thread alive.
            try {
                Thread.sleep(100); // Idle sleep
            } catch (InterruptedException e) {
                isRunning = false;
                Thread.currentThread().interrupt();
            }
        }
    }


    /**
     * Gets the number of currently active connections (requests being processed).
     * @return The number of active connections.
     */
    public int getActiveConnections() {
        return activeConnections.get();
    }

    /**
     * Gets the name of the server.
     * @return The server name.
     */
    public String getName() {
        return name;
    }

    /**
     * Stops the server's execution loop.
     */
    public void shutdown() {
        this.isRunning = false;
    }
}
