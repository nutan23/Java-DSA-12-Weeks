# Day 01 – Introduction to Java & Fundamentals

**12 Weeks of DSA Learning Journey | Day 01**

## 🎯 Today's Learning Goals

Today, I started my 12-week Data Structures and Algorithms (DSA) learning journey using Java.

Topics covered:

- Introduction to Java
- Features of Java
- JDK, JRE and JVM
- Java Program Structure
- Variables and Data Types
- Taking Input using Scanner
- Displaying Output
- Basic Java Syntax

---

## 1. Introduction to Java

Java is a high-level, object-oriented, class-based programming language developed by **James Gosling** at Sun Microsystems.

Java is widely used for:

- Software Development
- Web Applications
- Android Development
- Enterprise Applications
- Backend Development

### Features of Java

1. **Platform Independent:** Java programs can run on different operating systems using JVM.
2. **Object-Oriented:** Java supports classes and objects.
3. **Simple:** Java has easy-to-understand syntax.
4. **Secure:** Java provides security features.
5. **Robust:** Java supports exception handling and memory management.
6. **Portable:** Java bytecode can run on different platforms.

### How Java Works

Java follows the concept:

1. Write Java source code.
2. Compile the source code using the Java compiler.
3. Compiler generates bytecode.
4. JVM executes the bytecode.

**Flow:**

`Java Source Code (.java) → Compiler (javac) → Bytecode (.class) → JVM → Output`

---

## 2. JDK, JRE and JVM

### JVM – Java Virtual Machine

- Executes Java bytecode.
- Provides platform independence.
- Manages memory during program execution.

### JRE – Java Runtime Environment

- Provides the environment to run Java applications.
- Includes JVM and required libraries.

### JDK – Java Development Kit

- Used to develop Java applications.
- Includes JRE components and development tools such as the Java compiler.

**Remember:**

- JDK = Development
- JRE = Running Java applications
- JVM = Executing bytecode

---

## 3. Basic Structure of a Java Program

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Hello World");

    }
}
```

### Explanation

- `public`: Accessible from anywhere.
- `class`: Used to define a class.
- `Main`: Name of the class.
- `static`: Allows the main method to be called without creating an object.
- `void`: Method does not return a value.
- `main()`: Entry point of a traditional Java application.
- `String[] args`: Accepts command-line arguments.
- `System.out.println()`: Displays output.

### Output

```text
Hello World
```

---

## 4. Variables in Java

A variable is a named memory location used to store data.

### Syntax

```java
dataType variableName = value;
```

### Example

```java
int age = 21;
String name = "Nutan";
double percentage = 85.5;

System.out.println(age);
System.out.println(name);
System.out.println(percentage);
```

### Types of Variables

1. **Local Variable:** Declared inside a method, constructor or block.
2. **Instance Variable:** Declared inside a class but outside methods, without the static keyword.
3. **Static Variable:** Declared using the static keyword inside a class.

### Rules for Naming Variables

- Variable names cannot start with a number.
- Spaces are not allowed.
- Java keywords cannot be used as variable names.
- Variable names are case-sensitive.
- Use meaningful names.

Example:

```java
int studentAge = 21;
String studentName = "Nutan";
```

---

## 5. Data Types in Java

Data types define the type of value a variable can store.

Java has two main categories of data types:

### A. Primitive Data Types

| Data Type | Description              | Example           |
| --------- | ------------------------ | ----------------- |
| byte      | Small integer            | byte a = 10;      |
| short     | Short integer            | short b = 100;    |
| int       | Integer                  | int c = 500;      |
| long      | Large integer            | long d = 10000L;  |
| float     | Decimal number           | float e = 10.5f;  |
| double    | Double precision decimal | double f = 20.55; |
| char      | Single character         | char g = 'A';     |
| boolean   | True or False            | boolean h = true; |

### B. Non-Primitive Data Types

Examples:

- String
- Arrays
- Classes
- Interfaces

### Important Points

- `int` occupies 4 bytes.
- `double` occupies 8 bytes.
- `float` occupies 4 bytes.
- `char` occupies 2 bytes.
- `boolean` stores true or false.

---

## 6. Taking Input in Java

Java provides the Scanner class to take input from users.

The Scanner class belongs to the `java.util` package.

### Step 1: Import Scanner

```java
import java.util.Scanner;
```

### Step 2: Create Scanner Object

```java
Scanner sc = new Scanner(System.in);
```

### Step 3: Take Input

```java
int age = sc.nextInt();
```

### Common Scanner Methods

| Method        | Purpose               |
| ------------- | --------------------- |
| nextInt()     | Reads an integer      |
| nextFloat()   | Reads a float         |
| nextDouble()  | Reads a double        |
| next()        | Reads a single word   |
| nextLine()    | Reads a complete line |
| nextBoolean() | Reads a boolean       |

### Example Program

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");

        int age = sc.nextInt();

        System.out.println("Your age is: " + age);

        sc.close();
    }
}
```

### Output

```text
Enter your age: 21
Your age is: 21
```

---

## 7. Displaying Output in Java

Java provides two commonly used output statements.

### A. System.out.println()

Displays output and moves the cursor to the next line.

```java
System.out.println("Hello");
System.out.println("Java");
```

Output:

```text
Hello
Java
```

### B. System.out.print()

Displays output without automatically moving to the next line.

```java
System.out.print("Hello ");
System.out.print("Java");
```

Output:

```text
Hello Java
```

---

## 8. Basic Java Operators

Operators perform operations on variables and values.

| Operator | Meaning        | Example |
| -------- | -------------- | ------- |
| +        | Addition       | a + b   |
| -        | Subtraction    | a - b   |
| \*       | Multiplication | a \* b  |
| /        | Division       | a / b   |
| %        | Modulus        | a % b   |
| =        | Assignment     | a = 10  |
| ==       | Equal to       | a == b  |
| ++       | Increment      | a++     |
| --       | Decrement      | a--     |

### Example

```java
int a = 10;
int b = 3;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % b);
```

Output:

```text
13
7
30
3
1
```

**Important:** When both operands are integers, division gives an integer result.

For example: `10 / 3 = 3`

---

## 9. Important Java Keywords and Concepts

- `class` – Defines a class.
- `public` – Access modifier.
- `static` – Class-level member modifier.
- `void` – No return value.
- `new` – Creates an object.
- `final` – Prevents reassignment of a variable.
- `import` – Imports packages or classes.
- `int` – Integer data type.
- `String` – Stores text.

### Comments in Java

Single-line comment:

```java
// This is a single-line comment
```

Multi-line comment:

```java
/*
 This is a
 multi-line comment
*/
```

---

## 10. Practice Programs – Day 01

Programs to practise:

- [ ] Print Hello World.
- [ ] Print your name,college and year.
- [ ] Declare variables of different data types.
- [ ] Take an integer input and display it.
- [ ] Take two numbers and calculate their sum.
- [ ] Calculate subtraction of two numbers.
- [ ] Calculate multiplication of two numbers.
- [ ] Calculate division of two numbers.
- [ ] Find the remainder using the modulus operator.
- [ ] Take a user's name and display a welcome message.

### Program: Addition of Two Numbers

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sum = a + b;

        System.out.println("Addition = " + sum);

        sc.close();
    }
}
```

---

## 11. Day 01 Learning Summary

| Topic                  | Status    |
| ---------------------- | --------- |
| Introduction to Java   | Completed |
| Features of Java       | Completed |
| JDK, JRE, JVM          | Completed |
| Java Program Structure | Completed |
| Variables              | Completed |
| Data Types             | Completed |
| Scanner Class          | Completed |
| Input and Output       | Completed |
| Basic Operators        | Completed |
| Basic Java Syntax      | Completed |

## 12. Key Takeaways

1. Java is a platform-independent, object-oriented programming language.
2. JVM executes Java bytecode.
3. Variables store data.
4. Data types define what kind of data can be stored.
5. Scanner is used to take user input.
6. System.out.println() displays output with a new line.
7. System.out.print() displays output without a new line.
8. Java statements generally end with a semicolon.

---

## 🚀 What's Next?

**Day 02 – Java Fundamentals Continued**

The next learning session will focus on strengthening Java fundamentals before moving towards arrays and Data Structures & Algorithms.

**Consistency > Perfection**

One day completed. 83 days to go!

\#Java #DSA #LearningJourney #100DaysOfCode #Coding #JavaProgramming
