
# Java Swing App: To-Do App

This project is a modern, user-friendly To-Do List application built with Java Swing. It is designed to help users efficiently manage their daily tasks with a clean, responsive, and accessible interface.

The app supports adding, editing, marking as complete/incomplete, and deleting tasks, both individually and in bulk. All UI elements are styled for a consistent, modern look, and the layout adapts to any window size. This project is ideal for learning Java GUI development and for practical daily use.

## Project Structure

```
todo-swing-app/
├── out/                  # Compiled .class files
├── screenshots/          # Screenshots of the app and features
│   ├── app_main_window.png
│   ├── add_task.png
│   ├── edit_task.png
│   ├── mark_complete.png
│   └── delete_task.png
├── src/                  # Java source files
│   └── ToDoApp.java      # Main application code
├── .gitignore            # Ignore rules for git
└── README.md             # Project documentation
```


## Description

This Java Swing To-Do App allows you to:
- Add new tasks
- Edit existing tasks
- Mark tasks as complete/incomplete
- Delete individual tasks
- Delete all tasks at once
- Mark all tasks as completed
- Enjoy a modern, responsive, and accessible UI

## Screenshots

[<img src="screenshots/app_main_window.png" width="400"/>](screenshots/app_main_window.png)<br>
<b>Main Window:</b> The main interface showing the to-do list and controls.

<br><br>

[<img src="screenshots/add_task.png" width="400"/>](screenshots/add_task.png)<br>
<b>Add Task:</b> Adding a new task using the input field and button.

<br><br>

[<img src="screenshots/edit_task.png" width="400"/>](screenshots/edit_task.png)<br>
<b>Edit Task:</b> Editing an existing task in the list.

<br><br>

[<img src="screenshots/mark_complete.png" width="400"/>](screenshots/mark_complete.png)<br>
<b>Mark Complete:</b> Marking a task as completed with a checkbox.

<br><br>

[<img src="screenshots/delete_task.png" width="400"/>](screenshots/delete_task.png)<br>
<b>Delete Task:</b> Deleting a single task from the list.

## How to Run

1. **Open a terminal** in the project root directory (`todo-swing-app/`).
2. **Compile the source code:**
   ```sh
   javac -d out src/todoapp/ToDoApp.java
   ```
3. **Run the application:**
   ```sh
   java -cp out todoapp.ToDoApp
   ```

**Note:**
- Make sure you have Java (JDK 8 or higher) installed and added to your PATH.
- Screenshots are available in the `screenshots/` folder for reference.

## Author
Arpit Yadav