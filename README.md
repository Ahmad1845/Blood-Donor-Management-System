# Blood Donor Management System

A desktop application designed to streamline the process of managing blood donors and finding matches for blood requests. This project provides a simple, intuitive Graphical User Interface (GUI) and securely stores donor records locally.

## 🎯 Core Features

- **Add Donors**: Register new donors by capturing their Name, Phone, City, and Blood Group. Features built-in data validation to ensure numbers and names are formatted correctly.
- **Availability Management**: View a complete tabular list of all registered donors. You can quickly toggle a donor's availability status or delete their records entirely.
- **Blood Request Matching**: Search for available blood donors based on their Blood Group and City. If a partial match is found (e.g., requesting 5 units but only finding 3 donors), the system provides detailed alerts.
- **Local Persistence**: All data is automatically saved locally so you don't lose any information when you close the application.

## 🛠️ Technology Stack (What We Used)

- **Programming Language**: Java (JDK 17)
- **User Interface (GUI)**: **Java Swing** & **AWT**. The application uses `JFrame`, `JPanel`, `JTable`, and `CardLayout` to create a seamless, multi-screen desktop experience.
- **Data Persistence**: **Java Object Serialization** (`ObjectInputStream` / `ObjectOutputStream`). Data is serialized into a binary file (`donors.dat`) eliminating the need for a complex external database for this MVP.
- **Packaging & Deployment**: 
  - **`jpackage`**: Used to compile the Java project into a standalone native Windows executable (`.exe`). It embeds a minimal Java Runtime Environment (JRE) so the application can run on any Windows machine without requiring Java to be installed.
  - **Batch Scripts (`run.bat`)**: A utility script to quickly compile and run the source code with UTF-8 encoding support.

## 🏗️ Architecture (How We Built It)

The application follows a clean, modular structure inspired by the **MVC (Model-View-Controller)** pattern:

1. **`model/` (The Data)**: 
   - Contains abstract classes (`Person.java`) and concrete data structures (`Donor.java`, `BloodRequest.java`).
   - Ensures all data objects implement `Serializable` for local storage.
2. **`service/` (The Logic/Controller)**:
   - `BloodBank.java`: The core engine. It manages an `ArrayList<Donor>`, handles saving/loading to `donors.dat`, and contains the logic for matching donors to requests.
   - `InputValidator.java`: Contains static Regular Expression (Regex) methods to validate user inputs (e.g., ensuring phone numbers are 10-13 digits).
3. **`ui/` (The View)**:
   - `MainFrame.java`: The main window that hosts the navigation sidebar and uses a `CardLayout` to switch between different screens.
   - `AddDonorPanel.java`, `AvailabilityPanel.java`, `BloodRequestPanel.java`: Modular UI panels that interact with the `BloodBank` service to display and manipulate data.
4. **`main/` (The Entry Point)**:
   - `Main.java`: Contains the `public static void main` method to launch the GUI.

## 🚀 How to Run

- **For Users**: Simply navigate to the `release/BloodDonorApp/` folder and double-click `BloodDonorApp.exe`.
- **For Developers**: Run the `run.bat` file in the root directory to compile and launch the application from the source code.
