# Banking Transfer API - Coding Exercise

## Time: 60 Minutes

Build a REST API for money transfers between bank accounts.

---

## What's Already Done For You

✅ Spring Boot 3.x project with all dependencies  
✅ H2 in-memory database  
✅ Flyway migrations (auto-runs on startup)  
✅ 6 test accounts pre-loaded  
✅ JPA entities (`AccountEntity`, `TransactionEntity`)  
✅ JPA repositories with pessimistic locking support  

## What You Need To Implement

📝 REST Controller (2 endpoints)  
📝 Service layer with business logic  
📝 DTOs (Request/Response)  
📝 Custom exceptions  
📝 Global exception handler  
📝 At least 5 unit tests (including concurrency test)  

---

## Build & Run

The project includes a Maven Wrapper, so no global Maven install is required.

```bash
# Windows (PowerShell)
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw clean install
./mvnw spring-boot:run
```

> If you have Maven installed globally, you can use `mvn` instead of the wrapper.

The app runs on **port 8081**.

## H2 Console

Access: http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:mem:bankdb`
- Username: `sa`
- Password: (empty)

## API Docs (Swagger)

- Swagger UI: http://localhost:8081/swagger-ui.html
- OpenAPI spec: http://localhost:8081/v3/api-docs

---

## Endpoints to Implement

### 1. Transfer Money
```
POST /api/v1/transactions/transfer
Headers:
  Content-Type: application/json
  X-Idempotency-Key: unique-key (optional)
Body:
{
  "fromAccountId": "ACC-001",
  "toAccountId": "ACC-002",
  "amount": 1000.00,
  "currency": "USD",
  "description": "Payment"
}
```

### 2. Get Transaction
```
GET /api/v1/transactions/{transactionId}
```

---

## Evaluation Areas

| Category | Points |
|----------|--------|
| API Design (REST, HTTP codes, DTOs)
| Data Handling (BigDecimal, @Transactional, ACID) 
| Concurrency (Locking, Thread-Safety) 
| Exception Handling (Global handler, error format) 
| Idempotency 

**Pass threshold: 70/100**

---

## Pre-Loaded Test Accounts

| Account ID | Balance | Currency | Status | Notes |
|------------|---------|----------|--------|-------|
| ACC-001 | $5,000 | USD | ACTIVE | Normal testing |
| ACC-002 | $3,000 | USD | ACTIVE | Normal testing |
| ACC-003 | $10,000 | USD | ACTIVE | High balance |
| ACC-004 | $500 | USD | SUSPENDED | Status validation |
| ACC-005 | $2,000 | USD | ACTIVE | New account |
| ACC-006 | €4,000 | EUR | ACTIVE | Currency mismatch |

---

## Critical Requirements

- ✅ Use BigDecimal for all money (NEVER double/float)
- ✅ Use @Transactional on service methods
- ✅ Use findByIdWithLock() for thread-safety
- ✅ Implement global exception handler
- ✅ Implement idempotency with X-Idempotency-Key header
- ✅ Write concurrency test

---

## Provided Repositories

### AccountRepository
```java
// Standard CRUD methods from JpaRepository
Optional<AccountEntity> findById(String accountId);
AccountEntity save(AccountEntity account);

// IMPORTANT: Use this for thread-safe operations
@Lock(LockModeType.PESSIMISTIC_WRITE)
Optional<AccountEntity> findByIdWithLock(String accountId);
```

### TransactionRepository
```java
// Standard CRUD methods from JpaRepository
Optional<TransactionEntity> findById(String transactionId);
TransactionEntity save(TransactionEntity transaction);
```

---

## Example Test

```bash
curl -X POST http://localhost:8081/api/v1/transactions/transfer \
  -H "Content-Type: application/json" \
  -H "X-Idempotency-Key: test-001" \
  -d '{
    "fromAccountId": "ACC-001",
    "toAccountId": "ACC-002",
    "amount": 100.00,
    "currency": "USD",
    "description": "Test transfer"
  }'
```

Good luck! 🚀
