# 🏥 Hospital Management System


## 👩‍💻 Intern Details

**Intern ID:** CIS719  
**Full Name:** Hemapriya S  
**Number of Weeks:** 4 Weeks

**Project Name:** Hospital Management System  
**Project Level:** Intermediate  


# 📖 Overview

The Hospital Management System is a Java-based desktop application developed using Java Swing. This project provides a graphical user interface to manage basic hospital operations efficiently.

The system contains separate modules for Patients, Doctors, and Administrators. It allows users to register patients, manage appointments, maintain patient records, and generate billing details.

The project uses file handling concepts to store and retrieve data without requiring an external database.


# ✨ Features

## 🔐 Login System

- Patient Login
- Doctor Login
- Administrator Login


## 👤 Patient Module

- Patient registration
- Patient login
- View patient details
- Book appointments
- Generate bills
- View saved bills


## 👨‍⚕️ Doctor Module

- Doctor login
- View appointments
- Access patient records


## 👨‍💼 Admin Module

- Administrator login
- View patient records
- Manage appointments
- View billing details


## 🧾 Billing Module

- Enter consultation fee
- Enter medicine fee
- Enter test fee
- Calculate total bill amount
- Save billing details
- View saved bills


# 🛠️ Technologies Used

| Component | Technology |
|----------|------------|
| Programming Language | Java |
| GUI Framework | Java Swing |
| Development Tool | Visual Studio Code |
| Data Storage | Text File Handling |
| Concept Used | Object-Oriented Programming |


# 📂 Project Structure

```text
src
│
├── pages
│   ├── WelcomePage.java
│   ├── PatientLoginRegistrationPage.java
│   ├── DoctorLoginPage.java
│   ├── AdminLoginPage.java
│   ├── PatientDashboardPage.java
│   ├── DoctorDashboardPage.java
│   ├── AdminDashboardPage.java
│   ├── AppointmentManagementPage.java
│   └── BillingPage.java
│
├── utils
│   ├── FileManager.java
│   ├── Constants.java
│   └── Validation.java
│
└── data
    ├── patients.txt
    ├── appointments.txt
    └── bills.txt
```


# 💾 Data Storage

This project uses text files for storing application data.

### Files Used:

- `patients.txt`
  - Stores patient information.

- `appointments.txt`
  - Stores appointment details.

- `bills.txt`
  - Stores billing information.


# 🚀 How to Run the Project

### Requirements

- Java JDK installed
- Visual Studio Code
- Java Extension Pack


### Steps

1. Download or clone the repository.

2. Open the project folder in Visual Studio Code.

3. Make sure Java is installed properly.

4. Run the `Main.java` file.

5. The Hospital Management System welcome page will open.


# 🖥️ Application Flow

1. User opens the Hospital Management System.

2. User selects a role:
   - Patient
   - Doctor
   - Admin

3. User logs in using valid credentials.

4. Based on the role, the user can access the respective dashboard.

5. Data is stored and retrieved using text files.


# 📸 Screenshots

The application screenshots are available in the **[screenshots](./screenshots)** folder.


# 🔮 Future Enhancements

- Database integration using MySQL
- Online appointment booking
- Prescription management
- Medical history tracking
- Advanced reporting system
- Improved security authentication


# 📌 Conclusion

The Hospital Management System is an intermediate-level Java Swing project that demonstrates GUI development, file handling, and object-oriented programming concepts.

The project provides a simple and effective solution for managing basic hospital activities such as patient registration, appointments, records, and billing.


# 👩‍💻 Developed By

**Hemapriya S**  
**Intern ID: CIS719**
