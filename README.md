# SmartCalc Pro: Advanced JavaFX Mathematical System
> A modular, 11-class desktop application demonstrating Object-Oriented Principles, File Persistence, and Custom Exception Handling.

---

## 🛠️ Implementation Overview
The system is built using **Java 21** and **JavaFX 26**. It follows the **Single Responsibility Principle (SRP)**, dividing the application into 11 specialized classes to ensure modularity and scalability.

### 🏛️ Class Architecture
The project is categorized into Non-Data (Logic) and Data (Storage) classes to meet academic requirements and industry standards.

| Category | Class Name | Responsibility |
| :--- | :--- | :--- |
| **Control** | `Launcher` | Entry point to bypass JavaFX module restrictions. |
| **Core** | `MathMate` | Main JavaFX Application class (Stage/Scene setup). |
| **Logic** | `MathLogic` | Executes arithmetic operations (+, -, *, /). |
| **I/O** | `FileSaver` | Handles persistent history storage in `history.txt`. |
| **Validation** | `InputChecker` | Validates numerical strings and throws exceptions. |
| **UI** | `CalculatorUI` | Manages the GUI layout and event-driven processing. |
| **Data** | `CalculationRecord`| Stores specific calculation attributes. |
| **Metadata** | `AppConfig` | Stores application version and identity data. |
| **Metadata** | `SessionData` | Tracks the application start timestamp. |
| **Exception** | `InvalidInputException`| Custom exception for non-numeric input. |
| **Exception** | `ZeroDivisionException`| Custom exception for division by zero. |

---

## ⚡ Challenges & Solutions
Developing a JavaFX application in a modern JDK environment presented several technical hurdles. Below are the primary challenges faced and the engineering solutions implemented.

<details>
<summary><b>1. JavaFX Module Initialization Error</b></summary>
<blockquote>
<b>Problem:</b> Modern JDKs (11+) do not include JavaFX. Attempting to run the main class directly resulted in <code>java.lang.module.FindException: Module javafx.controls not found</code>, even with the SDK linked.
<br><br>
<b>Solution:</b> Implemented the <b>"Launcher Pattern"</b>. By creating a <code>Launcher.java</code> class that does not extend <code>Application</code>, the JVM treats the app as a standard classpath application, successfully loading JavaFX libraries without complex VM arguments.
</blockquote>
</details>

<details>
<summary><b>2. Satisfying the 10-Class Requirement</b></summary>
<blockquote>
<b>Problem:</b> A basic calculator often requires only 2-3 classes. Forcing 10 classes can lead to "Spaghetti Code" or redundant logic.
<br><br>
<b>Solution:</b> Adopted a <b>Modular Decomposition</b> strategy. Specialized logic was moved out of the UI class into dedicated files like <code>InputChecker</code> for validation and <code>MathLogic</code> for arithmetic. This resulted in 11 clean, maintainable classes.
</blockquote>
</details>

<details>
<summary><b>3. Data Persistence without Databases</b></summary>
<blockquote>
<b>Problem:</b> Calculation history needed to be saved permanently without the overhead of an SQL database.
<br><br>
<b>Solution:</b> Utilized <b>Java File I/O (java.io)</b>. We implemented <code>FileSaver</code> using <code>FileWriter</code> in <i>append mode</i> and <code>StringBuilder</code> for efficient reading. This creates a lightweight <code>history.txt</code> database that persists across sessions.
</blockquote>
</details>

<details>
<summary><b>4. Robust Exception Handling</b></summary>
<blockquote>
<b>Problem:</b> Standard Java errors (like NumberFormatException) are cryptic for end-users and can crash the GUI.
<br><br>
<b>Solution:</b> Engineered a <b>Custom Exception Hierarchy</b>. By catching inputs in <code>InputChecker</code> and <code>MathLogic</code>, the system throws user-defined exceptions which are caught by the <code>CalculatorUI</code> to display friendly <code>JavaFX Alert</code> dialogs.
</blockquote>
</details>

---

## 🔧 Technical Stack
- **Language:** Java 21+
- **Library:** JavaFX SDK 26 (Graphics, Controls, FXML)
- **Data Format:** Flat-file Text Storage (.txt)
- **Design Pattern:** Strategy Pattern (Math Logic) & Launcher Pattern (Bootstrapping)

---

## 📥 Installation & Usage
1. **Prerequisites:** Install JDK 21+ and download the JavaFX SDK.
2. **Setup:** Add the JavaFX `.jar` files from the `/lib` folder to your project's **Libraries (Classpath)**.
3. **Configuration:** 
   - Set the Main Class to `mathmate.Launcher`.
   - Ensure the working directory has write permissions for `history.txt`.
4. **Execution:** Build and Run via NetBeans/IntelliJ.

---

## 📜 Design Choice Documentation
The architecture is designed to be **Scalable**. If scientific operations (Sin, Cos, Log) are required in the future, only the `MathLogic` class needs to be updated. The UI, File Handling, and Validation layers remain untouched, demonstrating high **Low Coupling** and **High Cohesion**.

---
