# Tiling Optimizer

Full-stack application to calculate minimum cost for tiling a rectangular room.

## Problem

Given a room with dimensions L×W and three types of square tiles with different sizes and costs, find the optimal tile configuration that minimizes total cost.

## Tech Stack

- Backend: Java 17, Spring Boot 3.2.0
- Frontend: React 18, Vite
- Build: Maven, npm

## Running the Application

**Backend:**
```bash
cd backend
mvn spring-boot:run
```
Backend runs on `http://localhost:8080`

**Frontend:**
```bash
cd frontend
npm install
npm run dev
```
Frontend runs on `http://localhost:3000`

## API Endpoint

**POST** `/api/tiling/optimize`

Request:
```json
{
  "length": 6,
  "width": 4,
  "tiles": [
    {"side": 1, "cost": 2},
    {"side": 2, "cost": 3},
    {"side": 3, "cost": 6}
  ]
}
```

Response:
```json
{
  "tilesA": 0,
  "tilesB": 6,
  "tilesC": 0,
  "totalCost": 18.0
}
```

## Project Structure

```
assignment/
├── backend/          # Spring Boot API
│   └── src/
│       ├── main/
│       └── test/
└── frontend/         # React UI
    └── src/
```

## Algorithm

For each tile type:
1. Calculate tiles needed: `ceil(length/side) × ceil(width/side)`
2. Calculate cost: `tiles × cost_per_tile`
3. Select minimum cost option

Time complexity: O(1)
