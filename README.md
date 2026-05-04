# City Catalog: Record Equality (JavaBasics_Task_387_V0.1)

## 📖 Description
In data-centric applications, comparing two objects based on their content rather than their memory address is a frequent requirement. This project explores the **Automatic Equality** feature of Java Records. Unlike standard classes where `equals()` must be manually implemented, Records automatically generate a structural equality check. This ensures that two separate instances with identical component values are considered equal, promoting reliable data handling in catalogs and collections.

## 📋 Requirements Compliance
- **Value-Based Comparison**: Utilized the automatically generated `equals()` method to compare city data.
- **Data Integrity**: Demonstrated that two independent instances with the same values are logically identical.
- **Concise Modeling**: Defined the `City` structure using the modern `record` syntax to minimize boilerplate code.

## 🚀 Architectural Stack
- Java 16+ (Records, Object Equality)

## 🏗️ Implementation Details
- **City**: A record representing a city with built-in value-based comparison logic.
- **CatalogLauncherApp**: The entry point for testing and verifying object equality.

## 📋 Expected result
```text
true
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_387/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── CatalogLauncherApp.java
    │                 └── catalog/
    │                     └── models/
    │                         └── City.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.catalog.models.City;

public class CatalogLauncherApp {

    public static void main(String[] args) {

        City city1 = new City("Paris", 2148327);
        City city2 = new City("Paris", 2148327);

        boolean areEqual = city1.equals(city2);

        System.out.println(areEqual);
    }
}
```
```java
package com.yurii.pavlenko.catalog.models;

public record City(String name, int population) {
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
