---
inclusion: always
---

# Domain modeling

## Identity is assigned by the domain

Aggregates are identifiable from birth — there is no "not yet persisted" state.

- Identity is a **UUID minted by the domain** in the aggregate factory (e.g.
  `Product.create` calls `ProductId.newId()`), **not** a database-generated id.
- The id field is **non-nullable**. Do NOT add an `isPersisted` flag, a nullable
  id, or null-guards (`requireNotNull`) in mappers/DTOs to cope with a missing id.
- The same UUID is the primary key in the database (assigned `@Id`, no
  `@GeneratedValue`).

Rationale (stated by the team): with a domain-assigned UUID the aggregate is
always whole and identifiable, which removes the ambiguity a nullable,
DB-generated id forces into the model.

## Value objects and aggregates

- Wrap identities and primitives in typed value objects (`ProductId`, `Money`,
  `Stock`, `ProductName`, ...) so invariants live in one place and ids of
  different aggregates can't be mixed.
- Value objects enforce their invariants in `init`; they are the ultimate source
  of truth. Bean Validation on web DTOs is a fast boundary check, not the
  authority.
- Aggregates expose intention-revealing behavior (`rename`, `restock`,
  `reduceStock`) with private setters — no anemic public mutation.
- Construct aggregates only through factory methods: `create` for brand-new
  instances, `reconstitute` for rebuilding from persisted state.

## Persistence mapping

- Keep the JPA entity separate from the aggregate; map between them in a
  dedicated mapper so ORM concerns never leak into the domain.
- Note: with an assigned UUID id, Spring Data's `save()` uses `merge()` (a
  SELECT before INSERT). If write throughput becomes a concern, prefer a
  `@Version` field over implementing `Persistable` — Spring annotates
  `Persistable.getId()` `@Nullable`, which fights Kotlin's non-null id.
