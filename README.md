# BFHL REST API — Java / Spring Boot

A Spring Boot REST API that accepts a POST request with a `data` array and separates its elements into **numbers** and **alphabets**.

---

## Endpoint

| Method | Route  | Description        |
|--------|--------|--------------------|
| POST   | /bfhl  | Process data array |

---

## Request Body

```json
{
  "data": ["A", "1", "334", "4", "R"]
}
```

## Response Body

```json
{
  "is_success": true,
  "user_id": "XYZ_XYZ_14122006",
  "email": "XYZ@gmail.com",
  "roll_number": "0827CS2311873",
  "numbers": ["1", "334", "4"],
  "alphabets": ["A", "R"]
}
```

---

## Local Development

### Prerequisites
- Java 17+
- Maven 3.8+

### Run locally

```bash
mvn clean package -DskipTests
java -jar target/bfhl-api.jar
```

API will be available at `http://localhost:8080/bfhl`

### Test with curl

```bash
# Example A — mixed data
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A","1","334","4","R"]}'

# Example B — numbers only
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["2","4","5","92"]}'

# Example C — alphabets only
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A","ABCD","DOE"]}'
```

---

## Deployment

### Option 1 — Heroku

```bash
heroku create your-app-name
git add .
git commit -m "initial commit"
git push heroku main
```

Your endpoint: `https://your-app-name.herokuapp.com/bfhl`

### Option 2 — Render.com (free, no credit card)

1. Push this repo to GitHub
2. Go to https://render.com → New → Web Service
3. Connect your GitHub repo
4. Render auto-detects `render.yaml` — click **Create Web Service**

Your endpoint: `https://your-app-name.onrender.com/bfhl`

### Option 3 — Railway.app

```bash
railway login
railway init
railway up
```

---

## Project Structure

```
bfhl-api/
├── src/main/java/com/bfhl/api/
│   ├── BfhlApiApplication.java        # Entry point
│   ├── controller/
│   │   └── BfhlController.java        # POST /bfhl endpoint + error handlers
│   ├── model/
│   │   ├── BfhlRequest.java           # Request DTO
│   │   └── BfhlResponse.java          # Response DTO
│   └── service/
│       └── BfhlService.java           # Business logic
├── src/main/resources/
│   └── application.properties
├── pom.xml
├── Procfile                           # Heroku
├── render.yaml                        # Render.com
└── system.properties                  # Heroku Java version
```
