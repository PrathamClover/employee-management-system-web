# Employee Management System

Full-stack employee management app:
- Backend: Spring Boot + MySQL
- Frontend: React

## Project Structure

- `backend` - REST API
- `frontend` - web app
- `database` - DB scripts/assets
- `DEPLOY.md` - complete free hosting guide (Render + Netlify + Aiven)

## Quick Start (Local)

1. Start MySQL and create/provide DB access.
2. Configure backend env (see `backend/.env.example`).
3. Run backend from `backend`:

```bash
mvn spring-boot:run
```

4. Configure frontend env (see `frontend/.env.example`).
5. Run frontend from `frontend`:

```bash
npm install
npm start
```

Frontend runs at `http://localhost:3000` by default.

## Deploy

Follow [`DEPLOY.md`](./DEPLOY.md) for full production hosting steps.
