# Chicago Traffic Crashes: What Drives Injury Severity?

A data mining proposal and initial study on City of Chicago crash data. The goal is to find which road, weather and crash factors are linked to more severe injuries, so that safety work can be targeted where it matters most.

> Full report: [`proposal-and-initial-study.pdf`](proposal-and-initial-study.pdf)

![First crash type split by outcome in Weka: injury and/or tow (blue) vs. no injury / drive away (red)](first-crash-type-by-outcome.png)

## Business understanding

- **Objective:** understand which conditions and crash characteristics are linked to different injury levels, so that interventions can reduce injury severity
- **Data mining problem:** multiclass classification with `most_severe_injury` as the target
- **Planned methods:** k-Nearest Neighbors and Decision Trees to predict injury severity, k-Means clustering to find patterns, linear regression to predict `injuries_total`

## Data understanding

- **Source:** City of Chicago Data Portal, *Traffic Crashes – Crashes*: 740,000 records × 49 variables, recorded by the officers who respond to each crash
- **Scoping:** the full dataset was too large for Weka's memory, so it was loaded into **MySQL** and the 20,000 most recent crashes (by `CRASH_DATE`) were kept
- **27 attributes kept:**
  - *Conditions:* posted speed limit, weather, lighting, roadway surface, road defect
  - *Traffic control:* control device and its condition
  - *Crash details:* date, first crash type, crash type, intersection-related, outside right-of-way, hit-and-run, dooring, number of units, damage, primary and secondary cause
  - *Injuries:* most severe injury, plus total, fatal, incapacitating, non-incapacitating, reported-not-evident, no-indication and unknown counts
  - *ID:* added so each record can be referenced
- **Preprocessing in Weka:** `StringToNominal` filter on the injury count columns so they are treated as nominal attributes

## Exploratory findings

Across the 20,000 crashes:

| Attribute | Distribution |
| --- | --- |
| Most severe injury | No indication 16,899 (84.7%) · non-incapacitating 1,807 (9.1%) · reported, not evident 845 (4.2%) · incapacitating 384 (1.9%) · fatal 21 |
| Crash type | No injury / drive away 14,334 (71.7%) · injury and/or tow 5,666 (28.3%) |
| Weather | Clear 16,592 (83%) · unknown 1,559 · rain 1,265 · cloudy/overcast 475 |
| Road surface | Dry 15,976 (80%) · unknown 2,438 · wet 1,540 |
| Traffic control device | No controls 10,762 (54%) · traffic signal 5,466 (27%) · stop sign/flasher 1,930 (10%) |
| First crash type | Parked motor vehicle 4,720 · rear end 4,186 · sideswipe same direction 3,045 · turning 2,907 · angle 2,184 |
| Hit-and-run | 6,273 crashes flagged (the field is blank for 67% of records) |

- **Crash type vs. outcome (chart above):** pedestrian and cyclist crashes mostly end in injury or tow. Angle and turning crashes end that way far more often than parked-vehicle, rear-end or sideswipe crashes.
- **Hit-and-run:** parked-vehicle, rear-end and same-direction sideswipe crashes account for most hit-and-runs, which makes them a clear target for prevention.

## Tech stack

**Tools:** MySQL · Weka

**Techniques:** exploratory data analysis · attribute selection · Weka filters · planned: k-Nearest Neighbors, Decision Trees, k-Means, linear regression
