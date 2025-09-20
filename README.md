# DSA-With-Java

[![Language: Java](https://img.shields.io/badge/language-Java-orange.svg)]()

## Overview
**DSA-With-Java** is a collection of data structures and algorithms implemented in Java.  
This repo is aimed at students and developers who want clear, well-commented implementations to study, practice, and contribute to. Implementations include classical algorithms (sorting, searching), backtracking, recursion problems, and common data structures.

## ✅ Features
- Clean and commented Java implementations of common DSA problems
- Example problems: N-Queens, Merge Sort, Recursion examples (Fibonacci, Power), basic data structures
- Ready-to-compile Java source files with simple instructions for running locally
- Beginner-friendly — good for learning and interview prep

## 📁 Suggested repository structure
```

DSA-With-Java/
├─ README.md
├─ src/
│  ├─ sorting/
│  │  ├─ MergeSort.java
│  │  └─ QuickSort.java
│  ├─ backtracking/
│  │  └─ NQueens.java
│  ├─ recursion/
│  │  ├─ Fibonacci.java
│  │  └─ PowerUsingRecursion.java
│  ├─ arrays/
│  │  └─ RemoveDuplicateInString.java
│  └─ utils/
│     └─ InputReader.java
├─ examples/
│  └─ run-examples.sh
└─ CONTRIBUTING.md

````
> Update the structure above to match your actual files — this is a recommended layout.

## 🛠 How to compile & run
Assuming you have Java (JDK) installed and `javac`/`java` on your PATH.

Compile a single file:
```bash
javac src/backtracking/NQueens.java
java -cp src backtracking.NQueens
````

Compile the entire `src` folder:

```bash
# From repo root
javac -d out $(find src -name "*.java")
# Run a class (use the package name if you added packages)
java -cp out backtracking.NQueens
```

If you prefer a build tool:

* Add a simple `pom.xml` (Maven) or `build.gradle` (Gradle) and run `mvn compile` / `gradle build`.

## 📌 Example snippets

### Merge Sort

`sorting/MergeSort.java` — contains an in-place merge sort implementation and a `main` to test it.

### N-Queens

`backtracking/NQueens.java` — classic backtracking solution that prints valid board configurations and counts solutions.

### Recursion examples

`recursion/Fibonacci.java`, `recursion/PowerUsingRecursion.java` — basic recursion problems with explanation comments.

*(If a file name above doesn't exist yet, either create it or update README to reflect your actual file names.)*

## ✍️ Style & Conventions

* Use meaningful class and file names (`CamelCase` for classes, `.java` files match class names).
* Comment your logic — explain the approach and time/space complexity at the top of each file.
* Add small `main()` tests demonstrating usage for each algorithm.

## 🤝 Contributing

Contributions are welcome! If you'd like to add new algorithms or improve existing ones:

1. Fork the repo
2. Create a branch: `git checkout -b feature/your-feature`
3. Add tests or example usage
4. Open a pull request describing what you changed and why

Please follow these guidelines:

* Keep implementations readable and well-commented
* Include time/space complexity in comments
* Add test cases or sample input/output where applicable

## 🧪 Testing ideas

* Add a small `examples/` folder with sample inputs and a script `run-examples.sh` to execute a handful of demos.
* Consider JUnit tests for deterministic behavior (sorting, search correctness, etc.).

## 📄 License

This project is open source — choose a license (e.g., MIT). Example:

```
MIT License
```

(Replace with the license file `LICENSE` in the repo.)

## 📬 Contact

Maintained by **Ajay Dangi** — feel free to open issues or PRs on GitHub: `https://github.com/AjayDangi62/DSA-With-Java`

---
