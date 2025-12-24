#!/bin/bash

# Check if Java is installed
if ! command -v javac &> /dev/null; then
    echo "Java JDK is not installed. Please install JDK 21 first.
    You can download it from: https://adoptium.net/"
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "Java 17 or higher is required. Found Java $JAVA_VERSION"
    echo "Please install JDK 21 from: https://adoptium.net/"
    exit 1
fi

echo "Java version: $(java -version 2>&1 | head -n 1)"
echo ""
echo "Available tasks:"
echo "1. Task 1 - Age Validator"
echo "2. Task 2 - Grade Calculator (coming soon)"
echo "3. Task 3 - Calculator (coming soon)"
echo "4. Task 4 - String Operations (coming soon)"
echo "5. Task 5 - Mini Challenge (coming soon)"
echo ""

read -p "Enter task number (1-5): " task_num

case $task_num in
    1)
        echo "\nRunning Task 1 - Age Validator"
        echo "---------------------------"
        cd src/main/java
        javac com/javatutorial/week1/task1/AgeValidator.java
        java com.javatutorial.week1.task1.AgeValidator
        ;;
    *)
        echo "Task $task_num is not available yet."
        ;;
esac
