# Hotel-Management-System
A Java Swing based Hotel Management System using Object-Oriented Programming.
# 🏨 Hotel Management System (Java)

## 📌 Project Overview
The Hotel Management System is a desktop-based application developed using Java Swing. It helps manage hotel room information through a simple and user-friendly graphical interface.

This project is developed to demonstrate Object-Oriented Programming (OOP) concepts in Java.

## ✨ Features
- Add new hotel rooms
- Update existing room information
- Delete room records
- Search rooms by Room ID
- View all rooms in a table
- Clear input fields
- Room availability management
- User-friendly graphical interface

## 🛠️ Technologies Used
- Java
- Java Swing (GUI)
- Eclipse IDE
- ArrayList
- Object-Oriented Programming (OOP)

## 🧠 OOP Concepts Used
- **Encapsulation:** Protecting room data using private fields and getter/setter methods.
- **Inheritance:** StandardRoom, DeluxeRoom, and SuiteRoom inherit from the abstract Room class.
- **Polymorphism:** Different room types provide their own room descriptions.
- **Abstraction:** The Room class defines common room properties and behavior.

## 📂 Project Structure

```text
HotelManagementSystem_Eclipse/
│
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Room.java
│   │   ├── StandardRoom.java
│   │   ├── DeluxeRoom.java
│   │   └── SuiteRoom.java
│   │
│   ├── service/
│   │   └── HotelService.java
│   │
│   └── ui/
│       └── HotelManagementGUI.java
│
├── .project
└── .classpath
```

## ▶️ How to Run the Project
1. Download or clone this repository.
2. Open Eclipse IDE.
3. Select **File → Import → Existing Projects into Workspace**.
4. Select the `HotelManagementSystem_Eclipse` folder.
5. Click Finish.
6. Open `src/main/Main.java`.
7. Right-click and select **Run As → Java Application**.

## ⚠️ Note
This project currently stores room information in memory using ArrayList. Data will reset when the application is closed. No database is connected.

## 👨‍💻 Developer
**Md. Ariful Islam**

## 📄 License
This project is created for educational purposes.
