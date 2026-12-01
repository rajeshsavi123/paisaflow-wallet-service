# PaisaFlow

**First, open `PaisaFlow-Executive-Presentation.html` in a browser to understand the project properly.**

A lightweight REST service for creating wallet accounts, depositing paise, transferring funds, and checking balances. All amounts are integer paise (`Long`); no floating point arithmetic is used.

## Architecture

Controllers handle HTTP and validation, services contain the transactional business operations, repositories persist accounts and transaction history, and DTOs define the public API. SQLite provides a local persistent database at `paisaflow.db`.

Transfers run in one Spring transaction. The source debit is a database conditional update (`balance_paise >= amount`) and only succeeds when funds are available. The destination credit and transfer record are committed in that same transaction, so a later failure rolls back all changes. Deposits use an atomic database increment and are also recorded in the transaction table.

## Technology

Java 21, Spring Boot 3.4, Spring Web, Spring Data JPA/Hibernate, SQLite, Jakarta Validation, JUnit 5, and springdoc OpenAPI.

## Data model

`accounts`: `id`, `account_holder`, `balance_paise`, `created_at`.

`wallet_transactions`: `id`, `from_account_id`, `to_account_id`, `amount_paise`, `transaction_type`, `created_at`. A deposit has a null source account and the receiving account in `to_account_id`.

## Run locally

Requires JDK 21 and Maven 3.9+.

```sh
mvn spring-boot:run
```

The service listens on `http://localhost:8080`. OpenAPI UI is available at `http://localhost:8080/swagger-ui.html`; the OpenAPI document is at `/v3/api-docs`.

## API

### Create account

`POST /api/accounts`

```json
{"accountHolder":"John"}
```

Returns `201 Created`, for example `{"accountId":1,"accountHolder":"John","balancePaise":0}`.

### Deposit

`POST /api/accounts/{accountId}/deposit`

```json
{"amountPaise":10000}
```

Returns the updated balance: `{"accountId":1,"balancePaise":10000}`.

### Transfer

`POST /api/transfers`

```json
{"fromAccountId":1,"toAccountId":2,"amountPaise":5000}
```

Returns `201 Created` with the transaction ID, account IDs, amount, type, and creation time.

### Get balance

`GET /api/accounts/{accountId}/balance`

Returns `{"accountId":1,"balancePaise":5000}`.

Validation errors return `400`, missing accounts return `404`, and insufficient balance returns `409`. Amounts must be positive integers. Accounts cannot transfer to themselves.

## Example curl flow

```sh
curl -X POST http://localhost:8080/api/accounts -H 'Content-Type: application/json' -d '{"accountHolder":"John"}'
curl -X POST http://localhost:8080/api/accounts -H 'Content-Type: application/json' -d '{"accountHolder":"Jane"}'
curl -X POST http://localhost:8080/api/accounts/1/deposit -H 'Content-Type: application/json' -d '{"amountPaise":10000}'
curl -X POST http://localhost:8080/api/transfers -H 'Content-Type: application/json' -d '{"fromAccountId":1,"toAccountId":2,"amountPaise":5000}'
curl http://localhost:8080/api/accounts/2/balance
```

## Tests

Run `mvn test`. Integration tests cover successful transfers, preservation of total funds, insufficient balance rollback, history consistency, and invalid operations.

## Limitations and future work

The schema is initialized with Hibernate `update`, suitable for this assignment but not a substitute for production schema migrations. SQLite serializes writes, which is appropriate for a small local service but limits write throughput. Idempotency keys, authentication/authorization, audit retention policy, and migration tooling are future enhancements.
