---
inclusion: always
---

# One class per use case

Segregate application services and driving adapters by use case. Avoid a single
"god" service or controller that handles every operation on an aggregate.

## Application services

- One service class per use case: `CreateProductService`, `GetProductService`,
  `ListProductsService`, `DeleteProductService` — not one `ProductService`
  implementing everything.
- Each service is a concrete `@Service` (no inbound interface — see
  `hexagonal-architecture.md`).
- Annotate write use cases with `@Transactional`; read use cases with
  `@Transactional(readOnly = true)`.
- Each use case takes a framework-agnostic input model (a `*Command` data class)
  carrying raw values; the service turns them into domain value objects, where
  the invariants are enforced.

## Driving adapters (controllers)

- One REST controller per use case, depending only on that one service:
  `CreateProductController`, `GetProductController`, etc.
- Controllers sharing the same base `@RequestMapping` path is fine — Spring
  merges them as long as the method-level mappings don't collide.
- Keep web concerns (DTOs, Bean Validation, status codes, `Location` headers) in
  the controller; never let them leak inward.

The result: every class has a single reason to change, and an adapter cannot
depend on use cases it doesn't invoke.
