---
inclusion: always
---

# Hexagonal architecture: ports & adapters

This codebase follows DDD with a hexagonal (ports & adapters) architecture.
The dependency rule always points inward: `interfaces` → `application` →
`domain`. The domain depends on nothing.

## Layers

- `domain` — pure model: aggregates, value objects, domain exceptions. No
  framework, persistence, or web types. Never import Spring, JPA, or Jakarta here.
- `application` — use-case services that orchestrate the domain and outbound
  ports inside a transaction. Holds no business rules; those live in the domain.
- `interfaces` — driving adapters (e.g. REST controllers) that translate
  between the outside world (HTTP/DTOs) and the application.
- `infrastructure` — driven adapters (e.g. JPA persistence) that implement
  outbound ports.

## Ports: inbound vs outbound are NOT symmetric

Only create a port (interface) when it actually inverts a dependency.

- **Outbound ports — required.** `application/port/outbound/*` (e.g.
  `ProductRepository`) invert a dependency: the application/domain must not
  depend on infrastructure, so the interface lives in the application layer and
  the adapter in `infrastructure` implements it. Always keep these.

- **Inbound use-case interfaces — do NOT create them.** A driving adapter (a
  controller) is *supposed* to depend on the application layer — that is already
  the correct dependency direction, so an inbound interface inverts nothing and
  is pure ceremony for a single implementation. Controllers depend directly on
  the concrete application **service** class.

Rationale (stated by the team): controllers and persistence are adapters — you
can swap the persistence engine or add a new inbound channel like a CLI — but
the use case must run the same way every time. The use case is the stable core;
it does not need an interface to protect callers from it.

The Kotlin Spring plugin (`kotlin("plugin.spring")`) applies `all-open`, so
concrete `@Service`/`@Transactional` classes proxy correctly without interfaces.
