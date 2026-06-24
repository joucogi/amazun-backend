# Project rules

This is a Kotlin + Spring Boot marketplace backend built with DDD and a
hexagonal (ports & adapters) architecture.

The authoritative project rules live in `.kiro/steering/` (Kiro calls these
"steering" files) and are imported below so they autoload here too. Keep the
steering files as the single source of truth; edit them, not copies.

## Architecture & design rules

@.kiro/steering/hexagonal-architecture.md
@.kiro/steering/use-cases.md
@.kiro/steering/domain-modeling.md

## Build & test

- Build/test with `./gradlew test`.
- The default profile runs on an in-memory H2 database with Hibernate
  `ddl-auto: update`, so no schema setup is needed to run locally.
