# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

AutoLoc REST API (car rental) — a Spring Boot 3.5 / Java 17 school project (ESPRIT), built incrementally as numbered "ateliers" (workshops). Code identifiers, log messages, docs and commit content are in **French**; keep new code and docs in French to match.

## Commands

Windows / PowerShell, from the project root (`autoloc-api/`):

```powershell
.\mvnw.cmd -DskipTests compile          # build
.\mvnw.cmd -DskipTests spring-boot:run  # run on http://localhost:8080
.\mvnw.cmd test                         # all tests
.\mvnw.cmd test -Dtest=AutolocApiApplicationTests   # single test class (append #method for one method)
```

- Requires a local MySQL on `127.0.0.1:3306`, user `root`, password from env `DB_PASSWORD` (empty by default). DB `autoloc_db` is auto-created; schema is managed by `ddl-auto=update` (no migrations).
- The only test is a `@SpringBootTest` context-load test, so it also needs MySQL running.
- Swagger UI: `/swagger-ui/index.html`. Postman collections + environment are in `postman/`.
- Active profile is `dev` (`application.properties`), which loads `application-dev.properties` and runs `DevDataInitializer` (seeds "Agence Demo" and vehicles `DEMO-001..003` idempotently).

## Architecture

Package root `tn.esprit.autoloc`, layered:

- `domain/` — JPA entities + enums. Core chain: `Agence` → `Vehicule` → `Reservation` (with `Client`) → `Contrat` → `Paiement`; plus `Employe`, `Equipement`, `Maintenance`. `Contrat` owns its `Paiement`s via cascade + `orphanRemoval`, so payments are created/removed through the contract (`IPaiementService` is effectively read-only), and contracts must not be deleted with bulk `JpaRepository` deletes.
- `repository/` — `I…Repository extends JpaRepository<T, Long>`, no `@Repository`. Business queries live here as derived queries and `@Query` JPQL; aggregate results use interface projections in `repository/projection/`.
- `service/` — `I…Service` interface + `…ServiceImpl` per entity. Conventions: constructor injection via `@RequiredArgsConstructor` with `final` fields; reads `@Transactional(readOnly = true)`; `create` rejects a non-null id; `update` loads via `repository.findById` (not `this.findById`, to avoid bypassing the transactional proxy) and copies allowed fields; missing ids throw `ResourceNotFoundException`. `RequeteServiceImpl` backs the business queries exposed at `/api/requetes` (see `docs/requetes-metier.md`). `*SchedulerService` classes run `@Scheduled` jobs (`@EnableScheduling` on the app class).
- `web/controller/` — REST controllers under `/api/<entité>s`, documented with OpenAPI `@Tag`/`@Operation`. Controllers never take entities as request bodies: they accept `…Request` records (`@Valid`) and return response DTOs.
- `web/mapper/` — hand-written `@Component` mappers (`toEntity(request)` / `toResponse(entity)`); `toEntity` resolves foreign-key ids through repositories and throws `ResourceNotFoundException`. Some services also inject mappers and return DTOs directly.
- `web/controller/GlobalExceptionHandler` — maps `ResourceNotFoundException` → 404, `IllegalArgumentException`/validation errors → 400 with `ApiErrorResponse` (validation details in `fieldErrors`).
- `aspect/ServiceLoggingAspect` — Spring AOP logging (`@Before/@Around/@After/@AfterReturning/@AfterThrowing`) on `execution(public * tn.esprit.autoloc.service.*ServiceImpl.*(..))`; only classes named `*ServiceImpl` are intercepted. Enabled by `config/AopConfiguration` (`proxyTargetClass = true`).

## Docs

`docs/` holds per-workshop write-ups (repository, service, business queries, AOP) with Swagger/log captures under `docs/captures/`. When a workshop feature is added, the convention is to document it there and add Postman requests.
