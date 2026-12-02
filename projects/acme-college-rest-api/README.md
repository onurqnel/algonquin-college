# ACME College REST API

A secured REST API for managing a college's students, courses, professors, student clubs and membership cards. Built with Jakarta EE and JPA/Hibernate on MySQL, and covered by an end-to-end JUnit 5 test suite that calls the running API over HTTP.

> Team project for CST8277 Enterprise Application Programming (Fall 2023), 4 developers.
> **My role:** primary author of the test suite (57 JUnit tests across 8 test classes).

## At a glance

| Metric | Value |
| --- | --- |
| Endpoints | 27, across 7 resources |
| Domain model | 13 JPA entities (inheritance, composite keys, one-to-many and many-to-many mappings) |
| Security | HTTP Basic auth, role-based access (`ADMIN` / `USER`) with `@RolesAllowed`, PBKDF2-hashed passwords |
| Tests | 57 JUnit 5 tests driving the API through a Jersey client |
| API docs | OpenAPI spec ([`openapi.yaml`](src/main/resources/META-INF/openapi.yaml)) + Swagger UI page |
| Manual testing | Postman collection with 35 requests |

## Tech stack

Java 17 · Jakarta EE 8 (JAX-RS, CDI, EJB, Jakarta Security) · JPA / Hibernate 5.6 · MySQL 8 · Payara Server 5 · Jackson · Log4j2 · JUnit 5 · Jersey client · Maven

## Resources

Base URL: `http://localhost:8080/rest-acmecollege/api/v1`

| Resource | Operations | Access |
| --- | --- | --- |
| `/student` | list, get, create, delete, assign professor to a student's course | list/create/delete: admin · get: admin or user |
| `/course` | list, get, create, delete | admin; get: admin or user |
| `/professor` | list, get, create, delete | admin; get: admin or user |
| `/studentclub` | list, get, create, update, delete, add membership | mixed: see source |
| `/clubmemberships` | list, create, update | create/update: admin |
| `/membershipcards` | list, get, create, delete | admin |
| `/credential` | returns the authenticated user's credentials | any authenticated user |

Source: [`src/main/java/acmecollege/rest/resource/`](src/main/java/acmecollege/rest/resource/)

## Key technical decisions

- **Passwords are never stored in plain text.** Users are stored with PBKDF2 hashes ([`PBKDF2HashGenerator`](src/main/java/acmecollege/utility/PBKDF2HashGenerator.java)) and verified by a custom identity store ([`CustomIdentityStore`](src/main/java/acmecollege/security/CustomIdentityStore.java)).
- **Authorization is declared on each endpoint** with `@RolesAllowed`, so access rules sit next to the code they protect.
- **Errors are returned as JSON**, not HTML error pages ([`HttpErrorAsJSONServlet`](src/main/java/acmecollege/utility/HttpErrorAsJSONServlet.java), [`ClientErrorExceptionMapper`](src/main/java/acmecollege/rest/ClientErrorExceptionMapper.java)), so API clients get a consistent error format.
- **Tests run against the deployed API over HTTP** instead of mocking the container. This exercises the security, serialization and persistence layers together.

## Run it locally

Prerequisites: JDK 17, Maven, MySQL 8, Payara Server 5.

1. Create the database user. The schema, security tables and seed data are created on deploy from [`src/main/resources/META-INF/sql/`](src/main/resources/META-INF/sql/).

   ```sql
   CREATE USER 'cst8277'@'localhost' IDENTIFIED BY '8277';
   GRANT ALL ON acmecollege.* TO 'cst8277'@'localhost';
   ```

2. Build and deploy:

   ```bash
   mvn clean package -DskipTests
   asadmin deploy --contextroot rest-acmecollege target/rest-acmecollege-0.0.1-SNAPSHOT.war
   ```

3. Run the test suite against the running server:

   ```bash
   mvn test
   ```

4. Or import [`REST-ACMECollege-Sample.postman_collection.json`](REST-ACMECollege-Sample.postman_collection.json) into Postman.

> The credentials in `payara-resources.xml` and `MyConstants.java` (`cst8277` / `8277`, `admin` / `admin`) are local-development defaults from the course setup. They are not used anywhere else.

## Team contributions

From the team's submitted contribution sheet:

| Member | Contribution |
| --- | --- |
| Lewis Brown | REST endpoints and resources |
| Josh Duffenais | Entity annotations, service layer, security (auth and identity store), test support |
| Asher Fincham | REST endpoints and resources, service layer |
| **Onur Önel** | **Primary contributor on all test cases** |

The project skeleton (entity base classes, build setup) was provided by the course instructor.
