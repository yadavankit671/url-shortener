# URL Shortener

A robust and lightweight **URL Shortener** web application built with **Spring Boot**, **Spring Data JPA**, and **MySQL**. It allows users to shorten long URLs into unique short codes, tracks click analytics, and prevents duplicate shortening for identical links.

---

## 🚀 Tech Stack

- **Java Version:** Java 21
- **Framework:** Spring Boot (v4.2.0)
- **Database:** MySQL (with H2 console support for testing)
- **ORM:** Spring Data JPA / Hibernate
- **Template Engine:** Thymeleaf
- **Build Tool:** Maven

---

## 📂 Project Structure

```text
src/main/java/com/ankit/url_shortener/
├── UrlShortenerApplication.java     # Main Spring Boot application entry point
├── controller/
│   ├── UrlApiController.java        # REST API endpoints for shortening and retrieving URLs
│   └── UrlWebController.java        # Web controller for Thymeleaf views
├── DTO/
│   └── ShortUrlRequest.java         # Data Transfer Object for URL requests
├── exception/
│   ├── GlobalExceptionHandler.java  # Global exception handler
│   └── UrlNotFoundException.java    # Custom exception for missing URLs
├── model/
│   └── ShortUrl.java                # JPA Entity representing stored URLs and analytics
├── repository/
│   └── ShortUrlRepository.java      # Spring Data JPA repository for database operations
└── service/
    └── UrlShortenerService.java     # Business logic for code generation, click tracking, & duplication checks
```

---

## ⚙️ Configuration & Setup

### 1. Prerequisites
- **Java 21** installed
- **Maven** installed (or use the included `./mvnw` wrapper)
- **MySQL Server** running locally

### 2. Environment Variables (`.env`)
Create a `.env` file in the root directory of your project with your MySQL credentials:

```properties
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

### 3. Database Setup
Create a MySQL database named `url_shortener`:
```sql
CREATE DATABASE url_shortener;
```

---

## 🏃‍♂️ Running the Application

You can run the application using Maven:

```bash
# Using Maven wrapper on Windows
mvnw.cmd spring-boot:run

# Or on Linux/macOS
./mvnw spring-boot:run
```

The application will start on port `8080` (`http://localhost:8080`).

---

## 🔌 API Endpoints

| Method | Endpoint | Description | Request Body / Params |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/url` | Creates or returns an existing short URL | `{"originalUrl": "https://example.com"}` |
| `GET` | `/api/url/{shortCode}` | Retrieves original URL details & increments click count | Path Variable: `shortCode` |
| `GET` | `/api/url/all-codes` | Retrieves a list of all generated short codes | None |
| `GET` | `/home` | Renders the web interface (`index.html`) | None |

---

## 📝 License

This project is open-source and available under the [MIT License](LICENSE).
