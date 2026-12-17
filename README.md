# Core Java Business Management

A Java 17 / Maven learning project demonstrating object-oriented programming, Java Collections, Streams, Lambdas, and custom exception handling.

## Features
- Encapsulated `Customer` and `Product` models.
- Abstract `BusinessEntity` and inheritance for `Customer`.
- `Discountable` interface and polymorphic discount calculation.
- `List`, `Set`, and `Map` based in-memory product/customer/order storage.
- Stream filtering, sorting, grouping, and aggregation.
- Lambda-based predicates and comparators.
- Custom checked and unchecked exceptions.
- JUnit 5 tests.

## Requirements
- JDK 17+
- Maven 3.8+

## Run
```bash
mvn clean verify
```

## Main demo
```bash
mvn -q exec:java -Dexec.mainClass="com.cogniva.business.Main"
```
The project can also be run by opening `Main.java` in an IDE with Java support.
