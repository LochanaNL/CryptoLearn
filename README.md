# 🚀 CryptoLearn
![Dashboard](screenshots/dashboard1.png)
A full-stack cryptocurrency portfolio simulation and learning platform that enables users to explore cryptocurrency investing without using real money. CryptoLearn combines portfolio management, real-time market data, and educational content to help beginners learn and practice cryptocurrency trading concepts.

---

## 📖 Overview

CryptoLearn is built using React, Spring Boot, and MySQL to provide an interactive learning experience for cryptocurrency enthusiasts. The platform allows users to create virtual portfolios, buy and sell cryptocurrencies using live market prices, monitor holdings, track profit and loss, maintain a watchlist, and improve their knowledge through lessons and quizzes.

The application integrates real-time cryptocurrency data from the CoinGecko API and follows a modern client-server architecture using REST APIs.

---

## ✨ Features

### User Management

* User Registration
* Secure Login and Authentication
* Password Encryption using BCrypt

### Cryptocurrency Dashboard

* View Cryptocurrency List
* Live Market Prices
* Market Cap and Price Change Information
* Search and Filter Coins

### Portfolio Management

* Virtual Cryptocurrency Trading
* Buy and Sell Cryptocurrencies
* Portfolio Value Tracking
* Profit/Loss Calculation
* Holdings Management

### Watchlist

* Add Coins to Watchlist
* Remove Coins from Watchlist
* Quick Access to Favorite Cryptocurrencies

### Transaction History

* Record Buy Transactions
* Record Sell Transactions
* Complete Trading History

### Learning Module

* Cryptocurrency Fundamentals
* Blockchain Concepts
* Educational Lessons

### Quiz Module

* Interactive Quizzes
* Knowledge Assessment
* Instant Results and Scores

---

## 🛠️ Technology Stack

### Frontend

* React.js
* Vite
* Axios
* CSS

### Backend

* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* BCrypt

### Database

* MySQL

### External API

* CoinGecko API

### Tools

* Maven
* Git
* GitHub

---

## 🏗️ System Architecture

     text
React Frontend
       │
       ▼
Spring Boot REST APIs
       │
       ▼
      MySQL
       │
       ▼
 CoinGecko API


---

## 📸 Screenshots
### Login Page

![Login Page](screenshots/login.png)

### Registration Page

![Registration Page](screenshots/register.png)

### Dashboard

![Dashboard](screenshots/dashboard1.png)

### Holdings

![Holdings](screenshots/holdings.png)

### Buy Cryptocurrency

![Buy Crypto](screenshots/buy.png)

### Sell Cryptocurrency

![Sell Crypto](screenshots/sell.png)

### Transactions

![Transactions](screenshots/transactions.png)

### Lessons

![Lessons](screenshots/lessons.png)

### Quiz Module

![Quiz](screenshots/quiz.png)

---

## 📂 Project Structure

```text
cryptolearn/
│
├── src/
│   └── Spring Boot Backend
│
├── cryptolearn-frontend/
│   └── React Frontend
│
├── pom.xml
└── README.md
```

---

## ⚙️ Installation & Setup

### Backend

1. Clone the repository
2. Configure MySQL database
3. Update application.properties
4. Run the Spring Boot application

```bash
mvn spring-boot:run
```

### Frontend

Navigate to frontend folder:

```bash
cd cryptolearn-frontend
npm install
npm run dev
```

---

## 🎯 Learning Outcomes

This project demonstrates:

* Full-Stack Web Development
* REST API Development
* Frontend and Backend Integration
* Database Design and Management
* Authentication and Security
* Real-Time API Integration
* State Management in React
* CRUD Operations using Spring Boot

---

## 🚀 Future Enhancements

* JWT Authentication
* Advanced Portfolio Analytics
* Cryptocurrency Price Charts
* Email Verification
* Responsive Mobile Design
* Dark/Light Theme Toggle
* AI-Based Learning Recommendations

---

## 👨‍💻 Author

**Lochana Lokhande**

CryptoLearn was developed as a full-stack project to combine cryptocurrency education with practical portfolio simulation, helping users learn and explore digital asset investing in a risk-free environment.
