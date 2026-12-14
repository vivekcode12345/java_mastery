# Java Mastery Course

A structured collection of Java practice programs organized by topic, progressing from fundamentals to intermediate concepts. Ideal for beginners learning Java through hands-on examples.

## 📚 Course Structure

| Module | Topic | Description | Files |
|--------|-------|-------------|-------|
| **01_Basics** | Java Fundamentals | Hello World, variables, type conversion, operators | 6 |
| **02_CLI** | Command-Line Arguments | Reading `args[]`, basic I/O | 2 |
| **03_StringDemo** | String Handling | String creation, methods, comparison, immutability | 2 |
| **04_ScannerDemo** | User Input | `Scanner` class, parsing integers, interactive programs | 3 |
| **05_DeciDemo** | Decision Making | `if/else`, `else if`, ternary operator, nested conditions | 5 |
| **06_Loop** | Control Flow - Loops | `while`, `for`, `do-while`, loop patterns | 1 |

## 🚀 Quick Start

### Prerequisites
- Java JDK 8+ installed (`java -version` to verify)

### Compile & Run
```bash
# Navigate to any module directory
cd 01_Basics

# Compile
javac Test.java

# Run
java Test
```

### Run Any Example
```bash
# From repo root
javac 01_Basics/Typcon.java && java -cp 01_Basics Typcon

# Or compile all at once
javac */*.java
```

## 📖 Module Details

### 01_Basics — Java Fundamentals
| File | Concept |
|------|---------|
| `Test.java` | Basic `main` method, `System.out.println` |
| `Typcon.java` | Explicit casting (`long` → `int`), narrowing conversion |
| `Typecon2.java` | Implicit widening (`byte` + `byte` → `int`) |
| `Operator.java` | Relational operators (`>`, `<`, `==`) |
| `Operator2.java` | Arithmetic, logical, bitwise operators |
| `Display.java` | Output formatting, escape sequences |

### 02_CLI — Command-Line Arguments
| File | Concept |
|------|---------|
| `Example1.java` | Accessing `args[0]`, string concatenation |
| `Example2.java` | Multiple arguments, argument parsing |

### 03_StringDemo — String Handling
| File | Concept |
|------|---------|
| `Example1.java` | `new String()`, `charAt()`, reference vs value equality (`==`) |
| `Example2.java` | String methods: `length()`, `toUpperCase()`, `equals()`, `substring()` |

### 04_ScannerDemo — User Input
| File | Concept |
|------|---------|
| `Example1.java` | Basic `Scanner`, `nextInt()`, sum of two numbers |
| `Example2.java` | `nextDouble()`, `nextLine()`, mixed input types |
| `Example3.java` | Input validation, `hasNextInt()` |

### 05_DeciDemo — Decision Making
| File | Concept |
|------|---------|
| `Example1.java` | Positive/negative/zero check with `if/else if/else` |
| `Example2.java` | Nested conditions, grade calculator |
| `GreatestNum.java` | Finding max of three numbers |
| `Ternary.java` | Ternary operator (`? :`) for even/odd check |
| `WeedDay.java` | Switch-case equivalent with days of week |

### 06_Loop — Control Flow Loops
| File | Concept |
|------|---------|
| `sumN.java` | `while` loop — sum of first N natural numbers |

## 🛠 Development

### Project Structure
```
JAVA COURSE/
├── 01_Basics/       # Fundamentals
├── 02_CLI/          # Command-line args
├── 03_StringDemo/   # String API
├── 04_ScannerDemo/  # User input
├── 05_DeciDemo/     # Conditionals
├── 06_Loop/         # Loops
├── .gitignore       # Ignore compiled files & IDE artifacts
└── README.md
```

### Adding New Examples
1. Create `.java` file in appropriate module folder
2. Use package-private class (no `public class` unless filename matches)
3. Test locally: `javac Module/File.java && java -cp Module ClassName`
4. Commit and push

## 📝 Notes
- All examples use **package-private classes** (no `public` modifier) — allows multiple classes per file
- No build tools (Maven/Gradle) — intentional simplicity for learning
- Compiled `.class` files are **gitignored**
- Each file is self-contained and runnable independently

## 🤝 Contributing
1. Fork the repo
2. Add examples in the correct module folder
3. Follow existing naming conventions (`PascalCase` for class names)
4. Submit a PR

## 📄 License
MIT License — free for educational use.