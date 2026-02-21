# Product Portfolio System

A small Java console application to manage a product portfolio: clients, products, suppliers and stock operations.

This project appears to be a school/homework assignment and contains plain Java sources under `src/`.

Status
- Added: README.md

Project layout
```
Homework02-ProductPortfolioSystem/
├─ src/
│  ├─ Main.java            # program entry (console UI)
│  ├─ classes/             # domain classes: Client, Product, Supplier, Portfolio
│  ├─ data/                # persistence helpers: ReadData, SaveData
│  └─ exceptions/          # custom exceptions
├─ portfolio.slay          # (binary/text) saved portfolio file (created by app)
```

Prerequisites
- JDK 11+ installed and on your PATH (javac and java).
- This project uses plain Java source files (no Maven/Gradle wrapper present).

Quick build and run (from project root)

1) Compile all source files into an `out/` directory:

```bash
javac -d out $(find src -name "*.java")
```

2) Run the program (the program's main class is `Main` in the default package):

```bash
java -cp out Main
```

Notes
- The program serializes its data to `portfolio.slay`. If a saved portfolio exists in the project root, the app will attempt to load it on start.
- The CLI expects numeric input for menu choices and IDs; invalid input may throw runtime exceptions.
- If you use an IDE (IntelliJ IDEA), open the project and set the classpath to include `src/` or add a run configuration that points to `Main`.

Usage summary (from the interactive menu in `Main`):
- Add Client, Product, Supplier
- List Clients, Products, Suppliers
- Sell a product (decrease stock)
- Add stock to a product
- Save portfolio (persist to `portfolio.slay`)

Known caveats
- The program uses a simple console UI (Scanner). Input validation is minimal.
- If you plan to run the program via `java Main`, ensure compilation succeeded and all classes are in `out/`.

Contributing
- This repository looks like an individual homework assignment; if you want improvements, consider:
  - Adding input validation and error handling for user input
  - Adding a proper build tool (Maven/Gradle)
  - Writing unit tests for `Portfolio` behaviors
