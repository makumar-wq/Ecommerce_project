# 🛒 E-Commerce Inventory Service

A robust Spring Boot backend service designed to manage e-commerce inventory, process stock reservations, and handle high-concurrency checkouts safely.

## 🛠️ Tech Stack
* **Language:** Java
* **Framework:** Spring Boot, Spring Data JPA
* **Database:** PostgreSQL
* **Concepts:** REST API, Transactional Management, Pessimistic Locking

## 🌟 Key Features
* **Race-Condition Prevention:** Uses `@Lock(LockModeType.PESSIMISTIC_WRITE)` to ensure highly concurrent checkouts don't result in double-selling the same item.
* **Atomic Transactions:** Wrapped in `@Transactional` to guarantee that inventory deductions are "all-or-nothing."
* **Auto-Seeding:** Automatically detects an empty database and seeds initial product and inventory data for rapid local testing.

## 🚀 API Endpoints

### Reserve Inventory
Deducts the requested quantity from available stock and moves it to reserved stock.

* **URL:** `/api/inventory/reserve`
* **Method:** `POST`
* **URL Parameters:** * `productId=[Long]`
    * `quantity=[Integer]`

**Example Request:**
\`\`\`bash
curl -X POST "http://localhost:8080/api/inventory/reserve?productId=1&quantity=3"
\`\`\`

**Success Response:**
* **Code:** 200 OK
* **Content:** `Successfully reserved 3 items!`

**Error Response (Insufficient Stock):**
* **Code:** 400 Bad Request
* **Content:** `Not enough stock available.`

## 💻 How to Run Locally
1. Ensure PostgreSQL is running and update your `application.properties` with your database credentials.
2. Run the application via your IDE or using `./mvnw spring-boot:run`.
3. The database tables (`products`, `inventory`) will be generated and seeded automatically.