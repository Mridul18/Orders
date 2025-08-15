## 🧪 Starting the Application


````markdown
#  Orders Service

A Spring Boot application for managing and processing customer orders, integrated with Kafka for asynchronous event handling.

---

##  Starting the Application

1. **Start dependencies** (Kafka) with Docker Compose:  
   ```bash
   docker-compose up -d
````

This will spin up all services defined in `docker-compose.yml` as we have zookeeper and kafka defined it will start those.

2. **Run the Spring Boot application**:

   ```bash
   ./gradlew bootRun
   ```

   The application will be available at [http://localhost:8080](http://localhost:8080).

---

## 🧪 Running Tests

To execute the tests:

```bash
./gradlew test
```

---

## 🛑 Stopping the Application

When you’re done, stop and remove the containers:

```bash
docker-compose down
```

---

## 📡 API Endpoints

### 1️⃣ Place a New Order

**POST** `/orders`
Places a new order.

**Request Body (JSON)**:

```json
{
  "customerId": "cust123",
  "product": "Laptop",
  "quantity": 2
}
```

**Response (200 OK)**:

```json
"Order placed successfully"
```

**Response (400 Bad Request)**:

```json
"Error placing order: Customer ID cannot be blank"
```

---

### 2️⃣ Get All Orders

**GET** `/orders`
Fetches all orders in the system.

**Response (200 OK)**:

```json
[
  {
    "orderId": "1",
    "customerId": "cust123",
    "product": "Laptop",
    "quantity": 2,
    "status": "RECEIVED"
  },
  {
    "orderId": "2",
    "customerId": "cust456",
    "product": "Phone",
    "quantity": 1,
    "status": "RECEIVED"
  }
]
```

---

### 3️⃣ Get Orders by Customer ID

**GET** `/orders?customerId={id}`
Fetches all orders for a specific customer.

**Example**:

```
GET /orders?customerId=cust123
```

**Response (200 OK)**:

```json
[
  {
    "orderId": "1",
    "customerId": "cust123",
    "product": "Laptop",
    "quantity": 2,
    "status": "RECEIVED"
  }
]
```

---

## 🧪 Potential Improvements

- **Error Handling**: Implement more robust error handling and logging.
- **Different models for requests , events and DB entities**: Separate models for request payloads, Kafka events, and database entities to ensure clarity and maintainability.
- **Having a database**: Integrate a database (e.g., H2, PostgreSQL) for persistent storage of orders.
- **Adding integration tests**: Ensure the application works as expected with Kafka.
- **100% test coverage**: Aim for complete test coverage to ensure reliability.
- **Security**: Implement security measures (e.g., authentication, authorization) to protect the API endpoints.
- **Documentation**: Enhance API documentation using Swagger or OpenAPI.

