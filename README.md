# Job Application Tracker

A recruiter-ready web application for tracking job applications, interview stages, deadlines, and follow-ups in one place.

## Why I built this
Freshers apply to many companies and often lose track of application status, interview dates, and job links. This project solves that problem with a clean dashboard and a structured application pipeline.

## Features
- Dashboard with total applications and pipeline counts
- Add, edit, delete, search, filter, and sort applications
- Track company, role, location, status, applied date, interview date, job link, and notes
- Upcoming interview view
- Responsive interface for desktop and mobile

## Tech Stack
- Java
- JDBC
- MySQL
- HTML
- CSS
- JavaScript

## Project Structure
```text
src/main/java/com/kiran/jobtracker/
  Application.java
  ApplicationRepository.java
  DatabaseConnection.java
  JobTrackerApp.java
src/main/resources/static/
  index.html
  styles.css
  app.js
database/
  schema.sql
```

## Database Setup
1. Create a MySQL database named `job_tracker`.
2. Run `database/schema.sql`.
3. Set environment variables `DB_URL`, `DB_USER`, and `DB_PASSWORD`.
4. Compile and run `JobTrackerApp` with the MySQL JDBC driver on the classpath.

## Author
T Krishna Kiran  
GitHub: https://github.com/TKRISHNAKIRAN  
LinkedIn: https://www.linkedin.com/in/t-krishna-kiran-bab203312
