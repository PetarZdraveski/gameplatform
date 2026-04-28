# Multiplayer Game Statistics and Leaderboard Analytics Platform

**Capstone Project — Petar Zdraveski (ID: 5761)**  
**Supervisor: Dr. Vladimir Radevski, PhD | Dr. Igor Lazov, PhD**

---

## Project Overview

A full-stack competitive multiplayer game statistics and ranking analytics platform.
The system simulates match data for a fictional competitive game environment and processes
the results to generate player statistics, rankings, and performance insights.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17, Spring Boot 3.2 |
| Database | MySQL 9.6 |
| ORM | Spring Data JPA / Hibernate |
| API Docs | Swagger / OpenAPI 3 |
| Frontend | HTML, CSS, JavaScript |
| Build Tool | Maven |

---

## Features

- **Player Management** — Create and manage player profiles
- **Match Recording** — Record match results between players
- **ELO Ranking Algorithm** — Dynamic player ratings based on match outcomes
- **Statistics Processing** — Win rate, K/D ratio, match history per player
- **Dynamic Leaderboard** — Real-time rankings sorted by ELO rating
- **ELO Progression Chart** — Visual rating history over time
- **Data Simulation** — Generate simulated match datasets for testing
- **REST API** — Full API with Swagger documentation

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.9+
- MySQL 9.6+

### Database Setup
```sql
CREATE DATABASE gameplatform;
```

### Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gameplatform
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Run the Application
```bash
mvn spring-boot:run
```

---

## Access Points

| Page | URL |
|---|---|
| Leaderboard | http://localhost:8080 |
| API Documentation (Swagger) | http://localhost:8080/swagger-ui/index.html |

---

## API Endpoints

### Players
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/players | Get all players |
| POST | /api/players | Create a new player |
| GET | /api/players/{id} | Get player by ID |
| GET | /api/players/{id}/stats | Get player statistics |
| GET | /api/players/{id}/history | Get match history |
| GET | /api/players/{id}/elo-history | Get ELO progression |
| GET | /api/players/leaderboard | Get leaderboard |

### Matches
| Method | Endpoint | Description |
|---|---|---|
| GET | /api/matches | Get all matches |
| POST | /api/matches | Record a match |
| POST | /api/matches/simulate | Simulate match data |

---

## ELO Algorithm

The platform implements the ELO rating system where:
- Each player starts with **1000 ELO points**
- Rating change is calculated based on match outcome and opponent strength
- K-Factor is set to **32** for dynamic rating changes

Formula: