package com.example.loadbalancer.strategy;

import com.example.loadbalancer.Server;
import java.util.List;

/**
 * Implements the Least Connections load balancing strategy.
 * The request is sent to the server with the fewest active connections.
 */
public class LeastConnectionsStrategy implements LoadBalancingStrategy {

    @Override
    public Server getServer(List<Server> servers) {
        if (servers == null || servers.isEmpty()) {
            return null;
        }

        Server leastBusyServer = null;
        int minConnections = Integer.MAX_VALUE;

        // Iterate through all servers to find the one with the minimum active connections.
        for (Server server : servers) {
            if (server.getActiveConnections() < minConnections) {
                minConnections = server.getActiveConnections();
                leastBusyServer = server;
            }
        }
        return leastBusyServer;
    }
}
