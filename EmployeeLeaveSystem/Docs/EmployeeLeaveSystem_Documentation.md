# Employee Leave Management System
## What's included
- Console Java app (src) with JDBC connection to MySQL.
- Web app skeleton (Servlets + HTML) for basic pages.
- SQL file to create DB & seed data.
- Instructions to run, build, and deploy.

## Quick start (Console)
1. Install JDK 17 and MySQL. Add mysql-connector-j.jar to ConsoleApp/lib.
2. Import SQL from `SQL/leave_system.sql` into your MySQL server.
3. Update `DatabaseConnection.java` with your MySQL user/password.
4. Compile and run:
   ```
   javac -cp lib/mysql-connector-j.jar src/*.java
   java -cp .:lib/mysql-connector-j.jar src.Main
   ```
   (Windows: replace ':' with ';' in classpath)

## Quick start (Web - Tomcat)
1. Place the WebApp folder as a webapp in Tomcat `webapps/EmployeeLeaveSystem` or build a WAR.
2. Put servlet classes in `WEB-INF/classes` and web.xml in `WEB-INF`.
3. Ensure `mysql-connector-j.jar` is in `WEB-INF/lib` or Tomcat's lib.
4. Restart Tomcat and visit `http://localhost:8080/EmployeeLeaveSystem/login.html`.

## Notes & Interview points
- Role-based login: manager simulated via special credentials (id 999, pass 'admin') in console app.
- Normalized tables: Employee, LeaveRequest with foreign key.
- Validation & notifications: currently console prints; for web you can add JavaMail or SMTP for emails.
- Extensions: add pagination, filters, leave balance logic, file upload for medical certificates, and JWT-based auth for APIs.

