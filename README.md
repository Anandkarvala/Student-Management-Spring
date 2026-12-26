# Assignment 2 - Spring Framework (No Spring Boot)

Java 11, Maven, Spring Framework 5.3.39, in-memory ArrayList, Java @Bean configuration, constructor injection.

## Import into STS
1. Extract this ZIP.
2. File > Import > Maven > Existing Maven Projects.
3. Browse to `student-management-spring` and click Finish.
4. Right-click project > Maven > Update Project.
5. Ensure project JRE is Java 11 (Properties > Java Build Path).
6. Right-click `src/main/java/com/training/student/Main.java` > Run As > Java Application.
7. Capture Console screenshots of add, list, search, update, delete and validation.

No database, REST API, Angular or Spring Boot needed.

## Spring object flow
Main creates AnnotationConfigApplicationContext -> AppConfig registers repository and service beans -> Spring injects StudentRepository into StudentService constructor -> Main calls service methods -> repository stores records in ArrayList.

Repository behavior: findById returns null if missing; update and delete return false if missing; save throws on duplicate ID.
