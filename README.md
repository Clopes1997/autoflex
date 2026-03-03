# Inventory Management System

## Overview

Web application for **manufacturing stock control**: manage products, raw materials, and recipes (which materials each product needs per unit). The system computes a **production suggestion** — which products can be produced with current stock, maximum quantity per product, and total production value — with products **prioritized by highest value** (unit price descending).

## Architecture

- **Backend:** Java 17, Quarkus, JPA/Hibernate with Panache, REST API (Resteasy Reactive), Bean Validation, Flyway for schema.
- **Frontend:** React 18, Vite, TypeScript, Redux Toolkit, Axios.
- **Database:** MySQL (or configurable; Quarkus Dev Services can start a MySQL container in dev when no URL is set).
- **API separation:** Frontend and backend are separate; the React SPA calls the REST API. No server-side rendering. Dev server proxies `/api` to the backend.

## Business Rule Explanation

- **Production suggestion** answers: “With current raw material stock, which products can I make, how many of each, and what is the total value?”
- **Calculation is per-product feasibility:** For each product, the maximum producible quantity is computed assuming **all current stock is available for that product**. Raw materials are **not** allocated globally across products. So the suggestion is “you could make up to X of product A and up to Y of product B” — not a single optimal allocation. This is an intentional simplification for this system.
- **Prioritization:** Products are ordered by **highest unit price first**. The API returns producible items up to a limit (default 500); the backend pages through the catalog by price descending so the result is the true top-N by value.

### Business Rules (production semantics)

- **Production is calculated independently per product.** For each product, the maximum producible quantity is computed assuming all current stock is available for that product.
- **Shared materials are not allocated across multiple products.** The suggestion is not a single global allocation; it is "per-product feasibility" only.
- **Products are prioritized by highest unit value.** Results are ordered by unit price descending.

## Tech Stack

- **Backend:** Java 17, Quarkus, JPA/Hibernate, Panache, MySQL (JDBC), REST (Resteasy Reactive), Bean Validation, Flyway, JWT auth.
- **Frontend:** React 18, Vite, TypeScript, Redux Toolkit, React Router, Axios.
- **Tests:** JUnit 5, Mockito, AssertJ, RestAssured (backend); Vitest, React Testing Library (frontend); Cypress (E2E).
- **Build:** Maven (backend), npm (frontend).

## How to Run (Fresh Clone)

### Backend

- **Requirements:** Java 17+, Maven. MySQL 8 (or Docker for Quarkus Dev Services).
- **Database:**  
  - **Option A (Docker):** Do not set a database URL. Run the backend with `mvn quarkus:dev`; Quarkus will start a MySQL container and connect to it.  
  - **Option B (Local MySQL):** Create DB and user, then set in `backend/src/main/resources/application.properties` or via env:
  - `quarkus.datasource.jdbc.url=jdbc:mysql://localhost:3306/inventory`
  - `quarkus.datasource.username=inventory`
  - `quarkus.datasource.password=inventory`
  - Schema is created by Flyway migrations on first run.
- **Run:** `cd backend` then `mvn quarkus:dev`
- **Default port:** 8080. API base: `http://localhost:8080`.

### Frontend

- **Node:** 18+ recommended.
- **Install:** `cd frontend` then `npm install`
- **Run:** `npm run dev`
- **Default port:** 3000. App at `http://localhost:3000`; `/api` is proxied to the backend (8080).

## Tests

- **Backend:** `cd backend` then `mvn test`. Uses in-memory H2; includes unit and integration tests.
- **Frontend (unit):** `cd frontend` then `npm run test:run` (or `npm run test` for watch).
- **Cypress E2E:** With backend and frontend running: `cd frontend` then `npm run e2e` (UI) or `npm run e2e:run` (headless).