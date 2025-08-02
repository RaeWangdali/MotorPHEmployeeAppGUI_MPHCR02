\# MotorPH Employee App GUI (MPHCR02)



This Java Swing application is a graphical employee management system for MotorPH. It allows secure login and provides features for viewing employee records, computing salaries, and adding new employee data. It is built using Java, Maven, and Swing.



---



\## 📁 Project Structure

MotorPHEmployeeAppGUI\_MPHCR02/

├── src/

│ ├── main/

│ │ ├── java/

│ │ │ └── com.motorph.motorphemployeeappgui\_mphcr02/

│ │ │ ├── auth/

│ │ │ │ └── AuthManager.java

│ │ │ ├── data/

│ │ │ │ └── EmployeeManager.java

│ │ │ ├── model/

│ │ │ │ └── Employee.java

│ │ │ └── gui/

│ │ │ ├── LoginScreen.java

│ │ │ └── EmployeeViewerGUI.java

│ │ └── resources/

│ │ ├── employees.csv

│ │ └── login\_credentials.csv

├── pom.xml

└── README.md





---



\## 🧠 Features



\- 🔐 \*\*Login System\*\* — Only authenticated users can access employee data.

\- 👥 \*\*View All Employees\*\* — Browse all employee records in a table.

\- 📄 \*\*View Individual Record\*\* — Search and view details by Employee ID.

\- 🧮 \*\*Compute Monthly Salary\*\* — Enter month and compute salary for any employee.

\- ➕ \*\*Add New Employee\*\* — Add new employee records that are saved to CSV.



---



\## ▶️ How to Run



1\. Clone or download this project.

2\. Open in NetBeans (or any Java IDE).

3\. Ensure your JDK version is \*\*8 or higher\*\*.

4\. Clean and build the project with Maven.

5\. Run the app by right-clicking on `LoginScreen.java` → \*\*Run File\*\*.



---



\## 📋 Login Instructions



\- \*\*Username Format:\*\* `f<lastname>` (e.g. `mgarcia` for Manuel Garcia)

\- \*\*Password Format:\*\* `pass<lastname>` (e.g. `passgarcia`)



Credentials are based on `login\_credentials.csv`.



---



\## 📦 Dependencies



\- Java 8+

\- Maven

\- Java Swing GUI (built-in)

\- CSV file reading



---



\## 📁 CSV Files Format



\### `login\_credentials.csv`

Last Name,FirstName

Garcia,Manuel III

Lim,Antonio

...





\### `employees.csv`

EmployeeID,LastName,FirstName,BirthDate,Address,PhoneNumber,SSS,PhilHealth,PagIbig,TIN,Position,HourlyRate,HoursWorked

1001,Garcia,Manuel III,1990-01-01,Manila,09171234567,SSS001,PH001,PB001,TIN001,Manager,600,160

...





---



\## 📌 Notes



\- Make sure both CSV files are placed in `src/main/resources`.

\- If you're using a different IDE, adjust the resource file path if needed.

\- This app is built for educational and demonstration purposes.



---



\## 📅 Change Request Implemented



MPHCR02: Converted from a console-based app to a full GUI version with all core features and input validation.



---



\## 👤 Author



Developed by Rae Wangdali for MotorPH HR system coursework. 🛠️



