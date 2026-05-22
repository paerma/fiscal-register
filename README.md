# Fiscal Register (JavaFX)

A simple desktop Point-of-Sale (POS) application built with Java and JavaFX that simulates a retail store fiscal register.

The application features basic shopping cart management, price calculation with dynamic tax rates, and transaction history logging.

## Features
* Shopping cart: add products by entering their ID or generate a random product for testing.
* Polymorphic document types: automatically calculates totals and PTU taxes for **Receipts (Paragon, 8% tax)** and **Invoices (Faktura, 23% tax)**.
* Data persistence: saves finalized transactions into a local text database (`transactions.txt`) with real-time date and timestamps.
* History viewer: view and instantly refresh recent transaction history logs directly inside the graphical interface.

## Tech Stack
* **Java** (version 21 or higher)
* **JavaFX**
* Build tool: **Maven**

## How to Run (Linux)

Follow these steps to run the application on Linux.

### Prerequisites
Make sure you have JDK 21 (or higher) installed. You can check your version by running `java -version`.

### Installation & Launch
Copy and run the following commands in your terminal:

git clone https://github.com/paerma/fiscal-register.git

cd fiscal-register

chmod +x mvnw

./mvnw clean javafx:run

(Alternatively, you can just open this project in IntelliJ IDEA or Eclipse and run the Application.java class directly)
