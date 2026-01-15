# E-Commerce System

A modular monolith e-commerce platform built with Java 25, Spring Boot 4.x, and GraalVM.

## Architecture

- **Backend**: Modular monolith with gRPC inter-module communication
- **Web Customer**: Next.js 15
- **Web Admin**: Vaadin 25
- **Mobile**: Kotlin Multiplatform with Compose Multiplatform

## Prerequisites

- Java 25 (GraalVM CE recommended)
- Node.js 20+
- Docker & Docker Compose

## Quick Start

```bash
# Start infrastructure (PostgreSQL, Redis, RabbitMQ, Elasticsearch)
docker-compose up -d

# Run backend
./gradlew :backend:app:bootRun

# Run web customer app
cd apps/web-customer && npm run dev

# Run admin app (embedded in backend)
# Access at http://localhost:8080/admin
```

## Project Structure

```
e-commerce-system/
├── backend/                 # Spring Boot modular monolith
│   ├── app/                # Main application bootstrap
│   ├── shared-kernel/      # Shared domain events, DTOs
│   ├── api-gateway/        # Spring Cloud Gateway
│   ├── bff-*/              # Backend-for-Frontend layers
│   └── modules/            # Business modules
├── apps/
│   ├── web-customer/       # Next.js customer app
│   ├── web-admin/          # Vaadin admin app
│   └── mobile-customer/    # KMP mobile app
├── proto/                  # gRPC Protocol Buffers
├── infra/                  # Terraform & K8s configs
└── docker/                 # Docker configurations
```

## Modules

| Module | Database | Description |
|--------|----------|-------------|
| user | PostgreSQL | Auth, profiles, addresses |
| product | PostgreSQL | Catalog, categories, reviews |
| cart | Redis | Shopping cart, wishlist |
| order | PostgreSQL | Order management, tracking |
| payment | PostgreSQL | Visa, Amex, mobile wallets |
| inventory | PostgreSQL | Stock management |
| coupon | PostgreSQL | Promotions, discounts |
| notification | - | Email, SMS, push |
