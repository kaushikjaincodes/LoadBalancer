package com.example.loadbalancer;

import com.example.loadbalancer.strategy.LeastConnectionsStrategy;
import com.example.loadbalancer.strategy.LoadBalancingStrategy;
import com.example.loadbalancer.strategy.RandomStrategy;
import com.example.loadbalancer.strategy.RoundRobinStrategy;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

/**
 * The main entry point for the Load Balancer simulation.
 */
public class Main {
    public static void main(String[] args) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("config/config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Could not load config.properties, using default values.");
        }

        int serverCount = Integer.parseInt(properties.getProperty("server.count", "5"));
        String strategyName = properties.getProperty("strategy.default", "RoundRobin");

        LoadBalancer loadBalancer = new LoadBalancer(serverCount);

        LoadBalancingStrategy initialStrategy = getStrategy(strategyName);
        loadBalancer.setStrategy(initialStrategy);

        RequestGenerator requestGenerator = new RequestGenerator(loadBalancer);
        Thread generatorThread = new Thread(requestGenerator);
        generatorThread.start();

        System.out.println("Load Balancer simulation started.");
        System.out.println("Type 'exit' to stop. Or type a strategy name (RoundRobin, Random, LeastConnections) to switch.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                String input = scanner.nextLine();
                if ("exit".equalsIgnoreCase(input)) {
                    requestGenerator.stop();
                    generatorThread.interrupt();
                    loadBalancer.shutdown();
                    break;
                }
                LoadBalancingStrategy newStrategy = getStrategy(input);
                if (newStrategy != null) {
                    loadBalancer.setStrategy(newStrategy);
                } else {
                    System.out.println("Unknown strategy. Available: RoundRobin, Random, LeastConnections");
                }
            }
        }
    }

    /**
     * Returns a strategy instance based on its name.
     * @param strategyName The name of the strategy.
     * @return An instance of LoadBalancingStrategy.
     */
    private static LoadBalancingStrategy getStrategy(String strategyName) {
        switch (strategyName.toLowerCase()) {
            case "random":
                return new RandomStrategy();
            case "leastconnections":
                return new LeastConnectionsStrategy();
            case "roundrobin":
            default:
                return new RoundRobinStrategy();
        }
    }
}
