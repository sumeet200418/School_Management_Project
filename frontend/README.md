# School Management — Frontend

React/Vite frontend for the School Management System.

## Backend API

Default API base URL:

`http://localhost:8088/api`

Override it via `.env` (copy from `.env.example`):

`VITE_API_BASE_URL=http://localhost:8088/api`

## Run

```bash
npm install
npm run dev
```

Open the Vite URL, normally `http://localhost:5173`.

## Implemented backend areas

- JWT login
- Forgot password / OTP
- Reset password
- Dashboard
- Students CRUD + name/email/studentId search + photo upload route
- Teachers CRUD + name/email/teacherId search + subject mapping + photo upload route
- Classes CRUD + subject mapping
- Sections CRUD
- Subjects CRUD
- Attendance mark/list/filter/delete
- Exams CRUD
- Exam results add/list/filter/delete

### Backend-specific note

The backend does **not** expose a file-upload endpoint for exam results. Results are created through `POST /api/results` using JSON (`studentId`, `examId`, `percentage`, `grade`, `resultStatus`, `remarks`). File upload endpoints exist only for student and teacher photos.
