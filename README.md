# AHAR – Food Ordering and Management System

AHAR is a web-based food ordering and management system developed using Spring Boot and MySQL. It allows customers to explore food items and place orders, while administrators can manage food items and customer orders.

## Features

- Browse food items by categories.
- View food details.
- Place food orders.
- Admin login and authentication.
- Admin dashboard.
- Add, edit, and manage food items.
- View and manage customer orders.
- Customer profile and contact pages.

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Thymeleaf
- HTML, CSS, JavaScript
- MySQL
- Maven

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/wahida206/AHAR.git
cd AHAR
```

### 2. Create MySQL Database

```sql
CREATE DATABASE ahar_db;
```

### 3. Configure Database

Copy `application.properties.example` and rename the copy to `application.properties`.

Update your MySQL username, password, and admin credentials.

Do not upload real credentials to GitHub.

### 4. Run the Application

On Windows, open the project terminal and run:

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Open in Browser

http://localhost:8080/home

## Developer

**Wahida Jannat Sadia**

Department of Computer Science and Engineering (CSE)

GitHub: https://github.com/wahida206

## Repository

https://github.com/wahida206/AHAR
