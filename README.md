# Personal Finance Manager

A Core Java console application that tracks income, expenses, and budgets.

## Skills Demonstrated
- **OOP Principles**: Encapsulation and modularity across Models, Services, and Utilities.
- **File I/O**: Saving and loading transaction data seamlessly into a structured CSV file format (`transactions.csv`).
- **Collections**: Extensive use of Java Collections (`ArrayList`, `HashMap`) for manipulating and summarizing transactions based on categories.
- **Exception Handling**: Handling parsing exceptions natively to deliver robust user input interactions via a CLI. 

## Features
- **Add, edit, delete transactions**: Complete CRUD operation workflows.
- **Categorize expenses**: Multiple predefined categories like `FOOD`, `RENT`, `ENTERTAINMENT`, `SALARY`, etc. 
- **Generate summary**: Real-time summary generations dynamically calculated based on categorical data.
- **Data Persistence**: Data automatically saves and reboots via CSV.

## Getting Started
To compile and run this application simply run from root folder using Maven or standard javac:

```bash
mvn clean package
java -cp target/classes com.finance.Main
```

Alternatively using the standard JDK directly (Java 11 or higher):

```bash
javac src/main/java/com/finance/**/*.java -d out
java -cp out com.finance.Main
```
