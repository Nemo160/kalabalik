# Kalabalik

Iinvite friends to a group, rate
the same album, and see everyone's scores.
Spring Boot and Postgres with a React frontend, shipped as one container.

## Run it locally

You need Java 17 or newer to start Gradle, Node 22
and a running Docker Desktop.

```
./gradlew bootRun
```

In a second terminal:

```
cd frontend
npm install
npm run dev
```

Open http://localhost:5173/kalabalik/. The first command also starts a local Postgres
(`compose.dev.yaml`, port 5433; database, user and password are all `kalabalik`). The second one
forwards `/kalabalik/api` to the backend and updates the page when you save.

In IntelliJ, the run configuration **Kalabalik** starts both. Run `npm install` once first.

## Tests

- **Backend:** `./gradlew build` (Docker must be running)
- **Frontend:** in `frontend/`, `npm run lint`, `npm run typecheck` and `npm test`
