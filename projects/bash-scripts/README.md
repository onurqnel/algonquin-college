# Bash Scripts

Two POSIX shell / Bash utilities written for CST8102 Operating System Fundamentals (GNU/Linux), Winter 2023. Both validate their input, report errors on `stderr` and return distinct exit codes, so they can be used safely in pipelines.

| Script | What it does |
| --- | --- |
| [`exam_save.sh`](exam_save.sh) | Converts numeric exam answers (`1`–`5`, `-` for blank) into a lettered answer sheet saved as `<student>.txt`. Rejects invalid answers with exit code 2 and removes the partial file. |
| [`exam_stats.sh`](exam_stats.sh) | Takes `id:name:grade` records and writes the class size, average, and top and bottom students to `stats.txt`. Rejects grades outside 0–100 with exit code 10. |

## Usage

```bash
./exam_save.sh 123 1 3 - 5
# 123.txt ->  1) A  2) C  3) -  4) E

./exam_stats.sh 1:Ann:90 2:Bob:55 3:Cy:72
# stats.txt -> NUM_STUDS=3, AVG=72, TOP_NAME=Ann, BOTTOM_NAME=Bob, ...
```

Practices used: `set -u` (`sh -u` / `bash -u`) to catch unset variables, a fixed `PATH` and `umask`, argument-count checks with a usage message, and cleanup on failure.

The first line of each output file (`#4824`) is a submission ID that the course's auto-grader required.
