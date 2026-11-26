# Student Registration Form

A desktop GUI application built with **Java Swing** for registering students for events and workshops.
Developed for **OOP – CIE-2 Activity-6**, ZCOER.

## Student Details

| Field    | Details                  |
|----------|--------------------------|
| Name     | Vaishnavi Bharat Talekar |
| Roll No  | IT2333                   |
| Division | C                        |
| ZPRN     | 125UIT1161               |
| Course   | Object-Oriented Programming (OOP) |

## Features

- Clean registration form with a centered, evenly aligned layout
- Fields: Name, Email, Roll Number, Division, ZPRN, Phone, Department, Year, Gender, Address, Event/Workshop, Participation (Individual/Team)
- Roll Number and ZPRN accept both letters and digits (e.g. `IT2333`, `125UIT1161`) and are auto-converted to uppercase
- Input validation with error dialogs:
  - Name: letters and spaces only
  - Email: valid email format
  - Phone: 10-digit number starting with 6–9
  - All required fields (marked `*`) must be filled
- Duplicate check: the same ZPRN cannot register twice for the same event
- **View Registrations** window with a table of all registered participants
  - Live search by name, roll number, ZPRN or event
  - Delete selected record
  - Shows total number of registrations
- Data is saved to `registrations.csv` and loaded again on startup
- Register, Reset and Exit buttons

## Java Concepts Used

- **AWT & Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JComboBox`, `JRadioButton`, `JButton`, `JTable`, `JDialog`
- **Layout managers:** `BorderLayout`, `GridBagLayout`, `FlowLayout`
- **Event handling:** `ActionListener`, `FocusAdapter`, `DocumentListener`, lambda expressions
- **OOP:** class inheritance (`extends JFrame`), interface implementation, encapsulation
- **File handling:** `FileWriter`, `FileReader`, `BufferedReader`, `PrintWriter`
- **Regular expressions** for validation

## Requirements

- Java Development Kit (JDK) 8 or higher

## How to Run

1. Download or clone this repository.
2. Open a terminal in the project folder.
3. Compile and run:

```bash
javac StudentRegistrationForm.java
java StudentRegistrationForm
```

## Project Structure

```
StudentRegistrationForm/
├── StudentRegistrationForm.java   # Source code
├── Output.pdf                     # Output screenshots
├── README.md                      # Project documentation
└── registrations.csv              # Created automatically after first registration
```

## How to Use

1. Fill in all the required fields in the form.
2. Click **Register** to save the participant.
3. Click **View Registrations** to see, search or delete saved records.
4. Click **Reset** to clear the form, or **Exit** to close the application.

## Output

Screenshots of the application are available in the output PDF included in this repository.
