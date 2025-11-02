package com.example.loadbalancer;

/**
 * A runnable task that simulates incoming requests at a regular interval.
 */
public class RequestGenerator implements Runnable {
    private final LoadBalancer loadBalancer;
    private volatile boolean running = true;

    /**
     * Constructs a RequestGenerator.
     * @param loadBalancer The load balancer to which requests will be sent.
     */
    public RequestGenerator(LoadBalancer loadBalancer) {
        this.loadBalancer = loadBalancer;
    }

    @Override
    public void run() {
        while (running) {
            Request request = new Request();
            System.out.println("Generated " + request);
            loadBalancer.handleRequest(request);
            try {
                // Generate a new request every 200ms
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    /**
     * Stops the request generator.
     */
    public void stop() {
        this.running = false;
    }
}
