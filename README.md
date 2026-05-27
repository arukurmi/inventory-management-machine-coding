# Inventory Management Machine Coding API

A simple Java 17 + Spring Boot REST API for inventory management operations.

This project was built for a machine coding round. It supports adding inventory, deducting inventory, and fetching current inventory quantity. The implementation uses in-memory storage with thread-safe data structures to support concurrent inventory updates.

## Tech Stack

- Java 17
- Spring Boot
- Maven
- REST APIs
- ConcurrentHashMap
- AtomicInteger

## Problem Statement

Develop a RESTful API to handle inventory management operations.

The system should:

- Add inventory quantity for a product.
- Deduct inventory quantity for a product.
- Fetch current inventory quantity.
- Use in-memory data structures for simplicity.
- Support concurrent inventory transactions.
- Prevent race conditions during concurrent inventory updates.
- Ensure inventory does not go negative.

## Project Structure

```text
src/main/java/com/aryansh/machinecoding/
├── MachinecodingApplication.java
├── controller/
│   ├── HealthController.java
│   └── InventoryController.java
├── dto/
│   ├── ApiResponse.java
│   ├── InventoryRequest.java
│   └── InventoryResponse.java
├── exception/
│   └── GlobalExceptionHandler.java
└── service/
    └── InventoryService.java
```

APIs
1. Health Check

Method: GET

Endpoint:

/health

Response:

Machine coding starter is running.
2. Add Inventory

Method: POST

Endpoint:

/inventory/add

Request body:

{
  "productId": "product-1",
  "quantity": 100
}

Success response:

{
  "productId": "product-1",
  "quantity": 100
}

This adds inventory for the given product. If the product does not exist, it is created in memory with initial quantity 0 and then updated.

3. Get Inventory

Method: GET

Endpoint:

/inventory/product-1

Success response:

{
  "productId": "product-1",
  "quantity": 100
}

If the product does not exist, the API returns quantity as 0.

4. Deduct Inventory

Method: POST

Endpoint:

/inventory/deduct

Request body:

{
  "productId": "product-1",
  "quantity": 30
}

Success response:

{
  "productId": "product-1",
  "quantity": 70
}

This deducts the requested quantity from the current inventory and returns the remaining inventory.

Error Responses
Insufficient Inventory

Response:

{
  "message": "insufficient inventory"
}
Invalid Quantity

Response:

{
  "message": "quantity must be positive"
}
Empty Product ID

Response:

{
  "message": "productId cannot be empty"
}
How to Run

From the project root:

./mvnw spring-boot:run

Or, if Maven is installed globally:

mvn spring-boot:run

Application starts on:

http://localhost:8080
CURL Commands
Health Check
curl http://localhost:8080/health
Add Inventory
curl -X POST http://localhost:8080/inventory/add \
-H "Content-Type: application/json" \
-d '{
  "productId": "product-1",
  "quantity": 100
}'
Get Inventory
curl http://localhost:8080/inventory/product-1
Deduct Inventory
curl -X POST http://localhost:8080/inventory/deduct \
-H "Content-Type: application/json" \
-d '{
  "productId": "product-1",
  "quantity": 30
}'
Deduct More Than Available
curl -X POST http://localhost:8080/inventory/deduct \
-H "Content-Type: application/json" \
-d '{
  "productId": "product-1",
  "quantity": 1000
}'
Thread Safety and Concurrency Handling

Inventory is stored in an in-memory map:

ConcurrentHashMap<String, AtomicInteger> inventoryMap

Here:

String key is the productId.
AtomicInteger value stores the current inventory quantity.
Why ConcurrentHashMap?

ConcurrentHashMap makes access to the shared inventory map thread-safe. Multiple requests can safely read and update different products without locking the entire map.

Why AtomicInteger?

Inventory quantity can be updated by multiple concurrent requests. AtomicInteger provides atomic operations for quantity updates.

Why compareAndSet for deduction?

Deducting inventory is a check-then-update operation:

Check current quantity.
Verify requested quantity is available.
Deduct quantity.

This can cause race conditions if two threads perform the same operation at the same time.

Example:

Initial inventory = 5

Thread A wants to deduct 5
Thread B wants to deduct 5

Both read inventory as 5.

Without thread safety:
Both may deduct successfully.
This causes overselling.

With compareAndSet:
Thread A compareAndSet(5, 0) succeeds.
Thread B compareAndSet(5, 0) fails.
Thread B retries, sees inventory as 0, and returns insufficient inventory.

This ensures inventory never goes negative.

Design Principles Used
1. Controller-Service Separation

The controller only handles HTTP request and response mapping. Business logic is kept inside the service layer.

2. DTO Pattern

Request and response objects are represented using DTOs:

InventoryRequest
InventoryResponse
ApiResponse

This keeps API contracts clean and separate from business logic.

3. Service Pattern

InventoryService contains the core business logic for:

Adding inventory
Deducting inventory
Fetching inventory
4. Repository-like In-Memory Storage

The ConcurrentHashMap acts as an in-memory repository. In a production system, this can be replaced with a database-backed repository.

5. Encapsulation

The inventory map is private inside InventoryService. External classes cannot directly mutate the map and must use service methods.

6. Single Responsibility Principle

Each class has a focused responsibility:

InventoryController: API layer
InventoryService: Business logic
DTO classes: Request/response structure
GlobalExceptionHandler: Error handling
7. Thread Safety

The system uses:

ConcurrentHashMap for safe shared map access.
AtomicInteger for atomic inventory quantity updates.
compareAndSet retry loop to prevent race conditions during deduction.
Future Improvements

Possible extensions:

Add database persistence using Spring Data JPA.
Add product metadata such as name, category, and price.
Add audit logs for inventory changes.
Add order management.
Add seller-specific inventory.
Add authentication and authorization.
Add unit and integration tests.
Add optimistic locking if using a relational database.