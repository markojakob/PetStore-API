# PetStore-API Automated Test Report

## Project Overview
This project contains automated API tests for the Swagger Petstore.  
Tests are implemented in **Java** using **RestAssured** and **TestNG**.  

The tests cover functional, negative, and edge-case scenarios for **Pet** and **Store Order** endpoints.

---

## Endpoints Tested

### Pet Endpoints
| Endpoint         | Method | Test Scenarios |
|-----------------|--------|----------------|
| `/pet`           | POST   | Create pet with valid data, empty name |
| `/pet/{petId}`   | GET    | Get pet by valid ID, invalid ID (404) |
| `/pet/{petId}`   | DELETE | Delete pet by valid ID |

### Store Endpoints
| Endpoint                | Method | Test Scenarios |
|------------------------|--------|----------------|
| `/store/order`          | POST   | Create order with valid data, negative quantity |
| `/store/order/{orderId}`| GET    | Get order by valid ID, non-existent ID (404) |

---

## Test Scenarios

### Functional Tests
- Create pet and order with valid data  
- Get pet and order by valid ID  
- Delete pet by valid ID  

### Negative Tests
- Get pet/order with invalid or non-existent ID  
- Create order with negative quantity  

### Edge Cases
- Create pet with empty name  
- Create order with negative quantity  

---

## Observations / Issues
1. Non-existent IDs return `404` as expected.  
2. The API allows negative quantity for orders — included as an edge case.  
3. Functional endpoints behave correctly with valid payloads.  
4. Optional: Logs can be enabled in RestAssured for debugging.  

---

## Running Tests
Execute tests via Maven:

```bash
mvn test
