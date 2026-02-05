# Cosmic Boundary (JavaBasics_Task_69_V0.1)

## 📖 Description
This project simulates an exploration into the limits of numerical calculations. It investigates how Java's `double` type handles division by zero, representing states like **Infinity** that exist beyond standard arithmetic results.

## 📋 Requirements Compliance
Task 69:
**Divide 1.0 by 0.0 and validate the result as infinity.**

**Requirements:**
- Declare a `double` variable named `cosmicEvent` and assign it the result of `1.0 / 0.0`.
- Display the value of `cosmicEvent` to the console.
- Use the `Double.isInfinite()` method to confirm the state of the variable.
- Output the validation result to the console.

## 🚀 Architectural Stack
- **IEEE 754 Compliance**: Understanding how floating-point standards define special values like Infinity and NaN.
- **State Validation**: Utilizing built-in wrapper class methods (`Double.isInfinite`) for logical verification of numerical states.

## 🏗️ Implementation Details
- **Division by Zero**: Unlike integer division (which throws an exception), floating-point division by zero in Java results in `Infinity`.
- **The Infinity Constant**: Java represents this state as `Double.POSITIVE_INFINITY`, allowing calculations to continue without crashing the program.

## 📋 Expected result
```text
Cosmic Event value: Infinity
Is it infinite? true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── CosmicBoundary.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class CosmicBoundary {
    public static void main(String[] args) {
        double cosmicEvent = 1.0 / 0.0;

        System.out.println("Cosmic Event value: " + cosmicEvent);

        boolean isBeyondLimits = Double.isInfinite(cosmicEvent);

        System.out.println("Is it infinite? " + isBeyondLimits);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
