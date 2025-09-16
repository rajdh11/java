# Copilot Instructions for `assigment8` Java Project

## Project Overview
This is a simple Java project focused on modeling employee details. The main file is `Employeedetail.java`, which is intended to define an `Employee` class with attributes for name, id, and salary, and a method to display these details.

## Key Patterns & Conventions
- **Single-Class Structure:** The project currently uses a single file and class. All logic is expected to reside in `Employeedetail.java`.
- **Naming:** Class and file names use PascalCase. Follow this convention for any new classes.
- **Attributes:** Employee attributes should include `name` (String), `id` (int or String), and `salary` (double or int).
- **Display Method:** Implement a method (e.g., `displayDetails()`) to print employee information to the console.
- **Main Method:** If adding a main method for testing, use the standard Java entry point: `public static void main(String[] args)`.

## Developer Workflows
- **Build:** Compile with `javac Employeedetail.java`.
- **Run:** Execute with `java Employeedetail` (if a main method exists).
- **No External Dependencies:** The project does not use external libraries or build tools.

## Example Pattern
```java
public class Employeedetail {
    private String name;
    private int id;
    private double salary;

    public Employeedetail(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}
```

## Guidance for AI Agents
- Focus on simplicity and clarity; avoid introducing unnecessary complexity.
- Keep all code in `Employeedetail.java` unless the project expands.
- Use standard Java coding conventions unless otherwise specified.
- If adding new features, document them in this file for future agents.

---
If any conventions or workflows are unclear or missing, please ask the user for clarification or examples from their development process.
