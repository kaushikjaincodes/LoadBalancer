package com.example.loadbalancer.strategy;

import com.example.loadbalancer.Server;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Implements the Round Robin load balancing strategy.
 * Requests are distributed to servers in a cyclical order.
 */
public class RoundRobinStrategy implements LoadBalancingStrategy {
    private final AtomicInteger index = new AtomicInteger(0);

    @Override
    public Server getServer(List<Server> servers) {
        if (servers == null || servers.isEmpty()) {
            return null;
        }
        // Get the current index and increment it for the next call, wrapping around if necessary.
        int currentIndex = index.getAndIncrement() % servers.size();
        return servers.get(currentIndex);
    }
}
