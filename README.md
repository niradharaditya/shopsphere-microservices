# ShopSphere E-Commerce | Cloud & DevOps Work Sample

A learning/portfolio project demonstrating a containerized e-commerce application built from independently deployable Java Spring Boot services.

> **Project status:** Practice project, work in progress. It covers application packaging, local orchestration with Docker Compose, a starter Jenkins pipeline and Kubernetes manifests. AWS deployment, persistence, security and monitoring are not implemented yet.

## Technology stack

- Java 21
- Spring Boot 3.4.5 and Spring Cloud Gateway
- Maven multi-module build
- Docker and Docker Compose
- NGINX frontend
- Jenkins Pipeline (starter)
- Kubernetes Deployment and ClusterIP Service manifests

## Application architecture

```mermaid
flowchart LR
    U[User / Browser] --> F[NGINX Storefront]
    F --> G[Spring Cloud API Gateway]
    G --> US[User Service]
    G --> PS[Product Service]
    G --> CS[Cart Service]
    G --> OS[Order Service]
    G --> PAY[Payment Service]
    G --> IS[Inventory Service]
    G --> RS[Review Service]
    G --> NS[Notification Service]
```

The frontend calls `/api/products` through NGINX. The API Gateway routes `/api/...` paths to the corresponding Spring Boot service and strips the `/api` prefix before forwarding.

## Services

| Component | Responsibility |
|---|---|
| Frontend | Lightweight shopping catalogue and product creation UI |
| API Gateway | Routes external API requests to backend services |
| User Service | Create, list, view and delete users |
| Product Service | Create, list, view and delete products |
| Cart Service | Basic cart endpoints |
| Order Service | Basic order endpoints |
| Payment Service | Payment simulation (`/payments/simulate`); does not charge money |
| Inventory Service | Basic inventory endpoints |
| Review Service | Basic review endpoints |
| Notification Service | Basic notification endpoints |

## Run locally

### Prerequisites
- Docker Engine with the Compose plugin
- Git

For a Maven build outside Docker, install Java 21 and Maven 3.9+.

### Start the application
From the repository root:

```bash
docker compose up --build -d
docker compose ps
```

Open the storefront at `http://localhost:8080`.

The API Gateway is exposed at `http://localhost:8081`.

### Try the product API

List products:

```bash
curl http://localhost:8081/api/products
```

Create a product:

```bash
curl -X POST http://localhost:8081/api/products \
  -H 'Content-Type: application/json' \
  -d '{"name":"Wireless Mouse","price":799,"description":"2.4 GHz mouse"}'
```

Stop the application:

```bash
docker compose down
```

### Build with Maven

```bash
mvn clean verify
```

## CI/CD pipeline

The included `Jenkinsfile` is a starter pipeline with:
1. Source checkout
2. Maven build and verification
3. Build of the Product Service Docker image
4. Artifact archiving

The publish/deploy stage is intentionally a placeholder. Jenkins credentials, ECR push, and EKS rollout must be configured and tested before claiming automated AWS deployment.

## Kubernetes

The `k8s/` directory contains a namespace manifest and Deployment/Service manifests, including the gateway service URLs. The deployment manifest uses placeholder image names such as `YOUR_ECR_REGISTRY/...`; replace these with actual image URIs before applying.

The manifests are a starting point, not proof of a working EKS deployment. Build and push all required images, validate service discovery and gateway configuration, then deploy to a test cluster.

## Known limitations

- Service data is stored in process memory and resets when a service restarts.
- No persistent database is configured.
- No production authentication/authorization is configured.
- Payment endpoint is a simulation and does not process real payments.
- The Jenkins publish/deploy stage is not implemented.
- Kubernetes image references are placeholders.
- AWS infrastructure provisioning and deployment are not included.
- No production monitoring, centralized logging, or alerting configuration is included.

## Roadmap

1. Add automated tests and Docker Compose health checks.
2. Build and publish service images to Amazon ECR.
3. Provision an EKS environment using Terraform.
4. Deploy and validate services on Kubernetes.
5. Complete Jenkins CI/CD for image publishing and deployment.
6. Add persistent storage, secrets management, monitoring, and logging.


<img width="1280" height="848" alt="Screenshot (184)" src="https://github.com/user-attachments/assets/00bae14f-1546-4143-aad0-6bd73de8cc5d" />

<img width="1098" height="528" alt="Screenshot (185)" src="https://github.com/user-attachments/assets/1a1f9bd8-5c37-4939-b090-c0a5d7654179" />


