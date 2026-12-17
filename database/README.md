# Database 
This folder contains the database enhancement for my CS 499 Contact Management Application, completed as part of Module Five. The enhancement integrates SQLite with Java using JDBC to provide persistent storage and reliable contact management. This section contains Module Five CS 499 adjustments and utilizes SQLite and CRUD operations with testing protocols


The database enhancement for the Contact Management app includes integration with Java and SQLite utilizing Java database for my CS 499 Contact Management Application to optimize storage and make application reliable. The Contact Database.java class manages SQLite databases with create, read, update, and delete which modifies, removes, retrieves, and creates/updates new contacts into the database. The contact table utilizes a primary key to identify contacts into the required fields while maintaining data features. For the security and input validation, I utilized SQL statements with PreparedStatement to reduce risks of SQL injection. The contact.java class validates the contact ID and other attributes like phone number or addresses with exception handling to detect errors in operation. For testing and quality, I utilized JUnit testing with contacttest.javam contactdatabasetest.java, apptest.java, and contactservicetest.java that verifies the contacts with duplicate, updating, searching, and other functionalities the application can perform. I utilized the pom.xml maven file to build configuration and for dependencies. I performed skills integrating the SQLite databases with Java and relational database operations with SQL and JDBC with the CRUD functionality and applied input validation. I developed and organized using JUnit for automated tests with exception handling and resource management separating the database from application logic. For the result of changes, this meets outcome 2,3,4, and 5 in professional communication, computing solutions, computing practices and tools using Java, Maven, JUnit, and JDBC to test the enhanced application and inputted operations to manage contact information. The documentation and files communicate the design, testing, and functionality for reviewers.  

The section contains folders with the original and enhanced java and testing files with the new maven configuration with documented module five enhancement with supporting screenshots within the "images" folder. 

## Database Enhancement: Source Code and Supporting Files

The files present the Module Five database enhancement to the Contact Management Application. This enhancement allowed to integrate SQLite with Java utilizing JDBC for consistent reliable data storage and contact management functionality.

### Enhanced Java Source Code

- [App.java](App.java) – Main application class.
- [Contact.java](Contact.java) – Manages contact information and input validation.
- [ContactDatabase.java](ContactDatabase.java) – Implements SQLite database functionality and CRUD operations.
- [ContactService.java](ContactService.java) – Manages contact records and application functionality.

### Automated Testing Files

- [AppTest.java](AppTest.java) – Tests the application functionality.
- [ContactTest.java](ContactTest.java) – Tests the contact information and validation.
- [ContactDatabaseTest.java](ContactDatabaseTest.java) – Tests database operations.
- [ContactServiceTest.java](ContactServiceTest.java) – Tests contact service functionality.

### Project Configuration and Documentation

- [pom.xml](pom.xml) – Maven configuration and project dependencies.
- [Module Five Milestone Statement](CS%20499%205-2%20Milestone%20Four%20Written%20(3).pdf)

### Database Enhancement Screenshots

The following screenshots provide visual evidence of the SQLite integration, database implementation, and enhanced contact management functionality.

![Database Screenshot 1](databasecontactdatabasejava.PNG)

![Database Screenshot 2](databasecontactdatabasejava2.PNG)

![Database Screenshot 3](databasecontactdatabasejava3.PNG)

![Database Screenshot 4](databasecontactdatabasejava4.PNG)

![Database Screenshot 5](databasecontactdatabasejava5.PNG)

The source files, testing protocols, and images display database improvements for Module Five which allows reviewers to review the Java implementation and testing and database operations.
