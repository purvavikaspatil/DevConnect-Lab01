# DevConnect API — Lab 01

Completed Developer and Project modules using Spring Boot, Spring Data JPA, H2 and request/response DTOs.

## Requirements
- Java 21
- Maven (or the included Maven wrapper)

## Run locally

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080`. The local H2 database is stored in `./data/devconnect` and survives application restarts. H2 console: `http://localhost:8080/h2-console` with JDBC URL `jdbc:h2:file:./data/devconnect`, username `sa`, and a blank password by default.

Database settings can be overridden using `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `SERVER_PORT`. Do not commit credentials.

## API endpoints

### Developers — `/api/v1/developers`
| Method | Path | Purpose |
|---|---|---|
| POST | `/api/v1/developers` | Create developer |
| GET | `/api/v1/developers` | List developers |
| GET | `/api/v1/developers/{id}` | Get developer by ID |
| PUT | `/api/v1/developers/{id}` | Replace editable developer fields |
| PATCH | `/api/v1/developers/{id}` | Partially update developer |
| GET | `/api/v1/developers/search?skill=Java` | Search by skill name |

### Projects — `/api/v1/projects`
| Method | Path | Purpose |
|---|---|---|
| POST | `/api/v1/projects` | Create project |
| GET | `/api/v1/projects` | List projects |
| GET | `/api/v1/projects/{id}` | Get project by ID |
| PUT | `/api/v1/projects/{id}` | Replace editable project fields |
| PATCH | `/api/v1/projects/{id}` | Partially update project |
| GET | `/api/v1/projects/search?skill=Spring` | Search by tech-stack skill |
| GET | `/api/v1/projects/developers/{id}` | Projects owned by developer ID |

Health checks: `GET /health` and `GET /api/v1/status`.

## Request DTO fields

### Developer create / PUT
- `name`, `email`, `phoneNumber`, `bio`, `githubUrl`, `linkedInUrl`, `yearsOfExperience`, `skillIds`.
- `skillIds` is a list of existing Skill IDs. Skill rows must exist before referencing them.

Example:

```json
{
  "name": "Asha Rao",
  "email": "asha@example.com",
  "phoneNumber": "+919876543210",
  "bio": "Backend developer",
  "githubUrl": "https://github.com/asha",
  "linkedInUrl": "https://linkedin.com/in/asha",
  "yearsOfExperience": 2.5,
  "skillIds": [1, 2]
}
```

### Project create / PUT
- `projectTitle`, `description`, `ownerId`, `githubUrl`, `skillIds`.

Example:

```json
{
  "projectTitle": "DevConnect",
  "description": "A developer collaboration platform",
  "ownerId": 1,
  "githubUrl": "https://github.com/example/devconnect",
  "skillIds": [1, 3]
}
```

## PATCH semantics
Only properties included in the JSON body are modified. Omitted properties remain unchanged. Explicit `null` is rejected for required properties (`name`, `email`, `phoneNumber`, `bio`, `yearsOfExperience`, `projectTitle`, `description`, `ownerId`). Explicit `null` clears optional URL fields. Sending `skillIds: []` clears the associated skills; `skillIds: null` is treated as an empty list and also clears them.

IDs and creation timestamps are server-managed and are not accepted in request DTOs.

## Response DTOs
Developer responses include `id`, `name`, `email`, `bio`, `yearsOfExperience`, profile URLs, skill names, `activeProjectCount`, `createdAt`, and `updatedAt`.
Project responses include `id`, `projectTitle`, `description`, `githubUrl`, `ownerId`, `ownerName`, tech-stack skill names, and `createdAt`. Related entities are represented as bounded values rather than entity graphs.

## Skill setup
Skills are maintained as database records and referenced by their IDs in create/update requests. For local testing, insert skill rows through the H2 console, for example:

```sql
INSERT INTO skills (name, category) VALUES ('Java', 'Programming');
INSERT INTO skills (name, category) VALUES ('Python', 'Programming');
INSERT INTO skills (name, category) VALUES ('Spring Boot', 'Framework');
```

Use the generated `skill_id` values in `skillIds`.

## Verification checklist
- [ ] Start the application and confirm `/health` responds.
- [ ] Create a developer; retrieve it by ID; list developers.
- [ ] PUT a developer and verify all editable fields change.
- [ ] PATCH one field and verify omitted fields remain unchanged.
- [ ] Search developers with a matching and nonmatching skill.
- [ ] Create a project; retrieve it by ID; list projects.
- [ ] PUT and PATCH a project; verify omitted fields remain unchanged.
- [ ] Search projects with a matching and nonmatching skill.
- [ ] Retrieve projects for an existing developer; test an unknown developer ID.
- [ ] Test unknown IDs and duplicate developer email/phone conflicts.
- [ ] Restart the application and verify records remain in the database.
- [ ] Inspect JSON responses for DTO-only fields and no recursive entity graphs.

## Notes
The project includes the requested endpoint and persistence implementation. Runtime/Postman verification must be performed in the target environment before submission. Add the exported Postman collection or completed request checklist to the repository after testing.
