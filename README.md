# Simple JavaFX To-Do List

A basic task manager built with JavaFX. Add, delete, and clear tasks easily.

## Features
- Add new tasks using a text field
- Delete the selected task
- Clear all tasks with one button
- Simple, clean interface

## Requirements
- Java 11 or later (with JavaFX included or added as a module)
- If using standalone JavaFX, add VM options:  
  `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls`

## How to Compile & Run

### Command Line (with JavaFX SDK)
```bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls todolist/TodoList.java
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls todolist.TodoList