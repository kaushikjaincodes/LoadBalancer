package com.example.loadbalancer.strategy;

import com.example.loadbalancer.Server;
import java.util.List;

/**
 * Defines the contract for a load balancing strategy.
 * This allows for different load balancing algorithms to be used interchangeably.
 */
public interface LoadBalancingStrategy {
    /**
     * Selects the next server to handle a request based on the strategy.
     * @param servers The list of available servers.
     * @return The server chosen to handle the next request.
     */
    Server getServer(List<Server> servers);
}
