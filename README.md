
## 📘 `README.md` for Your URL Shortener

```markdown
# 🔗 URL Shortener Backend

A scalable, high-performance URL shortening service built with Java, Spring Boot, Redis, and MySQL. Supports custom aliases, analytics tracking, and fast redirects via caching.

---

## 🚀 Features

- Shorten long URLs with optional custom aliases
- Redirect short URLs to original destinations
- Track click analytics
- Cache lookups with Redis for low-latency performance
- Expiry handling for links
- RESTful API with Swagger documentation

---

## 🧱 Tech Stack

- **Java 17**
- **Spring Boot**
- **MySQL** (for persistence)
- **Redis** (for caching)
- **Spring Data JPA**
- **Spring Cache**
- **Lombok**
- **Swagger (Springdoc OpenAPI)**

---

## ⚙️ Setup Instructions

### 1. Clone the repo
```bash
git clone https://github.com/your-username/url-shortener.git
cd url-shortener
```

### 2. Configure `application.properties`
Update MySQL and Redis credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_db
spring.datasource.username=your_db_user
spring.datasource.password=your_db_pass
spring.redis.host=localhost
spring.redis.port=6379
```

### 3. Run Redis locally
Use Docker or Memurai (Redis for Windows)

### 4. Start the app
```bash
./mvnw spring-boot:run
```

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/shorten` | Shorten a long URL |
| `GET`  | `/{shortCode}` | Redirect to original URL |
| `GET`  | `/analytics/{shortCode}` | Get click stats |

---

## 📖 Swagger UI

Once the app is running, visit:
```
http://localhost:8080/swagger-ui.html
```

---

## 🧪 Sample Request

```http
POST /shorten
Content-Type: application/json

{
  "longUrl": "https://github.com/afrozkhan",
  "customAlias": "afrozhub"
}
```

---

## 📦 Packaging

To build a WAR file:
```bash
./mvnw clean package
```

---

## 🧠 Author

**Afroz Khan**
Full-stack developer | UI/UX enthusiast | Product builder

