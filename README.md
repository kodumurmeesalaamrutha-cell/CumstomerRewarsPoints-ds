# 🏆 Customer Rewards Program - Spring Boot Application

## 📌 Overview
This is a Spring Boot REST API that calculates reward points for customers based on their purchase transactions over a period of time.

The application calculates:
- Monthly reward points per customer
- Total reward points per customer

---

## 📊 Reward Rules

- 2 points for every dollar spent above $100
- 1 point for every dollar spent between $50 and $100
- 0 points for $50 or below

### Example:
$120 purchase →  
(20 × 2) + (50 × 1) = 90 points

---

## 🚀 API Endpoint

### GET `/rewards`

Returns reward points grouped by customer.

---

## 📤 Sample Response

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