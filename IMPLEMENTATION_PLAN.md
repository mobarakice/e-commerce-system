# E-Commerce System Architecture Plan

A comprehensive modular monolith e-commerce system designed for scalability, targeting initial 1k concurrent users with clear migration path to microservices.

---

## Technology Stack

| Component | Technology | Notes |
|-----------|------------|-------|
| Language | **Java 25 LTS** | Latest LTS with virtual threads, pattern matching |
| Runtime | **GraalVM 25** | Native image, fast startup, low memory |
| Framework | **Spring Boot 4.x** | Modular, native-ready, Jakarta EE 11 |
| Inter-Module | **gRPC** | High-performance, type-safe, streaming |
| External API | **REST + GraphQL** | REST for mobile, GraphQL for web flexibility |
| Database | **PostgreSQL 16** | Per-module schemas, RDS managed |
| Cache | **Redis 7** | ElastiCache, session & query cache |
| Search | **Elasticsearch 8** | Self-hosted EKS or Elastic Cloud |
| Events | **RabbitMQ** (→ Kafka) | Amazon MQ managed, reliable messaging |

### Frontend Applications

| Application | Technology | Purpose |
|-------------|------------|---------|
| Customer Web | **Next.js 15** | Rich shopping UX, SSR/SEO |
| Admin Backoffice | **Vaadin 25** | Java-only, rapid data-heavy UI |
| Mobile App | **KMP + Compose Multiplatform** | Native performance, shared logic |

---

## High-Level System Architecture

```mermaid
graph TB
    subgraph "Client Applications"
        WCA[Web Customer App<br/>Next.js]
        WAA[Web Admin App<br/>Vaadin]
        MCA[Mobile App<br/>KMP / Flutter]
    end
    
    subgraph "Gateway Layer"
        AG[Spring Cloud Gateway<br/>Current]
    end
    
    subgraph "Modular Monolith Backend - Java 25 + GraalVM"
        direction TB
        subgraph "BFF Layer"
            CBFF[Customer BFF<br/>GraphQL + REST]
            ABFF[Admin BFF<br/>REST]
            MBFF[Mobile BFF<br/>REST]
        end
        
        subgraph "Core Modules (gRPC Internal)"
            UM[User Module]
            PM[Product Module]
            OM[Order Module]
            CM[Cart Module]
            PAY[Payment Module]
            INV[Inventory Module]
            NM[Notification Module]
            COUP[Coupon Module]
        end
        
        subgraph "Shared Infrastructure"
            EB[Event Bus<br/>In-Memory → RabbitMQ/Kafka]
            CACHE[Cache<br/>ElastiCache Redis]
            ES[Search<br/>Elasticsearch]
        end
    end
    
    subgraph "AWS Databases (Per Module)"
        UDB[(User DB<br/>RDS PostgreSQL)]
        PDB[(Product DB<br/>RDS PostgreSQL)]
        ODB[(Order DB<br/>RDS PostgreSQL)]
        CDB[(Cart<br/>ElastiCache)]
        PAYDB[(Payment DB<br/>RDS PostgreSQL)]
        INVDB[(Inventory DB<br/>RDS PostgreSQL)]
        COUPDB[(Coupon DB<br/>RDS PostgreSQL)]
    end
    
    WCA --> AG
    WAA --> AG
    MCA --> AG
    AG --> CBFF & ABFF & MBFF
    CBFF & ABFF & MBFF -->|gRPC| UM & PM & OM & CM & PAY & INV & NM & COUP
    
    UM --> UDB
    PM --> PDB
    OM --> ODB
    CM --> CDB
    PAY --> PAYDB
    INV --> INVDB
    COUP --> COUPDB
    
    UM & PM & OM & CM & PAY & INV & NM & COUP <--> EB
    UM & PM & OM & CM & PAY & INV & NM & COUP --> CACHE
```

---

## Module Architecture (8 Modules)

| Module | Responsibilities | Database |
|--------|------------------|----------|
| **User** | Authentication, Authorization, Profile, Address Book | PostgreSQL |
| **Product** | Catalog, Categories, Search, Reviews | PostgreSQL + Elasticsearch |
| **Cart** | Shopping Cart, Wishlist, Pricing | Redis |
| **Order** | Order Management, History, Tracking, Returns | PostgreSQL |
| **Payment** | Visa/Amex, Mobile Wallets, Refunds | PostgreSQL |
| **Inventory** | Stock Management, Warehouse, Alerts | PostgreSQL |
| **Coupon** | Discounts, Promotions, Usage Tracking | PostgreSQL |
| **Notification** | Email (SES), SMS (SNS), Push | RabbitMQ |

---

## Project Structure

```
e-commerce-system/
├── backend/                       # Spring Boot 4.x Modular Monolith
│   ├── shared-kernel/             # Domain events, gRPC contracts
│   ├── modules/
│   │   ├── user/
│   │   ├── product/
│   │   ├── cart/
│   │   ├── order/
│   │   ├── payment/
│   │   ├── inventory/
│   │   ├── coupon/
│   │   └── notification/
│   ├── bff-customer/              # GraphQL + REST BFF
│   ├── bff-admin/                 # REST BFF
│   ├── bff-mobile/                # REST BFF
│   └── app/                       # Bootstrap, GraalVM native
│
├── proto/                         # gRPC Protocol Buffers
│   ├── user.proto
│   ├── product.proto
│   └── order.proto
│
├── docker/                        # Docker Compose for development
│   ├── docker-compose.yml
│   └── init-schemas.sql
│
├── apps/                          # Frontend applications
│   ├── web-customer/              # Next.js 15
│   ├── web-admin/                 # Vaadin 25
│   └── mobile-customer/           # KMP
│
└── infra/                         # Infrastructure as Code
    ├── terraform/
    └── k8s/
```

---

## Inter-Module Communication

```mermaid
sequenceDiagram
    participant C as Customer App
    participant BFF as Customer BFF
    participant Cart as Cart Module
    participant Product as Product Module
    participant Coupon as Coupon Module
    participant Order as Order Module
    participant Payment as Payment Module
    participant Event as Event Bus
    
    C->>BFF: GraphQL: addToCart
    BFF->>Cart: gRPC: AddItem
    Cart->>Product: gRPC: GetProduct
    Product-->>Cart: ProductDetails
    Cart-->>BFF: CartUpdated
    
    C->>BFF: applyCoupon(code)
    BFF->>Coupon: gRPC: ValidateCoupon
    Coupon-->>BFF: DiscountAmount
    
    C->>BFF: checkout
    BFF->>Order: gRPC: CreateOrder
    Order->>Payment: gRPC: ProcessPayment
    Payment-->>Order: PaymentSuccess
    Order->>Event: publish(OrderCreated)
    Event-->>Coupon: MarkCouponUsed
```

---

## Payment Integration

| Method | Provider | Integration |
|--------|----------|-------------|
| Visa | Payment Gateway (Stripe/Adyen) | REST API |
| Amex | Payment Gateway (Stripe/Adyen) | REST API |
| Mobile Wallet | Local Provider API | REST/SDK |

---

## Scalability: Monolith to Microservices

### Phase 1: Modular Monolith (Current - 1K users)

- Single deployable with module boundaries
- gRPC interface contracts already defined
- Separate databases per module

### Phase 2: Extract High-Traffic (10K+ users)

- Extract Product, Inventory, Cart as microservices
- Upgrade to APISIX Gateway
- Switch to Kafka for high-throughput events

### Phase 3: Full Microservices (50K+ users)

- All modules as independent services
- Per-service auto-scaling
- Distributed tracing (AWS X-Ray)

---

## AWS Resource Sizing (1K Users)

| Resource | Size | Cost Estimate/Month |
|----------|------|---------------------|
| EKS Cluster | 3 x t3.medium | ~$150 |
| RDS PostgreSQL | db.t3.medium Multi-AZ | ~$100 |
| ElastiCache Redis | cache.t3.micro | ~$25 |
| Amazon MQ (RabbitMQ) | mq.t3.micro | ~$30 |
| Elasticsearch (EKS) | 1 x t3.small pod | ~$35 |
| ALB | 1 | ~$25 |
| CloudFront | 100GB transfer | ~$15 |
| S3 | 50GB | ~$2 |
| **Total Estimate** | | **~$385/month** |

---

## Quick Start

```bash
# Start infrastructure
cd docker && docker-compose up -d

# Build project (requires Java 25 + GraalVM)
./gradlew build

# Run application
./gradlew :backend:app:bootRun
```
