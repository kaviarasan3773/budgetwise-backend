# BudgetWise Backend

Backend application for the BudgetWise personal finance management system.

## Project Description

BudgetWise is a personal finance management application designed to help users manage and track their financial activities such as income, expenses, investments, savings, and financial reports.

This repository contains the backend implementation of the application, providing REST APIs for authentication, user management, financial transactions, dashboard data, and financial reports.

---

## Technologies Used

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT Authentication
* MySQL
* Maven
* REST APIs
* Lombok
* JavaMail / SMTP

---

## Features

### Authentication & Security

* User Registration
* User Login
* JWT-based Authentication
* Protected REST APIs
* BCrypt Password Encryption
* Forgot Password
* Password Reset using Email Link
* Time-limited Password Reset Token
* Change Password
* Account Status Validation
* Secure Password Handling

### User Management

* User Profile
* View Profile
* Edit Profile
* Change Password
* User Role Management
* User Account Status

### Income Management

* Add Income
* View Income
* Update Income
* Delete Income
* Income Type Management
* Income Source Management
* Income Amount Tracking
* Income Date Tracking
* Income Month Tracking
* Remarks
* Income Filtering
* Date Range Filtering

### Expense Management

* Add Expense
* View Expenses
* Update Expense
* Delete Expense
* Expense Category Management
* Expense Amount Tracking
* Expense Date Tracking
* Remarks
* Expense Filtering
* Date Range Filtering

### Investment Management

* Add Investment
* View Investments
* Update Investment
* Delete Investment
* Investment Type Management
* Investment Name Management
* Investment Amount Tracking
* Investment Date Tracking
* Remarks
* Investment Filtering
* Date Range Filtering

### Dashboard

* Total Income
* Total Expenses
* Total Investments
* Net Savings
* Net Cash Flow
* Savings Percentage
* Investment Percentage
* Financial Period Filtering
* Financial Overview
* Expense Category Analysis
* Recent Transactions

### Financial Reports

* Financial Summary
* Income Analysis
* Expense Analysis
* Investment Analysis
* Savings Analysis
* Financial Period Filtering
* Custom Date Range Analysis
* Report Pagination

### Email Service

* Password Reset Email
* Secure Password Reset Link
* Reset Token Expiration
* SMTP-based Email Delivery

---

## Password Reset Flow

The password recovery process works as follows:

```text
User selects Forgot Password
          ↓
Enters registered email
          ↓
Backend verifies the email
          ↓
Secure reset token is generated
          ↓
Reset token is stored with expiry time
          ↓
Password reset link is sent by email
          ↓
User opens the reset link
          ↓
User enters a new password
          ↓
Backend validates the reset token
          ↓
New password is encrypted
          ↓
Password is updated
          ↓
User can log in with the new password
