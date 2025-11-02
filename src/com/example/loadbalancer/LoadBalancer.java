package com.example.loadbalancer;

import com.example.loadbalancer.strategy.LoadBalancingStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The central load balancer.
 * It manages a pool of servers and distributes incoming requests based on a selected strategy.
 */
public class LoadBalancer {
    private final List<Server> servers;
    private LoadBalancingStrategy strategy;
    private final ExecutorService serverExecutor;

    /**
     * Constructs a LoadBalancer with a specified number of servers.
     * @param serverCount The number of servers to create.
     */
    public LoadBalancer(int serverCount) {
        this.servers = Collections.synchronizedList(new ArrayList<>());
        this.serverExecutor = Executors.newFixedThreadPool(serverCount);
        for (int i = 0; i < serverCount; i++) {
            Server server = new Server("Server-" + (i + 1));
            servers.add(server);
            serverExecutor.submit(server);
        }
    }

    /**
     * Sets the load balancing strategy.
     * @param strategy The strategy to use for distributing requests.
     */
    public void setStrategy(LoadBalancingStrategy strategy) {
        this.strategy = strategy;
        System.out.println("Load Balancer strategy set to: " + strategy.getClass().getSimpleName());
    }

    /**
     * Handles an incoming request by forwarding it to a server chosen by the current strategy.
     * @param request The request to handle.
     */
    public void handleRequest(Request request) {
        if (strategy == null) {
            System.err.println("No load balancing strategy set!");
            return;
        }
        Server server = strategy.getServer(servers);
        if (server != null) {
            System.out.println("LoadBalancer dispatching " + request + " to " + server.getName());
            // In a real scenario, you'd submit a task to an executor for the server.
            // For this simulation, we'll directly call the process method in a new thread
            // from the server's perspective to simulate concurrent processing.
            serverExecutor.submit(() -> server.processRequest(request));
        } else {
            System.err.println("Failed to handle " + request + ": No available servers.");
        }
    }

    /**
     * Shuts down the load balancer and all its servers.
     */
    public void shutdown() {
        System.out.println("Shutting down Load Balancer...");
        for (Server server : servers) {
            server.shutdown();
        }
        serverExecutor.shutdown();
        System.out.println("Load Balancer shutdown complete.");
    }
}
