package com.example.loadbalancer.strategy;

import com.example.loadbalancer.Server;
import java.util.List;
import java.util.Random;

/**
 * Implements a Random load balancing strategy.
 * A server is chosen at random from the list of available servers.
 */
public class RandomStrategy implements LoadBalancingStrategy {
    private final Random random = new Random();

    @Override
    public Server getServer(List<Server> servers) {
        if (servers == null || servers.isEmpty()) {
            return null;
        }
        int randomIndex = random.nextInt(servers.size());
        return servers.get(randomIndex);
    }
}
