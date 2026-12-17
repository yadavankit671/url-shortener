
## Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── example/
    │           └── shortener/
    │               ├── ShortenerApplication.java
    │               ├── model/
    │               │   └── ShortUrl.java
    │               ├── repository/
    │               │   └── ShortUrlRepository.java
    │               ├── service/
    │               │   └── UrlShortenerService.java
    │               ├── controller/
    │               │   ├── UrlApiController.java
    │               │   └── UrlWebController.java
    │               └── exception/
    │                   ├── UrlNotFoundException.java
    │                   └── GlobalExceptionHandler.java
    │
    └── resources/
        ├── application.properties
        └── templates/
            └── index.html
```
