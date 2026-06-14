# Vanguard: High-Performance Rate Limiting Engine 🛡️

Vanguard is a system-level middleware engine designed to protect high-traffic APIs from abuse and "noisy neighbor" scenarios. Built with **Java 23**, it leverages **Virtual Threads** to handle thousands of concurrent requests with a nearly zero memory footprint.

---

## 🚀 Key Technical Features
* **Java 23 Virtual Threads:** Implements a thread-per-request model optimized for high-throughput, non-blocking I/O.
* **Custom AOP Annotation:** Decoupled rate-limiting logic using `@RateLimited` for clean, maintainable code.
* **Thread-Safe Architecture:** Utilizes `AtomicLong` and `ConcurrentHashMap` for lock-free, high-performance concurrency control.
* **Audit Logging:** Integrated **MySQL** persistence to provide a security audit trail of all blocked and allowed requests.
* **Global Exception Handling:** Custom JSON-based error responses (HTTP 429) for professional API consumption.

---

## 📸 Proof of Concept

### 1. Modern Concurrency (Virtual Threads)
Vanguard leverages **Project Loom**. Instead of heavy platform threads, requests are handled by lightweight virtual threads.
![Virtual Thread Log](./assets/screenshots/virtual_thread_log.png)

### 2. Success Response
High-security data accessed successfully through the rate-limiting filter.
![API Success](./assets/screenshots/api_success.png)

### 3. Rate Limit Triggered (HTTP 429)
When the Token Bucket is empty, the system returns a professional JSON error.
![API Blocked](./assets/screenshots/api_blocked.png)

### 4. Security Audit Trail
Every request is logged with its IP address and status for real-time security analytics.
![MySQL Audit](./assets/screenshots/mysql_audit.png)

---

## 🧠 The Logic: Token Bucket
Vanguard implements the **Token Bucket Algorithm**. This allows for small "bursts" of traffic while maintaining a steady refill rate, providing a smoother experience for real users while still blocking attackers.

### Why these decisions?
* **AtomicLong:** Chosen over `synchronized` blocks to reduce thread contention.
* **Separation of Concerns:** Using **Spring AOP** ensures the controller logic remains focused only on business data.