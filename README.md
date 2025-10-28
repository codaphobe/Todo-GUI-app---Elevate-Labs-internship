# 📝 Java Swing To-Do Application

A desktop-based **Task Manager / To-Do Application** built using **Java Swing**.  
This project was designed to explore GUI development, event-driven architecture, and data interaction in Java, with an emphasis on modular design and user interactivity.

---

## 🎯 Objective
The goal of this project is to learn how **Java Swing** can be used to design and manage interactive graphical interfaces while handling user inputs, table-based data, and dynamic updates — simulating a real-world productivity application.

---

## ⚙️ Features
- **Add New Task** — via form input fields (Task Name, Status, Priority, Description).
- **Delete Task** — each row includes a dedicated delete button to remove the task dynamically.
- **Update Task Status** — the *Status* column contains a dropdown (`JComboBox`) to switch between:
    - Pending
    - In Progress
    - Completed
- **Visual Feedback** — table rows automatically change color based on status:
    - 🟥 Red → Not started
    - 🟨 Yellow → In Progress
    - 🟩 Green → Completed
- **Responsive UI** built with layout managers for flexible resizing.
- **Event-driven architecture** — uses listeners, editors, and renderers to handle all user actions.

---

## 🧩 Implementation Details
- **Core UI Components**:
    - `JFrame` — main application window
    - `JPanel` — header, content, and footer sections
    - `JTable` with `DefaultTableModel` — displays task data in tabular form
    - `ButtonRenderer` and `ButtonEditor` — for delete action
    - `StatusCellRenderer` and `StatusCellEditor` — for dropdown and color feedback

- **Event Handling**:  
  Each button click, dropdown selection, and delete operation is handled using Swing’s **event-driven model**, ensuring immediate updates to the UI and table model.

- **Design Pattern Used**:  
  The app loosely follows the **MVC (Model–View–Controller)** concept — separating the UI logic (Swing components) from data operations (table model management).

---

## 🧠 Learning Outcome
This project demonstrates:
- Hands-on understanding of **Java Swing** and its components.
- Managing complex **user interactions** in a GUI environment.
- Implementing **custom renderers/editors** for interactive table cells.
- The importance of **event-driven programming** and UI responsiveness.

---
Output: 

![img.png](images/img.png)

Example showcasing changing task status

![img_1.png](images/img_1.png)