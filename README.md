# School Management Project

Full-stack school management system, split into two independently runnable projects:

- [`frontend/`](./frontend) — React + Vite UI
- [`backend/`](./backend) — Spring Boot REST API

See each folder's own README for setup and run instructions. In short:

```bash
# backend
cd backend
./mvnw spring-boot:run

# frontend (in a separate terminal)
cd frontend
npm install
npm run dev
```

By default the frontend expects the backend at `http://localhost:8088/api` (configurable via `frontend/.env`).
