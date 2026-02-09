# 🚗 Car Washing Application (Spring Boot)

## 📌 Project Overview
The Car Washing Application is a backend REST API developed using Spring Boot.  
It allows customers to book car washing services based on availability of cleaners in the same area.  
The application supports different service packages and cleaning types and ensures proper business rule validation.

---

## ✅ Business Rules Implemented
The application enforces real-world business rules to ensure correct service booking.  
A cleaner is assigned to a booking only if the cleaner is currently available.  
Additionally, the customer and cleaner must belong to the same area; otherwise, the service request is rejected.  
The booking end date is automatically calculated based on the selected package duration.  
Once a booking is confirmed, the assigned cleaner’s availability is updated accordingly.  
Proper exception handling is implemented to handle cases where services are unavailable or invalid data is provided.

---

## 🧪 Testing
All REST APIs were tested using Swagger UI to validate request and response flows.  
The database records were verified using MySQL to ensure correct data persistence.  
One-to-Many relationships between Customer–Booking and Cleaner–Booking were validated using GET APIs.

---

## ▶️ How to Run the Application
First, clone the project repository to your local system.  
Configure the MySQL database and update the database credentials in the `application.yml` file.  
Run the Spring Boot application using your IDE or command line.  
After the application starts successfully, open Swagger UI in the browser to test the APIs.

Swagger URL:

## 🛠️ Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Swagger UI
- Lombok

---

## 📂 Application Modules

### 👤 Customer
- Stores customer details such as name, phone number, and area
- One customer can have multiple bookings

### 🧑‍🔧 Cleaner
- Stores cleaner details like experience, salary, area, and availability
- One cleaner can handle multiple bookings over time

### 📦 Package
- Defines service packages:
  - Weekly
  - Monthly
  - Yearly
- Each package contains duration and price

### 🧽 Cleaning Type
- Defines the type of service:
  - Full Clean
  - Outer Clean + Watering

### 📅 Booking
- Connects Customer, Cleaner, Package, and Cleaning Type
- Automatically calculates end date
- Assigns cleaner based on area and availability

---

## 🔗 Entity Relationships
- One Customer → Many Bookings
- One Cleaner → Many Bookings
- Many Bookings → One Package
- Many Bookings → One Cleaning Type

---

## 🌐 REST API Endpoints

### Customer APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | /customers | Create a customer |
| GET | /customers | Get all customers |
| PUT | /customers/{id} | Update customer |
| DELETE | /customers/{id} | Delete customer |

---

### Cleaner APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | /cleaners | Create a cleaner |
| GET | /cleaners | Get all cleaners |
| PUT | /cleaners/{id} | Update cleaner |
| DELETE | /cleaners/{id} | Delete cleaner |

---

### Package APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | /packages | Create package |
| GET | /packages | Get all packages |

---

### Cleaning Type APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | /cleaning-types | Create cleaning type |
| GET | /cleaning-types | Get cleaning types |

---

### Booking APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | /bookings | Create booking |

---



<img width="1705" height="807" alt="image" src="https://github.com/user-attachments/assets/c6cf0c60-f144-49a0-a2cf-c9daaa711729" />
<img width="1639" height="826" alt="image" src="https://github.com/user-attachments/assets/a832b1ca-f653-4995-af6a-91f835163cdf" />
<img width="1492" height="795" alt="image" src="https://github.com/user-attachments/assets/d170a166-5063-421f-9dd1-95c787ca83a3" />
<img width="1642" height="528" alt="image" src="https://github.com/user-attachments/assets/9f4cea37-f0b0-4f43-a06e-8f66c3902a77" />
