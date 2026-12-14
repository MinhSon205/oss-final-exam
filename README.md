# oss-final-exam

Bộ code ôn thi cuối kỳ Mã nguồn mở (Lab 6–9): Git/GitHub, GitHub Actions CI/CD, Docker.

| Thư mục | Nội dung | Chạy ở |
| --- | --- | --- |
| `.github/workflows/` | Deploy PHP, Python, Node, ASP.NET + push image Docker Hub | GitHub Actions |
| `cicd/php-app` | Trang PHP hiển thị phiên bản | InfinityFree |
| `cicd/python-app` | Flask + 2 test pytest | Render |
| `cicd/node-app` | Express + test + Dockerfile | Render |
| `cicd/aspnet-app` | ASP.NET Core Minimal API (.NET 10) | MonsterASP.NET |
| `docker/project1-php5-apache-mysql` | PHP 5.6 + Apache + MySQL 5.7 + phpMyAdmin | http://localhost:8081 (pma 8082) |
| `docker/project2-python-nginx-mongodb` | Flask + Nginx + MongoDB 7 | http://localhost:8083 |
| `docker/project3-java-mysql` | Java 17 + MySQL 8 | http://localhost:8084 |
| `docker/microservice` | Gateway Nginx ghép 4 service | http://localhost:8080 |

Chạy một project Docker:

```
cd docker/project1-php5-apache-mysql
docker compose up -d --build
docker compose ps
docker compose logs -f
docker compose down        # thêm -v để xoá dữ liệu DB
```

Secrets cần tạo trên GitHub (Settings > Secrets and variables > Actions):
FTP_SERVER, FTP_USERNAME, FTP_PASSWORD, RENDER_DEPLOY_HOOK_PYTHON, RENDER_DEPLOY_HOOK_NODE,
ASP_FTP_SERVER, ASP_FTP_USERNAME, ASP_FTP_PASSWORD, DOCKERHUB_USERNAME, DOCKERHUB_TOKEN.
