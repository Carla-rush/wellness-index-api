# Wellness Index API

A Spring Boot REST API that calculates a personalised wellness score and returns tailored support recommendations based on seven daily health metrics.

## How it works

The user submits scores (1–10) for seven metrics. The API returns a weighted wellness index, a capacity label, flagged drains, and recommended tools to focus on.

### Scoring weights

| Metric | Direction | Weight |
|---|---|---|
| Sleep | Higher = better | 20% |
| Stress | Lower = better | 20% |
| Workout recovery | Higher = better | 15% |
| Energy | Higher = better | 15% |
| Cravings | Lower = better | 10% |
| Focus | Higher = better | 10% |
| Body image | Higher = better | 10% |

### Capacity bands

| Wellness index | Label |
|---|---|
| 0–39 | Low capacity |
| 40–69 | Moderate capacity |
| 70–100 | High capacity |

## Endpoint

### `POST /wellness/calculate`

**Request body**

```json
{
  "sleep": 7,
  "workoutRecovery": 6,
  "stress": 4,
  "energy": 7,
  "cravings": 3,
  "focus": 6,
  "bodyImage": 8
}
```

All fields are required. Each value must be between **1 and 10** (inclusive) — requests outside this range return `400 Bad Request`.

**Response**

```json
{
  "wellnessIndex": 72,
  "capacity": "High capacity",
  "mainDrains": "No major drains flagged",
  "priorityToSupport": "Meal consistency",
  "secondarySupports": [],
  "recommendedTools": [
    "Meal planner"
  ]
}
```

| Field | Description |
|---|---|
| `wellnessIndex` | Weighted score from 0–100 |
| `capacity` | Low / Moderate / High capacity |
| `mainDrains` | Comma-separated list of flagged low-scoring areas |
| `priorityToSupport` | The highest-priority area to work on |
| `secondarySupports` | Up to two additional support areas |
| `recommendedTools` | Ordered list of tools mapped to support areas |

## Running locally

**Prerequisites:** Java 17, Maven (or use the included `./mvnw` wrapper)

```bash
./mvnw spring-boot:run
```

The API runs on `http://localhost:8080`.

**Run tests**

```bash
./mvnw test
```

## Tech stack

- Java 17
- Spring Boot 4
- Lombok
- Jakarta Bean Validation