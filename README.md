Expense Tracker Application
📌 Project Overview

This project is a full-stack Expense Tracker application built to understand and demonstrate how a backend REST API can interact with a simple frontend UI. The application allows users to add, view, and delete expenses (products) using a clean RESTful architecture.

The project focuses on learning-by-building, where the goal was not just to create features but to clearly understand how frontend and backend communicate, how APIs work, and how real-world applications are structured.

🎯 What This Project Does

The Expense Tracker application provides the following features:

➕ Add a new expense (product) with name, price, and description

📄 View all added expenses in a list format

❌ Delete an expense with a single click

🔄 Automatically refresh the UI after add/delete operations

The frontend interacts with the backend using HTTP requests (GET, POST, DELETE), making it a proper REST-based application.

🛠️ Technologies Used
Backend (Spring Boot)

Java

Spring Boot

Spring Web (REST APIs)

Spring Data JPA

Hibernate

MySQL / H2 Database (depending on configuration)

Maven

Frontend

HTML (UI structure)

CSS (basic styling)

JavaScript (Fetch API for API calls)

Tools

Postman (API testing)

Git & GitHub (version control)

VS Code / IntelliJ IDEA

🧩 Problem Statement

While learning Spring Boot, a common confusion arises:

How does frontend talk to backend?

How are REST APIs consumed in real applications?

How to handle CORS and same-origin issues?

How CRUD operations work end-to-end?

This project was built to solve these exact problems practically instead of only reading theory.

✅ Problems Solved Through This Project

Frontend–Backend Communication
Implemented REST APIs and consumed them using JavaScript Fetch API.

CORS & Same-Origin Understanding
Learned when @CrossOrigin is needed and when it is not (same server vs different ports).

RESTful API Design
Designed clean endpoints like:

GET /api/product

POST /api/product

DELETE /api/product/{id}

Real-Time UI Update
UI updates dynamically without page reload after add/delete operations.

Layered Architecture
Followed proper separation:

Controller Layer

Service Layer

Repository Layer

🧠 Key Learnings

One port can serve only one server

Why frontend and backend ports matter

How REST APIs are actually consumed in browsers

Importance of proper request mapping

Clean code and maintainable structure

🔧 Improvements Made During Development

Refactored API endpoints to follow REST conventions

Fixed incorrect request mappings

Removed unnecessary CORS usage when serving frontend from Spring Boot

Improved UI responsiveness using JavaScript instead of page reloads

Improved project structure for scalability

🚀 Future Improvements (Planned)

✏️ Edit/Update expense (PUT API)

🔍 Search and filter expenses

📊 Expense summary and analytics

🔐 Authentication & Authorization (Spring Security + JWT)

⚛️ Frontend using React

☁️ Deployment on cloud (AWS / Render / Railway)

🎯 Goal of This Project

The main goal of this project is:

To become confident in building real-world backend applications and connecting them with frontend UI.

This project acts as a foundation for:

Advanced Spring Boot applications

Microservices

Secure APIs

Full-stack development

How to Run the Project

Clone the repository

git clone 

Open in IDE (IntelliJ / VS Code)

Run Spring Boot application

Open browser

connect with me :- https://www.linkedin.com/in/coder-krishna-nand-mishra/
