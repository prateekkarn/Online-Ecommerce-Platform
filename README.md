# Online E-Commerce Platform

A Java 17 console-based e-commerce project demonstrating OOP, inheritance, encapsulation, generic collections, synchronization, JDBC, MySQL, prepared statements and transaction-based order placement.

## Requirements
- JDK 17 or newer
- MySQL 8.x
- Maven 3.8+

## Database setup
Run `src/main/resources/db/schema.sql` in MySQL Workbench or the MySQL command line. It creates the `ecommerce` database and required tables and inserts one sample product.

## Configure database credentials
Set these environment variables in your operating system or IntelliJ Run Configuration:
- `ECOM_DB_URL=jdbc:mysql://localhost:3306/ecommerce?useSSL=false&serverTimezone=UTC`
- `ECOM_DB_USER=root` (or your MySQL user)
- `ECOM_DB_PASSWORD=your_actual_mysql_password`

Never commit passwords or put them in Java source code. If a password was previously committed publicly, change it.

## Run
```bash
mvn clean compile
mvn exec:java
```

Open this folder in IntelliJ IDEA as a Maven project and run `com.ecommerce.Main`.

## Features / concepts
- OOP classes, encapsulation and inheritance (`Buyer` and `Seller` extend `User`)
- Generic product catalogue using `Map`, `List` and `Optional`
- Synchronized in-memory stock operations
- JDBC using environment-based credentials, try-with-resources and `PreparedStatement`
- Transactional order placement with row locking, stock validation, commit and rollback

## Project structure
```
src/main/java/com/ecommerce/
  Buyer.java
  DatabaseDAO.java
  Main.java
  Order.java
  Product.java
  ProductCatalog.java
  Seller.java
  User.java
src/main/resources/db/schema.sql
pom.xml
README.md
```

## Scope
This is a Java console application. It is not a deployed JSP/Servlet website; a web UI, authentication flow and production payment gateway are not included.
