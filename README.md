# Placement Drive Management System

A console-based Java application for managing candidates, company
recruitment drives, eligibility, placement applications and reports.

## Technologies Used

- Java 17
- JDBC
- MySQL 8.0.16 or later
- Maven
- MySQL Connector/J 9.5.0
- Object-Oriented Programming

## Features

1. Candidate Management
   - Register candidates
   - View all candidates
   - Search candidates
   - Update candidate details
   - Delete candidates

2. Company Drive Management
   - Create recruitment drives
   - View all drives
   - Search drives
   - Update drive requirements
   - Delete drives

3. Candidate Eligibility
   - Check minimum CGPA
   - Check maximum active backlogs
   - Display reasons for ineligibility

4. Placement Applications
   - Apply for eligible drives
   - Prevent duplicate applications
   - View applications
   - Search applications
   - Update application status

5. Placement Reports
   - Total candidates
   - Total company drives
   - Total applications
   - Candidates who applied
   - Selected candidates
   - Applications per drive

## Database Setup

1. Install MySQL and open MySQL Workbench.
2. Execute the SQL file:

   `database/schema.sql`

3. Create a local `db.properties` file in the project root.

4. Add your own MySQL credentials:

   ```properties
   db.url=jdbc:mysql://localhost:3306/placement_db
   db.username=root
   db.password=YOUR_MYSQL_PASSWORD