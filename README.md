# Onur Önel

Software developer trained in **Java back-end development, web, Android, SQL and data analytics** through the Algonquin College Computer Programming program (2022–2024).

**Contact:** [LinkedIn](https://www.linkedin.com/in/onuronel13/)

This repository collects my program work. Four featured projects are documented with their own README and can be browsed as source; the rest of the coursework is archived by subject.

## Featured projects

| Project | What it is | Stack | Highlights | My role |
| --- | --- | --- | --- | --- |
| [ACME College REST API](projects/acme-college-rest-api/) | Secured REST API for students, courses, professors and clubs | Java 17, Jakarta EE, JPA/Hibernate, MySQL, JUnit 5 | 27 endpoints · 13 entities · role-based security · **57 automated tests** | Team of 4: primary author of the test suite |
| [Chicago Traffic Crash Analysis](projects/chicago-crash-analysis/) | Machine-learning study of what drives injury severity in crashes | Python, Pandas, Weka | 18,632 records × 37 features · **~95% test accuracy** (Random Forest) · 9 anomalies explained | Team of 2 |
| [Android Chat Room](projects/android-chat-room/) | Native chat app with on-device storage | Java, Android, Room, LiveData | Persistent messages · auto-updating UI · phone and tablet layouts | Solo |
| [Bash Scripts](projects/bash-scripts/) | Command-line grading utilities | Bash | Input validation · distinct exit codes · cleanup on failure | Solo |

## Skills

| Area | Skills | Where to see it |
| --- | --- | --- |
| Languages | Java · SQL · Python · JavaScript · PHP · C++ · Bash | all folders |
| Back end | REST (JAX-RS) · Jakarta EE (CDI, EJB, Security) · JPA/Hibernate · JDBC · Servlets · JSF · OpenAPI | [ACME API](projects/acme-college-rest-api/), [coursework/java](coursework/java/) |
| Security | Authentication · role-based authorization · PBKDF2 password hashing | [ACME API](projects/acme-college-rest-api/) |
| Databases | MySQL · schema design · joins · views · indexes · stored procedures · triggers · transactions | [coursework/databases](coursework/databases/), [ACME API](projects/acme-college-rest-api/) |
| Web | HTML · CSS · Bootstrap · JavaScript · jQuery · PHP | [coursework/web](coursework/web/) |
| Mobile | Android · Room · ViewModel/LiveData · RecyclerView · Fragments · responsive layouts | [Android Chat Room](projects/android-chat-room/) |
| Data & BI | Data cleaning and feature engineering · classification · clustering · outlier detection · association rules | [Chicago analysis](projects/chicago-crash-analysis/), [coursework/data-analytics](coursework/data-analytics/) |
| Testing | JUnit 5 · API-level integration tests · Postman | [ACME API tests](projects/acme-college-rest-api/src/test/java/acmecollege/) |
| Design | OOP · Strategy, Abstract Factory, MVP and DAO patterns · layered architecture · UML | [coursework/java](coursework/java/) |
| Tools | Git · Maven · Gradle · Linux · CMake | — |



## Repository structure

```text
projects/                    featured work: source code plus a README per project
  acme-college-rest-api/     Jakarta EE REST API (team)
  android-chat-room/         Android app
  chicago-crash-analysis/    data mining study (report and results)
  bash-scripts/              Linux shell utilities
coursework/                  original lab and assignment submissions, by subject
  java/  web/  databases/  data-analytics/  research-project/
```

See [coursework/README.md](coursework/README.md) for a course-by-course index.

## Education

**Computer Programming**, Algonquin College, 2022–2024.
Coursework: object-oriented programming and design patterns, enterprise Java, web and mobile development, database systems, business intelligence, Linux, systems analysis, and a capstone software project.

## License

My own code is released under the [MIT License](LICENSE). Some projects build on starter code provided by course instructors, and team projects include code written by my teammates (credited in each project README). That code remains the work of its authors.
