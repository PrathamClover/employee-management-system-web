# Deployment Guide (Free Hosting)

This project is split into:
- `backend`: Spring Boot API
- `frontend`: React app
- `database`: MySQL schema/data support

Recommended free stack:
- Backend: Render (Free Web Service)
- Frontend: Netlify (Free)
- Database: Aiven MySQL (Free tier)

## 1) Push Code To GitHub

1. Create a GitHub repo.
2. Push `employee-management-system` to GitHub.

## 2) Create Free MySQL (Aiven)

1. Create a free MySQL service in Aiven.
2. Copy connection details:
- host
- port
- database name
- username
- password

Build your JDBC URL like:

```text
jdbc:mysql://<host>:<port>/<database>?useSSL=true&serverTimezone=UTC
```

## 3) Deploy Backend On Render

1. In Render, create `New +` -> `Web Service`.
2. Connect your GitHub repo.
   - Alternative: use Blueprint deploy with `render.yaml` from repo root.
3. Set:
- Root Directory: `backend`
- Runtime: `Java`
- Build Command:

```bash
mvn clean package -DskipTests
```

- Start Command:

```bash
java -jar target/employee-management-0.0.1-SNAPSHOT.jar
```

4. Add environment variables:
- `SPRING_DATASOURCE_URL` = your JDBC URL
- `SPRING_DATASOURCE_USERNAME` = DB user
- `SPRING_DATASOURCE_PASSWORD` = DB password
- `JWT_SECRET` = long random secret (32+ chars)
- `CORS_ALLOWED_ORIGINS` = your Netlify domain (example: `https://my-app.netlify.app`)
- Optional:
  - `JWT_EXPIRATION` (default `86400000`)
  - `FILE_UPLOAD_DIR` (default `./uploads`)
  - `APP_ADMIN_USERNAME`
  - `APP_ADMIN_EMAIL`
  - `APP_ADMIN_PASSWORD`
  - `APP_ADMIN_FULL_NAME`

5. Deploy and copy backend URL, e.g.:

```text
https://your-backend.onrender.com
```

Health check example:

```text
https://your-backend.onrender.com/api/health
```

## 4) Deploy Frontend On Netlify

1. In Netlify, import the same GitHub repo.
   - Repo already includes `netlify.toml` and `frontend/public/_redirects` for SPA routing.
2. Set:
- Base directory: `frontend`
- Build command: `npm run build`
- Publish directory: `build`

3. Add environment variable:
- `REACT_APP_API_BASE_URL` = `https://your-backend.onrender.com/api`

4. Deploy.

## 5) Validate End-To-End

1. Open your Netlify URL.
2. Register/login.
3. Create/list/update/delete employee.
4. Confirm uploads and document links open.

## 6) Important Notes

- Render free services can sleep when idle (cold starts are normal).
- Render filesystem is ephemeral. Files in `./uploads` can be lost after restart/redeploy.
- For persistent file storage, use a cloud storage provider (S3/Cloudinary/etc.).
- If frontend gets CORS errors, verify `CORS_ALLOWED_ORIGINS` exactly matches your Netlify origin.

## 7) Local Development (Still Works)

Defaults remain local-friendly:
- Backend default port: `8080`
- Frontend fallback API base: `http://localhost:8080/api`
- Default CORS origin: `http://localhost:3000`

## 8) Use Included Env Templates

Files added for easier setup:
- `backend/.env.example`
- `frontend/.env.example`
- `render.yaml`
- `netlify.toml`

Copy each to `.env` and fill values for local/dev tooling as needed.  
For Render/Netlify dashboards, set the same keys in their environment variable UI.
