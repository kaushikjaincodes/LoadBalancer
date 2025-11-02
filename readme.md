Sure — here’s a clean, well-formatted **README.md** version of your project documentation that you can copy-paste directly into your repo 👇

---


# 🧠 Simulated Network Load Balancer in Java

A **Java-based simulation** of a network load balancer that demonstrates how incoming network traffic can be distributed across multiple backend servers using various strategies.  
This project highlights key software engineering concepts like **OOP**, **Concurrency**, and the **Strategy Design Pattern**.

---

## 📘 1. Project Overview

The simulation consists of the following main components:

### 🧩 Core Classes

| Component | Description |
|------------|-------------|
| **LoadBalancer** | The central component that receives and distributes requests among servers. |
| **Server** | Represents a backend server capable of processing requests. Each runs in its own thread. |
| **Request** | Represents an incoming client request. |
| **LoadBalancingStrategy** | Interface defining algorithms for distributing requests. |
| **RoundRobinStrategy** | Distributes requests sequentially across servers. |
| **RandomStrategy** | Chooses a random server for each request. |
| **LeastConnectionsStrategy** | Directs requests to the server with the fewest active connections. |

🔧 The simulation is configurable using a `config.properties` file and supports **dynamic strategy switching** at runtime.

---

## 💡 2. Core Concepts Demonstrated

- **Object-Oriented Programming (OOP):**  
  Classes like `Request`, `Server`, and `LoadBalancer` clearly separate responsibilities.

- **Strategy Design Pattern:**  
  The `LoadBalancingStrategy` interface allows dynamic switching between different load balancing algorithms.

- **Concurrency and Multithreading:**  
  Uses `ExecutorService` to simulate parallel request processing across multiple servers.

- **Configuration-Driven:**  
  External `.properties` file for setting number of servers and default strategy.

---

## ⚙️ 3. Setup and Run Instructions

### 🧱 Prerequisites

- **Java Development Kit (JDK)** 11 or higher  
- An IDE (IntelliJ IDEA, Eclipse, or VS Code) — optional but recommended

---

### 💻 Compilation and Execution

1. **Clone** this repository or download the source code.

2. **Navigate** to the project root directory:

   ```bash
   cd load-balancer-simulation


3. **Compile** the Java source files:

   ```bash
   javac -d . src/com/example/loadbalancer/*.java src/com/example/loadbalancer/strategy/*.java
   ```

4. **Run** the simulation:

   ```bash
   java com.example.loadbalancer.Main
   ```

5. You will see console logs showing request generation and distribution.

---

## 🧪 4. Testing and Interaction

When the simulation starts, you’ll see output like:

```
Load Balancer strategy set to: RoundRobinStrategy
Load Balancer simulation started.
Type 'exit' to stop. Or type a strategy name (RoundRobin, Random, LeastConnections) to switch.
Generated Request-1
LoadBalancer dispatching Request-1 to Server-1
Server-1 started processing Request-1. Active Connections: 1
```

### 🔄 Switching Strategies Dynamically

You can **change the load balancing strategy** in real-time by typing the strategy name in the console:

* To switch to **Random Strategy**:

  ```
  Random
  ```

  Output:

  ```
  Load Balancer strategy set to: RandomStrategy
  ```

* To switch to **Least Connections Strategy**:

  ```
  LeastConnections
  ```

  Output:

  ```
  Load Balancer strategy set to: LeastConnectionsStrategy
  ```

Observe how requests are distributed differently across servers.

---

### 🛑 Stopping the Simulation

Type `exit` and press **Enter** to stop the simulation gracefully:

```
exit
Shutting down Load Balancer...
Load Balancer shutdown complete.
```

---

## 🧱 5. Code Component Explanations

### 📨 `Request.java`

Represents a client request.
Uses `AtomicInteger` to generate unique IDs for tracking requests safely across threads.

---

### 🖥️ `Server.java`

Simulates a backend server.
Implements `Runnable` so it can run in a thread managed by `ExecutorService`.
Tracks **active connections** via an `AtomicInteger` and simulates processing delays in `processRequest()`.

---

### ⚙️ `LoadBalancingStrategy.java` (Interface)

Defines the contract for all strategy implementations:

```java
Server getServer(List<Server> servers);
```

---

### 🧮 Strategy Implementations

| Class                        | Description                                                             |
| ---------------------------- | ----------------------------------------------------------------------- |
| **RoundRobinStrategy**       | Uses an `AtomicInteger` counter to rotate through servers sequentially. |
| **RandomStrategy**           | Chooses a server randomly using `Random`.                               |
| **LeastConnectionsStrategy** | Scans all servers and picks the one with the fewest active connections. |

---

### 🌐 `LoadBalancer.java`

Manages server pool and delegates requests based on the active strategy.
Responsible for:

* Initializing servers
* Handling incoming requests
* Submitting requests to `ExecutorService`

---

### 🚀 `Main.java`

The simulation entry point:

* Reads configuration from `config.properties`
* Initializes the load balancer
* Starts a `RequestGenerator` thread
* Listens for user input to switch strategies or stop the simulation

---

## ⚙️ 6. Configuration

The `config.properties` file defines basic settings such as:

```properties
numServers=3
defaultStrategy=RoundRobin
```

You can modify this file to change:

* Number of servers
* Default load balancing strategy

---

## 🧰 7. Technologies Used

* **Java 11+**
* **ExecutorService (java.util.concurrent)**
* **Strategy Design Pattern**
* **Properties Configuration**
* **Multithreading & Synchronization (AtomicInteger)**

---

## 📄 Example Directory Structure

```
load-balancer-simulation/
├── src/
│   └── com/example/loadbalancer/
│       ├── Main.java
│       ├── LoadBalancer.java
│       ├── Request.java
│       ├── Server.java
│       └── strategy/
│           ├── LoadBalancingStrategy.java
│           ├── RoundRobinStrategy.java
│           ├── RandomStrategy.java
│           └── LeastConnectionsStrategy.java
├── config.properties
└── README.md
```

---

## 🧠 8. Learning Outcomes

* Implementing and applying **Strategy Design Pattern**
* Managing **thread-safe concurrency** in Java
* Writing **modular and maintainable OOP code**
* Using **configuration-driven architecture**

---

## 🏁 9. Future Enhancements

* Add **Weighted Round Robin** or **IP Hashing** strategies
* Introduce a simple **GUI or Web Dashboard** to visualize server loads
* Add **logging** and **metrics tracking**
* Simulate **network latency** and **failure recovery**

---

**Developed with ❤️ in Java.**



