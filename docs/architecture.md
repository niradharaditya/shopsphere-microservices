# Architecture
Browser -> NGINX frontend -> Spring Cloud API Gateway -> Spring Boot services.

The gateway removes the `/api` prefix and forwards requests to a service. For example, `/api/products` is routed to Product Service `/products`.

The initial version stores data in each process memory. It is deliberately simple for the first Docker/Kubernetes labs; do not scale replicas or call it production-ready until durable storage and consistency are designed.

Later improvements: PostgreSQL per service, Redis, JWT/OAuth2, Kafka/RabbitMQ, idempotency, transactional outbox, resource requests/limits, HPA, PDB, NetworkPolicy, Secrets Manager, TLS, WAF, OpenTelemetry, Prometheus/Grafana, centralized logs, Helm.
