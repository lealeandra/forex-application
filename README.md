# Forex Application

A Spring Boot application for managing and retrieving foreign exchange (Forex) rates.

## Features
- REST API for currency rates
- Integrated with database (H2/PostgreSQL)
- Maven build system

## How to Run
1. Clone the repository: `git clone https://github.com/lealeandra/forex-application.git`
2. Navigate to the project folder: `cd forex-application`
3. Run the application: `mvn spring-boot:run`
4. Open http://localhost:8080 in your browser.

## API Endpoints
- `GET /api/rates` - Get all currency rates
- `GET /api/rates/{currency}` - Get rate for a specific currency
