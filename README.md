# Digital Business Cards: Basic Encapsulation (JavaBasics_Task_248_V0.1)

## 📖 Description
A business card is a record of identity that shouldn't be altered by third parties. This project models this concept using **Encapsulation**. By declaring the `userName` field as `private` and only providing a `public` getter, we create a secure object. The only way to set the name is at the moment of the object's creation via a constructor, making the card "read-only" for the rest of its lifecycle in the program.

## 📋 Requirements Compliance
- **Data Hiding**: The `userName` field is marked `private`.
- **Constructor Initialization**: The name is strictly assigned during instantiation.
- **Controlled Retrieval**: Implemented `getUserName()` to provide safe access to the data.
- **Architectural Integrity**: Separated the data model from the application logic.

## 🚀 Architectural Stack
- Java 8+ (Encapsulation, Access Modifiers, Getters)

## 🏗️ Implementation Details
The interaction follows a simple flow:
1. **Instantiate**: `new UserCard("Daniel")` sets the hidden state.
2. **Retrieve**: `.getUserName()` asks the object to reveal its state.
3. **Protect**: Lack of setters prevents any future changes to the name.

## 📋 Expected result
```text
User name: Daniel
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_248/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── UserCard.java     (Model with private field)
    │                  └── SolutionApp.java  (Entry Point)
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class SolutionApp {

    public static void main(String[] args) {

        UserCard card = new UserCard("Daniel");

        System.out.println("User name: " + card.getUserName());
    }
}
```
```java
package com.yurii.pavlenko;

public class UserCard {

    private String userName;

    public UserCard(String name) {
        this.userName = name;
    }

    public String getUserName() {
        return userName;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
