\# 🏨 Hotel Management System (Java Swing + JDBC + MySQL)



A desktop hotel management application built with Java Swing and JDBC. It helps hotel staff manage customers, rooms, employees, drivers and reception tasks from a single dashboard.



\## Features



\- Login authentication

\- Dashboard for quick navigation

\- Add and manage customers (check-in)

\- Add and manage rooms

\- Add and manage employees

\- Add and manage drivers

\- Reception module

\- MySQL database integration using JDBC



\## Tech Stack



\- \*\*Language:\*\* Java

\- \*\*UI:\*\* Java Swing

\- \*\*Database:\*\* MySQL

\- \*\*Connectivity:\*\* JDBC (MySQL Connector/J)



\## Setup Instructions



1\. Install MySQL and create the database and tables used by the project.

2\. Download \*\*MySQL Connector/J\*\* from https://dev.mysql.com/downloads/connector/j/ and place the `.jar` file in the `lib/` folder.

3\. Open `hotel/Conn.java` and set your MySQL username and password.

4\. Compile and run:



```bash

javac -cp "lib/mysql-connector-j-9.3.0.jar" hotel/\*.java

java -cp ".;lib/mysql-connector-j-9.3.0.jar" hotel.HotelManagment

```



(On Mac/Linux use `:` instead of `;`.)



\## Author



Divya · \[GitHub](https://github.com/Divyaaa099)

