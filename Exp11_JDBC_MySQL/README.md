# Experiment 11

**Develop a Java application to connect to a MySQL database and retrieve information using JDBC.**

## Program
- [program/database.java](program/database.java)

## Test case outputs

### Test Case 1: Valid URL, username, password and existing table

![Test Case 1: Valid URL, username, password and existing table](screenshots/TC01.jpg)


### Test Case 2: Existing table with multiple records (ORDER BY marks)

![Test Case 2: Existing table with multiple records (ORDER BY marks)](screenshots/TC02.jpg)


### Test Case 3: Query with no matching records (name = 'Krishanth CSE-D')

![Test Case 3: Query with no matching records (name = 'Krishanth CSE-D')](screenshots/TC03.jpg)


### Test Case 4: Incorrect username (krishanth)

![Test Case 4: Incorrect username (krishanth)](screenshots/TC04.jpg)


### Test Case 5: Incorrect password (2117250020218)

![Test Case 5: Incorrect password (2117250020218)](screenshots/TC05.jpg)


### Test Case 6: Incorrect database URL (college_krishanth)

![Test Case 6: Incorrect database URL (college_krishanth)](screenshots/TC06.jpg)


### Test Case 7: Table does not exist (krishanth_records)

![Test Case 7: Table does not exist (krishanth_records)](screenshots/TC07.jpg)


### Test Case 8: Database server unreachable (port 3307)

![Test Case 8: Database server unreachable (port 3307)](screenshots/TC08.jpg)


### Test Case 9: JDBC driver not available (com.mysql.cj.jdbc.DriverKrishanth)

![Test Case 9: JDBC driver not available (com.mysql.cj.jdbc.DriverKrishanth)](screenshots/TC09.jpg)


### Test Case 10: SQL query with syntax error (SELECT * FORM student)

![Test Case 10: SQL query with syntax error (SELECT * FORM student)](screenshots/TC10.jpg)

