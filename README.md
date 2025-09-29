# Order-Inventory Microservices Assignment

This project contains **two Spring Boot microservices**: Inventory Service and Order Service.  
The services communicate via REST APIs. Inventory Service handles stock management, and Order Service processes product orders while updating inventory.

**InventoryService**
Runs on: http://localhost:8081
H2 Console: http://localhost:8081/h2-console (JDBC URL: jdbc:h2:mem:inventorydb)

**Order**
Runs on: http://localhost:8082
H2 Console: http://localhost:8082/h2-console (JDBC URL: jdbc:h2:mem:ordersdb)

***API Documentation***

**Inventory Service**

GET /inventory/{productId}
Returns inventory batches for a product sorted by expiry date.

POST /inventory/update
Updates inventory after an order.

**Order Service**

POST /order
Places an order and updates inventory.

**Can test using Postman or Swagger UI :**
Inventory Service: http://localhost:8081/swagger-ui/index.html
Order Service: http://localhost:8082/swagger-ui/index.html
