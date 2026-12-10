# ACME College REST API

A secured REST API for managing a college's students, courses, professors, student clubs and membership cards. Built with Jakarta EE and JPA/Hibernate on MySQL, and covered by an end-to-end JUnit 5 test suite that calls the running API over HTTP.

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
