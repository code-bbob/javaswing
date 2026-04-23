# Student Management System - Java Swing Application

A complete Java Swing-based GUI application for managing student records with comprehensive features including CRUD operations, search, sorting, and event handling.

## Features

### 1. **Core CRUD Operations**
   - **Add Student**: Create new student records with ID, Name, Email, and GPA
   - **Update Student**: Modify existing student information
   - **Delete Student**: Remove student records with confirmation dialog
   - **Clear Form**: Reset all input fields

### 2. **User Interface**
   - **JFrame**: Main application window with BorderLayout
   - **JPanel**: Organized panels for form, table, and buttons
   - **JTable**: Display all student records with scrollable view
   - **JTextField**: Input fields for student data
   - **JButton**: Action buttons for all operations
   - **JComboBox**: Sorting options dropdown
   - **Status Bar**: Display application status and record count

### 3. **Search Functionality**
   - Search students by name (real-time with KeyListener)
   - Search results display in table
   - Press Enter key to execute search
   - Click search button to search

### 4. **Sorting Functionality**
   - Sort by Name (A-Z)
   - Sort by ID (ascending)
   - Sort by GPA (descending)
   - Dropdown selection updates table immediately

### 5. **Menu Bar** (with Mnemonics and Accelerators)
   - **File Menu** (Alt + F)
     - New (Ctrl + N): Clear form
     - Exit (Ctrl + Q): Close application with confirmation
   - **Edit Menu** (Alt + E)
     - Delete Selected (Ctrl + D): Delete selected student
     - Clear Form (Ctrl + C): Clear all fields
   - **Help Menu** (Alt + H)
     - About (Alt + A): Display application information

### 6. **Event Listeners** (5+ Types)
   1. **ActionListener**: Button clicks (Add, Update, Delete, Clear, Search)
   2. **KeyListener**: Search field input (Enter key to search)
   3. **MouseListener**: Table row clicks (select and populate form)
   4. **WindowListener**: Application closing (confirm exit)
   5. **ItemListener**: ComboBox sorting selection (auto-sort)

### 7. **Input Validation**
   - Validates empty fields
   - Checks GPA range (0.0 - 4.0)
   - Number format validation
   - Prevents invalid data entry

### 8. **Dialog Messages**
   - Success messages for add/update/delete operations
   - Error messages for invalid inputs
   - Confirmation dialogs for destructive actions
   - Search result notifications

## Project Structure

```
/home/bibhab/javaproject/
├── src/
│   ├── Student.java                 # Model class
│   ├── StudentDAO.java              # Data access object
│   ├── StudentManagementUI.java     # Main UI class
│   └── StudentManagementSystem.java # Entry point
└── README.md                         # This file
```

## Classes Overview

### Student.java (Model Class)
- Represents a student record
- Properties: studentId, name, email, gpa
- Getters and setters for all properties
- toString() method for display

### StudentDAO.java (Data Access Object)
- Manages student data storage
- CRUD operations: addStudent, updateStudent, deleteStudent, getAllStudents
- Search: searchByName(String), searchById(int)
- Sorting: sortByName(), sortById(), sortByGPA()
- Utility methods: getTotalStudents(), studentIdExists(int)
- Includes sample data for testing

### StudentManagementUI.java (UI Class)
- Extends JFrame for main window
- Creates all UI components
- Implements all event listeners
- Handles form validation
- Manages table updates
- Shows dialog messages

### StudentManagementSystem.java (Entry Point)
- Main method to launch the application
- Sets system look and feel
- Creates UI on Event Dispatch Thread

## How to Compile and Run

### Compilation:
```bash
cd /home/bibhab/javaproject/src
javac *.java
```

### Running:
```bash
cd /home/bibhab/javaproject/src
java StudentManagementSystem
```

## Usage Guide

### Adding a New Student:
1. Enter Name, Email, and GPA in the form fields
2. Click "Add" button or use Ctrl + N
3. Confirmation message will appear
4. New student appears in the table

### Updating a Student:
1. Click on a student row in the table
2. Modify the Name, Email, or GPA
3. Click "Update" button
4. Confirmation message will appear

### Deleting a Student:
1. Click on a student row in the table
2. Click "Delete" button (or Ctrl + D)
3. Confirm deletion in the popup dialog
4. Student is removed from the system

### Searching Students:
1. Enter a name in the "Search by Name" field
2. Click "Search" button or press Enter
3. Table displays matching results
4. Clear search field and search again to show all students

### Sorting Students:
1. Use the "Sort By" dropdown menu
2. Select: None, By Name, By ID, or By GPA
3. Table automatically updates with sorted data

### Using Keyboard Shortcuts:
- **Ctrl + N**: New/Clear Form
- **Ctrl + D**: Delete Selected
- **Ctrl + C**: Clear Form
- **Ctrl + Q**: Exit Application
- **Alt + F**: File Menu
- **Alt + E**: Edit Menu
- **Alt + H**: Help Menu
- **Enter**: Search (from search field)

## Sample Data

The application comes with sample student data:
- John Smith (ID: 1001, GPA: 3.8)
- Jane Doe (ID: 1002, GPA: 3.9)
- Bob Johnson (ID: 1003, GPA: 3.5)
- Alice Williams (ID: 1004, GPA: 3.7)

## Code Features

### Object-Oriented Design:
- Separation of concerns (Model, View, DAO)
- Encapsulation of data and methods
- Inheritance through WindowAdapter and MouseAdapter
- Polymorphism with event listeners

### Best Practices:
- Comprehensive comments and documentation
- Meaningful variable and method names
- Proper exception handling
- Input validation
- Thread-safe GUI creation (SwingUtilities.invokeLater)

### UI/UX Features:
- Responsive table with scrolling
- Clear visual organization
- Consistent button layout
- Status bar for feedback
- Modal dialogs for important operations
- Read-only table cells (cannot edit directly in table)

## System Requirements

- Java Development Kit (JDK) 8 or higher
- Any operating system (Windows, macOS, Linux)
- No additional dependencies (pure Java Swing)

## Future Enhancements

- Database connectivity (JDBC)
- File persistence (Save/Load from file)
- Print functionality
- Export to CSV/Excel
- Student photo upload
- Advanced search filters
- Data visualization charts

## License

This is an educational project for learning Java Swing GUI development.

---

**Created**: 2026
**Version**: 1.0
