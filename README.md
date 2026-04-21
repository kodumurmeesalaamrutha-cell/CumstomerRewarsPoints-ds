# 🏆 Customer Rewards Program - Spring Boot Application

##Overview
This is a Spring Boot REST API that calculates reward points for customers based on their purchase transactions over a period of time.

## Features
- Monthly reward calculation
- Total reward points
- Multiple customer support
- Exception handling
- Unit & integration tests

## Reward Rules
- 2 points per dollar above $100
- 1 point per dollar between $50–$100

## API Endpoint
GET /rewards`
Returns reward points grouped by customer.

## Tech Stack
- Java 17
- Spring Boot
- JUnit 5
---
##Sample Response

```json
{
  "customers": {
    "C1": {
      "JANUARY": 90,
      "FEBRUARY": 25,
      "MARCH": 250,
      "TOTAL": 365
    },
    "C2": {
      "JANUARY": 10,
      "FEBRUARY": 110,
      "MARCH": 40,
      "TOTAL": 160
    }
  }
}