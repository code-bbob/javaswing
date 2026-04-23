# Quick Start Guide - Student Management System

## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any terminal/command prompt
- Linux, macOS, or Windows

### Step 1: Navigate to Project Directory
```bash
cd /home/bibhab/javaproject
```

### Step 2: Compile the Project
```bash
cd src
javac *.java
```

Or use the provided script:
- **Linux/macOS**: `../run.sh`
- **Windows**: `..\run.bat`

### Step 3: Run the Application
```bash
java StudentManagementSystem
```

## First Time Usage

### Sample Data
The application comes with 4 pre-loaded students:
1. **John Smith** - ID: 1001, GPA: 3.8
2. **Jane Doe** - ID: 1002, GPA: 3.9
3. **Bob Johnson** - ID: 1003, GPA: 3.5
4. **Alice Williams** - ID: 1004, GPA: 3.7

### Basic Operations

#### Add a Student
1. Fill in Name, Email, and GPA fields
2. Click **Add** button (or press Ctrl + N)
3. See success message
4. New student appears in table

#### Select a Student
- Click any row in the student table
- Form fields auto-populate with that student's data

#### Update a Student
1. Select a student from the table
2. Modify any field (except Student ID)
3. Click **Update** button
4. Confirm the changes

#### Delete a Student
1. Select a student from the table
2. Click **Delete** button (or press Ctrl + D)
3. Confirm deletion in dialog
4. Student is removed

#### Search for Students
1. Enter name in "Search by Name" field
2. Press Enter or click **Search** button
3. Table shows matching results
4. Clear search to see all students again

#### Sort Students
1. Use "Sort By" dropdown menu
2. Select sorting option:
   - **None**: Original order
   - **By Name**: Alphabetical (A-Z)
   - **By ID**: Student ID (ascending)
   - **By GPA**: GPA (highest to lowest)
3. Table updates automatically

## Keyboard Shortcuts

| Shortcut | Action |
|----------|--------|
| Ctrl + N | New/Clear Form |
| Ctrl + D | Delete Selected |
| Ctrl + C | Clear Form |
| Ctrl + Q | Exit Application |
| Alt + F | File Menu |
| Alt + E | Edit Menu |
| Alt + H | Help Menu |
| Enter | Search (from search field) |

## Menu System

### File Menu (Alt + F)
- **New** (Ctrl + N) - Clear the form
- **Exit** (Ctrl + Q) - Close application with confirmation

### Edit Menu (Alt + E)
- **Delete Selected** (Ctrl + D) - Remove selected student
- **Clear Form** (Ctrl + C) - Reset all fields

### Help Menu (Alt + H)
- **About** (Alt + A) - View application information

## Tips & Tricks

1. **Table Interaction**: Click a student row to load their data into the form
2. **Real-time Search**: Type in search field for instant filtering
3. **Sorting**: Use dropdown to instantly reorganize data
4. **Validation**: Empty fields are automatically detected
5. **GPA Range**: Only accepts values between 0.0 and 4.0
6. **Confirmation Dialogs**: Destructive actions (delete, exit) require confirmation

## Common Tasks

### View All Students
- Click "Sort By: None" dropdown
- Or clear search field and search for empty string

### Find Student by Name
1. Type name in "Search by Name" field
2. Press Enter
3. Matching students display in table

### Find Top Performers
1. Use "Sort By: By GPA" dropdown
2. Students sorted by highest GPA first

### Manage Single Student
1. Use search to find the student
2. Click row to select
3. Modify and click Update
4. Or click Delete to remove

## Troubleshooting

### "javac: command not found"
- Install JDK (Java Development Kit)
- Add Java to system PATH

### Application Won't Run
- Ensure all .java files are compiled (.class files exist)
- Check that java.exe/java binary is in PATH
- Try: `java -version` to verify Java installation

### Data Not Showing
- Restart the application
- Check compilation completed without errors
- Verify StudentDAO contains data

### UI Elements Not Visible
- Try resizing window
- Check screen resolution settings
- Verify Swing components are initialized

## Files Structure

```
/home/bibhab/javaproject/
├── src/
│   ├── Student.java
│   ├── StudentDAO.java
│   ├── StudentManagementUI.java
│   ├── StudentManagementSystem.java
│   └── *.class (compiled files)
├── README.md
├── TECHNICAL_DOCUMENTATION.md
├── QUICK_START.md (this file)
├── run.sh (Linux/macOS)
└── run.bat (Windows)
```

## Next Steps

1. **Explore Features**: Try all CRUD operations
2. **Test Search & Sort**: Experiment with different searches
3. **Use Shortcuts**: Practice keyboard shortcuts
4. **Read Documentation**: Check TECHNICAL_DOCUMENTATION.md
5. **Study Code**: Review source code for learning

## Support

For issues or questions:
1. Check TECHNICAL_DOCUMENTATION.md for details
2. Review error messages in dialog boxes
3. Verify Java installation
4. Ensure all files are in correct directory

---

**Happy Learning!**

*Student Management System v1.0*
