# Student CRUD with Thymeleaf

A standalone local learning project implementing the four steps in the task screenshot. Spring Boot 2.7.18 / Spring 5 is used specifically to match thymeleaf-spring5. This is an older, unsupported community release; use only for local training, not production. Use JDK 17 (recommended) and Maven 3.6.3+; do not use Java 25 with this older stack.

## Run on Windows
1. Extract the ZIP and open the project folder in IntelliJ IDEA as a Maven project.
2. Set Project SDK to JDK 17. Reload Maven dependencies.
3. Run StudentCrudApplication.java, or open a terminal in the folder and run `mvn spring-boot:run` if Maven is installed.
4. Open http://localhost:8080/students in your browser.

H2 is included; no MySQL setup is needed. Records persist in data/students.mv.db. Two sample records are added on startup if the database is empty. The app is intended for localhost only.

## Task mapping
1. pom.xml explicitly includes thymeleaf-spring5 and spring-boot-starter-thymeleaf.
2. src/main/resources/templates/students.html renders records using th:each and th:text.
3. StudentController.list() returns ModelAndView with the students collection.
4. Browser test: open /students, add a record, edit it, delete it, and verify changes. Restart and check persistence.

## Routes
GET /students - list; GET /students/new - form; GET /students/edit/{id} - edit form; POST /students/save - create/update; POST /students/delete/{id} - delete.

Build/run was not verified in the generation environment because Maven was unavailable. No existing CRUD skeleton was supplied, so this is a new standalone project.
