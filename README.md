# SpendWise

A console-based expense tracker built in Core Java.

## Features
- Add, view, search, and delete expenses
- Date is added automatically
- Category-wise summary and total spent
- Budget warning when spending crosses the budget
- Data is saved to a file, so it stays after closing the program

## Concepts Used
- OOP (encapsulation, custom exception)
- Exception handling (try/catch, custom exception)
- File handling (FileWriter, BufferedReader)
- Wrapper classes (Integer.parseInt, Double.parseDouble)
- Collections (ArrayList, HashMap)

## Project Files
- Expense.java: stores one expense
- ExpenseManager.java: add, delete, search, totals
- FileHandler.java: saves and loads data
- InvalidAmountException.java: custom exception for invalid amounts
- SpendWiseApp.java: main menu

## How to Run
1. Install JDK 17 or higher
2. Download all .java files into one folder
3. Open a terminal in that folder
4. Run: `javac *.java`
5. Run: `java SpendWiseApp`

## Author
Gattupalli Keerthana
