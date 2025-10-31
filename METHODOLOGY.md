# Proposed Methodology & Techniques

## 1. Software Architecture

### **Layered Architecture (3-Tier)**
The project follows a **3-tier architecture** for clear separation of concerns:

```
┌─────────────────────────────────────┐
│   Presentation Layer (UI)           │  ← Swing GUI Components
│   - MembersPanel, PlansPanel        │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│   Business Logic Layer (DAO)        │  ← Data Access Objects
│   - MemberDao, PlanDao               │
│   - MemberDaoImpl, PlanDaoImpl       │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│   Data Layer (Database)              │  ← SQLite Database
│   - Database.java                    │
└─────────────────────────────────────┘
```

**Benefits:**
- **Separation of Concerns**: UI, business logic, and data access are isolated
- **Maintainability**: Changes in one layer don't affect others
- **Testability**: Each layer can be tested independently
- **Scalability**: Easy to add new features or change database

---

## 2. Design Patterns

### **2.1 Data Access Object (DAO) Pattern**
- **Interface-based design**: `MemberDao` and `PlanDao` define contracts
- **Implementation classes**: `MemberDaoImpl` and `PlanDaoImpl` provide SQLite-specific implementations
- **Benefits**: 
  - Easy to switch databases (e.g., MySQL, PostgreSQL) without changing UI
  - Centralized data access logic
  - Promotes code reusability

### **2.2 Model-View Separation**
- **Models**: `Member.java`, `MembershipPlan.java` (POJOs - Plain Old Java Objects)
- **Views**: `MembersPanel.java`, `PlansPanel.java` (Swing panels)
- **Table Models**: Custom `AbstractTableModel` implementations for data display

### **2.3 Singleton Pattern (Connection Management)**
- `Database.getConnection()` provides single connection point
- Centralized database initialization in `Database.initialize()`

---

## 3. Database Design Techniques

### **3.1 Relational Database Design**
- **Primary Keys**: Auto-incrementing IDs for unique identification
- **Foreign Keys**: Referential integrity between `members` and `membership_plans`
- **Cascade Deletes**: Automatic cleanup when parent records are deleted
- **NULL Handling**: Optional fields (phone, email) allow flexibility

### **3.2 SQL Techniques Used**
- **Prepared Statements**: Prevents SQL injection attacks
- **Try-with-Resources**: Automatic resource management (connection closing)
- **Transactions**: Implicit transaction handling via JDBC
- **PRAGMA foreign_keys**: Enables referential integrity in SQLite

### **3.3 Database Schema**
```
membership_plans (1) ──────< (many) members
members (1) ──────< (many) payments
```

**Relationships:**
- One-to-Many: One plan → Many members
- One-to-Many: One member → Many payments

---

## 4. GUI Development Techniques

### **4.1 Swing Framework**
- **Java Swing**: Cross-platform desktop GUI framework
- **FlatLaf**: Modern, flat design look and feel library
- **Event-Driven Programming**: Action listeners for user interactions

### **4.2 UI Component Layout**
- **BorderLayout**: Main container layout
- **GridLayout**: Form input fields alignment
- **FlowLayout**: Button panel arrangement
- **JScrollPane**: Scrollable table views

### **4.3 Table Model Pattern**
- Custom `AbstractTableModel` subclasses:
  - `MembersTableModel`: Handles member data display
  - `PlansTableModel`: Handles plan data display
- **Benefits**: Decouples data from view, enables dynamic updates

---

## 5. Development Methodologies

### **5.1 Object-Oriented Programming (OOP)**
- **Encapsulation**: Private fields with public getters/setters
- **Abstraction**: Interfaces hide implementation details
- **Inheritance**: `AbstractTableModel` extension
- **Polymorphism**: Interface-based DAO implementations

### **5.2 Build Automation (Maven)**
- **Dependency Management**: Automatic library resolution
- **Standardized Project Structure**: Convention over configuration
- **Compilation & Packaging**: Automated build process
- **Plugins**: Compiler, JAR, and dependency plugins

---

## 6. Data Persistence Techniques

### **6.1 JDBC (Java Database Connectivity)**
- **Connection Management**: DriverManager-based connections
- **ResultSet Mapping**: Manual mapping from ResultSet to Java objects
- **Exception Handling**: SQLException handling with try-catch blocks

### **6.2 Date Handling**
- **LocalDate**: Java 8+ date API for date manipulation
- **String Conversion**: Dates stored as TEXT in SQLite, parsed to LocalDate
- **ISO Format**: YYYY-MM-DD format for consistency

---

## 7. Search & Query Techniques

### **7.1 SQL LIKE Queries**
- **Pattern Matching**: `WHERE name LIKE ?` for partial matches
- **Parameter Binding**: PreparedStatement parameters prevent injection
- **Multi-field Search**: Searches across name, phone, and email fields

### **7.2 Query Optimization**
- **Indexed Primary Keys**: Fast lookups by ID
- **ORDER BY**: Sorted results for better UX
- **Efficient Joins**: Ready for future relationship queries

---

## 8. Error Handling & Validation

### **8.1 Validation Techniques**
- **Input Validation**: Required field checks (e.g., name cannot be blank)
- **Date Parsing**: Try-catch for invalid date formats
- **Type Safety**: Spinner components for numeric inputs

### **8.2 User Feedback**
- **JOptionPane**: User-friendly error dialogs
- **Confirm Dialogs**: Delete confirmation before destructive operations
- **Exception Messages**: Clear error messages to users

---

## 9. Project Structure & Organization

### **9.1 Package Structure**
```
com.gym/
  ├── App.java              (Main entry point)
  ├── db/
  │   └── Database.java     (Database initialization)
  ├── model/
  │   ├── Member.java
  │   └── MembershipPlan.java
  ├── dao/
  │   ├── MemberDao.java    (Interface)
  │   ├── PlanDao.java      (Interface)
  │   └── impl/
  │       ├── MemberDaoImpl.java
  │       └── PlanDaoImpl.java
  └── ui/
      ├── MembersPanel.java
      └── PlansPanel.java
```

**Naming Conventions:**
- **Packages**: lowercase with dots (com.gym.*)
- **Classes**: PascalCase (Member, Database)
- **Interfaces**: Dao suffix (MemberDao)
- **Implementations**: Impl suffix (MemberDaoImpl)

---

## 10. Technology Stack Summary

| Layer | Technology | Purpose |
|-------|-----------|---------|
| **Language** | Java 17 | Modern Java features (records, switch expressions) |
| **GUI Framework** | Java Swing | Cross-platform desktop UI |
| **Look & Feel** | FlatLaf 3.4.1 | Modern flat design |
| **Database** | SQLite 3.46 | Embedded relational database |
| **JDBC Driver** | sqlite-jdbc | SQLite connectivity |
| **Build Tool** | Maven 3.x | Dependency & build management |
| **Date API** | java.time.LocalDate | Date handling |

---

## 11. Future Extensibility

### **Design Decisions for Scalability:**
1. **Interface-based DAOs**: Easy to add new data sources
2. **Separated UI panels**: Easy to add new tabs (Payments, Trainers, etc.)
3. **Normalized database**: Ready for complex relationships
4. **Payment table**: Already structured for payment tracking
5. **Modular structure**: New features can follow same patterns

---

## 12. Best Practices Implemented

✅ **Security**: Prepared statements prevent SQL injection  
✅ **Resource Management**: Try-with-resources for auto-closing  
✅ **Code Reusability**: DAO pattern enables code reuse  
✅ **User Experience**: Clear error messages and confirmations  
✅ **Maintainability**: Layered architecture separates concerns  
✅ **Standards**: Follows Java naming conventions  
✅ **Documentation**: Self-documenting code structure  

---

## Conclusion

This project demonstrates **professional software engineering practices** combining:
- **Architectural patterns** (Layered, DAO)
- **Modern Java features** (Java 17, LocalDate)
- **Database design** (Relational, Normalized)
- **GUI best practices** (Swing, Modern L&F)
- **Build automation** (Maven)

The methodology ensures the project is **maintainable**, **scalable**, and **professional** in structure and implementation.

