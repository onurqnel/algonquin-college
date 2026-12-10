# C++ Programming Language Research Project

A term-long project to learn C++ from scratch by building one app in four phases: a travel expense records system that grew from reading a CSV file into a SQLite-backed app with full CRUD and GUI charts. Each phase was documented alongside research and reflective reports.

> Full reports with screenshots and source code (196 pages): [`research-project.pdf`](research-project.pdf)

![Bar chart of the highest, median and lowest travel expenses, drawn with Dear ImGui and ImPlot from SQLite query results](travel-expenses-bar-chart.png)

## CST8333 Programming Language Research

### Practical projects: how the app evolved

| Phase | What changed | Pages |
| --- | --- | --- |
| 1 | Reading `travelq.csv` with the third-party `csv-parser` library, CMake build, Doxygen comments | 32–41 |
| 2 | MVC refactor, add / save / delete records in CSV files, Catch2 unit tests wired in through CMake, Conan package manager | 42–69 |
| 3 | CSV files replaced with SQLite 3: `DataSource`, `TravelRecordDAO` and `TravelRecordDTO`, CRUD through prepared statements | 70–109 |
| 4 | GUI with Dear ImGui, ImPlot and GLFW (OpenGL): add, list, update and delete windows, bar and pie charts of expenses across 18,816 records | 110–156 |

### Research and reflective reports

| Report | Topic | Pages |
| --- | --- | --- |
| Assignment 1 | Language rankings (TIOBE, RedMonk, PYPL), why C++, Catch2 vs. Google Test, CLion, WBS and Gantt chart | 1–13 |
| Assignment 2 | MVC vs. N-Layer architecture, layered MVC design for the app | 14–21 |
| Assignment 3 | Plan to move from CSV parsing to a MySQL database: refactoring steps and CMake setup | 22–26 |
| Assignment 4 | Final-phase environment (SQLite 3.44.1, CLion 2023.2.2, Catch2), SFML research for charts, WBS and Gantt chart | 27–31 |
| Reflective Report 1 | C++ learning insights and weaknesses, learning resources compared, how the time estimates held up, discussion board posts | 157–170 |
| Reflective Report 2 | C++ topics learned and implemented (CMake, standard library, external libraries, headers), learning resources compared by time and usefulness | 171–196 |

## Tech stack

**Language and build:** C++17 · CMake · CLion

**Data:** csv-parser · SQLite 3

**GUI:** Dear ImGui · ImPlot · GLFW (OpenGL)

**Testing and docs:** Catch2 · Doxygen
