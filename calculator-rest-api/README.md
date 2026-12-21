# Calculator REST API

A beginner-friendly REST API built with Java 23 and Spring Boot. It performs addition, subtraction, multiplication, and division.

## Requirements
- JDK 23 (or compatible JDK 17+; update `java.version` in `pom.xml` if needed)
- Maven 3.6+
- Postman (optional)

## Run the project
1. Extract the ZIP file.
2. Open the `calculator-rest-api` folder in VS Code, Eclipse, or STS.
3. Open a terminal in the project folder.
4. Run:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

## API endpoints

All endpoints use HTTP GET and accept two query parameters, `a` and `b`.

| Operation | Method and URL | Example result |
|---|---|---|
| Addition | `GET /api/calculator/add?a=10&b=5` | 15 |
| Subtraction | `GET /api/calculator/subtract?a=10&b=5` | 5 |
| Multiplication | `GET /api/calculator/multiply?a=10&b=5` | 50 |
| Division | `GET /api/calculator/divide?a=10&b=5` | 2 |

Example full URL:
`http://localhost:8080/api/calculator/add?a=10&b=5`

Example JSON response:

```json
{
  "operation": "addition",
  "a": 10.0,
  "b": 5.0,
  "result": 15.0
}
```

Division by zero returns HTTP 400 with:
```json
{
  "error": "Cannot divide by zero"
}
```

## Project structure

```text
calculator-rest-api
├── src
│   └── main
│       ├── java/com/example/calculator
│       │   ├── CalculatorRestApiApplication.java
│       │   ├── controller/CalculatorController.java
│       │   └── service/CalculatorService.java
│       └── resources/application.properties
├── pom.xml
└── README.md
```

## Concepts covered
- `@SpringBootApplication`
- `@RestController`
- `@RequestMapping`
- `@GetMapping`
- `@RequestParam`
- Constructor-based Dependency Injection
- `@Service`
- `ResponseEntity`
- HTTP status code 400
