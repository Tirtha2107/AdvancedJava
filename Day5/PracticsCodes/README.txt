PRACTICS CODES - JDBC
=====================

This folder contains the JDBC practice programs extracted and organized from
the uploaded Day 5_JDBC document.

Mini Project is intentionally NOT included.

BEFORE RUNNING
--------------
1. Install Java and MySQL.
2. Create the database and table by running database_setup.sql in MySQL Workbench.
3. Open each Java file and replace YOUR_MYSQL_PASSWORD with your MySQL root password.
4. Make sure MySQL Connector/J is available on your classpath.

Database used:
  Database: studentdb
  Table:    students

Table columns:
  id, name, age, email

IMPORTANT
---------
The programs use the table structure from the practical exercises in the
document. Run InsertStudent only once for ID 4 unless you delete that row first.
UpdateStudent updates the age of student ID 1.
DeleteStudent deletes student ID 4.

RUN FROM WINDOWS TERMINAL
-------------------------
If the Connector/J JAR is inside a folder named lib:

  javac -cp ".;lib\\mysql-connector-j-9.x.x.jar" JDBCConnection.java
  java  -cp ".;lib\\mysql-connector-j-9.x.x.jar" JDBCConnection

Replace the JAR filename with the actual filename you downloaded.

For another program, replace JDBCConnection.java / JDBCConnection with the
required Java filename / class name.

FILES INCLUDED
--------------
1. JDBCConnection.java
   Connects Java to MySQL and confirms the connection.

2. StatementSelectDemo.java
   Demonstrates Statement and executeQuery().

3. PreparedStatementInsertDemo.java
   Demonstrates parameterized INSERT.

4. PreparedStatementSelectDemo.java
   Demonstrates parameterized SELECT.

5. InsertStudent.java
   Inserts a student record (ID 4).

6. DisplayStudent.java
   Displays all student records.

7. UpdateStudent.java
   Updates a student's age using ID.

8. DeleteStudent.java
   Deletes a student record using ID.

9. CallableDemo.java
   Calls the MySQL stored procedure getStudent().

10. ResultSetDemo.java
    Demonstrates ResultSet navigation and reading column values.

11. MetadataDemo.java
    Displays column names and SQL data types using ResultSetMetaData.

12. database_setup.sql
    Creates the database, table, sample records, and stored procedure.

No Student Management System mini project files are included.
