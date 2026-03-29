# Mini JabRef (GSoC Preparation Project)

## 📌 Overview
This is a mini version of JabRef built using Java and PostgreSQL.  
It demonstrates how bibliographic entries can be stored, searched, and managed using a database backend.

## 🚀 Features
- 🔍 Search by Title
- 👤 Search by Author
- 🔄 Combined Search (Title + Author)
- 🗄 PostgreSQL Database Integration
- 💻 Java Swing UI

## 🛠 Tech Stack
- Java (JDK 21)
- PostgreSQL
- JDBC
- Swing (UI)

## 📂 Project Structure
- `entries` table → stores title and year  
- `authors` table → stores author names  
- `entry_author` → mapping between entries and authors  

## ▶️ How to Run
1. Setup PostgreSQL database
2. Update DB credentials in code
3. Run `SearchUI.java`

## 🎯 Goal
This project is part of my preparation for Google Summer of Code (GSoC), aiming to contribute to JabRef by implementing a PostgreSQL backend.

## 👩‍💻 Author
Savitha
