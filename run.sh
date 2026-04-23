#!/bin/bash

# Student Management System - Build and Run Script

echo "================================"
echo "Student Management System v1.0"
echo "================================"
echo ""

# Navigate to src directory
cd "$(dirname "$0")/src" || exit 1

echo "Compiling Java files..."
javac *.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "Running Student Management System..."
    echo "================================"
    java StudentManagementSystem
else
    echo "✗ Compilation failed!"
    exit 1
fi
