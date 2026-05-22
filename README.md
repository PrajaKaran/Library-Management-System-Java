# Library Management System

A CLI-based Library Management System built in Java for an Internship Project.

## Features
- **Admin Panel**: Add, update, delete, and view books. Register members and view all transactions.
- **Member Panel**: Browse available books, borrow books, return books, and view personal transaction history.
- **Data Persistence**: Uses CSV files to store books, members, and transaction records so data is preserved across sessions.
- **Object-Oriented Design**: Clean separation of Models, Services, Exceptions, and UI.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher.

### Running the Application (Windows)
1. Clone this repository to your local machine.
2. Double-click the `run.bat` file or execute it from the command line:
   ```cmd
   run.bat
   ```
3. The application will compile the source code into a `bin/` folder and start the Main Menu.

### Project Structure
- `src/` - Contains all the Java source code organized by packages (`models`, `services`, `exceptions`, `utils`, `main`).
- `data/` - Directory where the CSV database files (`books.csv`, `members.csv`, `transactions.csv`) are stored.
- `bin/` - Output directory for compiled `.class` files (created automatically).
- `run.bat` - Compilation and execution script.
