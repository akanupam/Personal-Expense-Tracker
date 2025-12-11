# Personal Expense Tracker

A simple yet powerful console-based application for tracking personal expenses, built with Java and Maven.

## 📋 Features

- **Add Expenses**: Record expenses with amount, category, date, and description
- **View All Expenses**: Display all recorded expenses in a formatted table
- **Filter by Category**: View expenses filtered by specific categories
- **Filter by Date Range**: View expenses within a custom date range
- **Monthly Summary**: Generate comprehensive monthly reports with category-wise breakdown
- **Persistent Storage**: All data is saved in JSON format for reliability

## 🏗️ Project Structure

```
expense-tracker/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── expensetracker/
        │           ├── ExpenseTrackerApp.java        # Main application with CLI
        │           ├── model/
        │           │   └── Expense.java              # Expense entity
        │           ├── repository/
        │           │   ├── ExpenseRepository.java    # Repository interface
        │           │   └── FileBasedExpenseRepository.java  # JSON file implementation
        │           ├── service/
        │           │   └── ExpenseService.java       # Business logic layer
        │           └── utils/
        │               ├── DateUtils.java            # Date handling utilities
        │               └── ValidationUtils.java      # Input validation utilities
        └── resources/
```

## 🔧 Technologies Used

- **Java 8+**: Core programming language
- **Maven**: Build and dependency management
- **Jackson**: JSON serialization/deserialization
- **File-based Storage**: Simple JSON file for data persistence

## 📦 Dependencies

The project uses the following dependencies (managed by Maven):

- `jackson-databind` (2.15.2): JSON processing
- `jackson-datatype-jsr310` (2.15.2): Java 8 date/time support for Jackson
- `junit` (4.13.2): Unit testing framework (optional)

## 🚀 How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Maven 3.6 or higher

### Build the Project

```bash
cd expense-tracker
mvn clean package
```

This will:
1. Compile all source files
2. Run any tests
3. Create an executable JAR file with all dependencies included

### Run the Application

After building, you can run the application using:

```bash
java -jar target/expense-tracker-1.0.0.jar
```

Or run directly with Maven:

```bash
mvn clean compile exec:java -Dexec.mainClass="com.expensetracker.ExpenseTrackerApp"
```

## 💡 Usage Examples

### Sample Session

```
==============================================
   PERSONAL EXPENSE TRACKER
==============================================

==============================================
MAIN MENU
==============================================
1. Add Expense
2. View All Expenses
3. Filter by Category
4. Filter by Date Range
5. Monthly Summary
6. Exit
==============================================
Enter your choice (1-6): 1

=== ADD NEW EXPENSE ===

Enter amount: Rs.50.75
Enter category (e.g., Food, Transport, Entertainment): Food
Enter date (yyyy-MM-dd) or press Enter for today: 2025-12-01
Enter description: Grocery shopping at Walmart

✓ Expense added successfully!
ID: 1     | Date: 2025-12-01 | Category: Food            | Amount: Rs.50.75    | Description: Grocery shopping at Walmart
```

### Adding Multiple Expenses

```
1. Add Expense → Enter details:
   - Amount: Rs.25.00
   - Category: Transport
   - Date: 2025-12-02
   - Description: Uber to office

2. Add Expense → Enter details:
   - Amount: Rs.15.50
   - Category: Food
   - Date: 2025-12-03
   - Description: Lunch at cafe

3. Add Expense → Enter details:
   - Amount: Rs.60.00
   - Category: Entertainment
   - Date: 2025-12-05
   - Description: Movie tickets
```

### Viewing All Expenses

```
=== ALL EXPENSES ===

--------------------------------------------------------------------------------------------------------------
ID      | Date         | Category           | Amount       | Description
--------------------------------------------------------------------------------------------------------------
1       | 2025-12-01   | Food               | Rs.50.75       | Grocery shopping at Walmart
2       | 2025-12-02   | Transport          | Rs.25.00       | Uber to office
3       | 2025-12-03   | Food               | Rs.15.50       | Lunch at cafe
4       | 2025-12-05   | Entertainment      | Rs.60.00       | Movie tickets
--------------------------------------------------------------------------------------------------------------

Total Expenses: Rs.151.25
```

### Filtering by Category

```
=== FILTER BY CATEGORY ===

Available categories:
  • Entertainment
  • Food
  • Transport

Enter category to filter: Food

Expenses in category 'Food':

--------------------------------------------------------------------------------------------------------------
ID      | Date         | Category           | Amount       | Description
--------------------------------------------------------------------------------------------------------------
1       | 2025-12-01   | Food               | Rs.50.75       | Grocery shopping at Walmart
3       | 2025-12-03   | Food               | Rs.15.50       | Lunch at cafe
--------------------------------------------------------------------------------------------------------------

Total for category 'Food': Rs.66.25
```

### Monthly Summary

```
=== MONTHLY SUMMARY ===

Enter month (yyyy-MM) or press Enter for current month: 2025-12

==============================================
Summary for DECEMBER 2025
==============================================

Category-wise Breakdown:
  Food                 :     Rs.66.25
  Entertainment        :     Rs.60.00
  Transport            :     Rs.25.00
----------------------------------------------
  TOTAL                :    Rs.151.25
==============================================
```

## 📊 Data Storage

Expenses are stored in a JSON file located at:
```
~/expenses.json
```

The file is automatically created on first use. Example format:

```json
[
  {
    "id": 1,
    "amount": 50.75,
    "category": "Food",
    "date": "2025-12-01",
    "description": "Grocery shopping at Walmart"
  },
  {
    "id": 2,
    "amount": 25.00,
    "category": "Transport",
    "date": "2025-12-02",
    "description": "Uber to office"
  }
]
```

## 🎯 Key Design Principles

### Clean Architecture
- **Separation of Concerns**: Each layer (model, repository, service, UI) has distinct responsibilities
- **Dependency Injection**: Services depend on interfaces, not concrete implementations
- **Single Responsibility**: Each class has one clear purpose

### Design Patterns Used
- **Repository Pattern**: Abstracts data access logic
- **Service Layer Pattern**: Encapsulates business logic
- **Utility Classes**: Reusable helper functions

### Error Handling
- Input validation at multiple levels
- Try-catch blocks for file I/O operations
- User-friendly error messages
- Graceful handling of invalid inputs

## 🔍 Code Quality Features

- **Comprehensive Comments**: All classes and key methods are documented
- **Meaningful Names**: Clear, descriptive variable and method names
- **Input Validation**: Robust validation for all user inputs
- **Date Handling**: Proper parsing and formatting of dates
- **Stream API**: Modern Java 8+ features for data processing

## 🛠️ Future Enhancements

Potential features to add:

- Edit/Update existing expenses
- Delete expenses
- Export to CSV/Excel
- Budget tracking and alerts
- Multiple user support
- Database backend (PostgreSQL, MySQL)
- Web interface using Spring Boot
- Charts and visualizations
- Recurring expenses
- Multi-currency support

## 📝 License

This project is created for educational purposes and is free to use and modify.

## 👨‍💻 Author

Personal Expense Tracker - A Maven-based Java application

## 🤝 Contributing

Feel free to fork this project and submit pull requests for any improvements!

---

**Note**: This is a console-based application designed for simplicity and educational purposes. For production use, consider adding a database backend and web/mobile interface.
