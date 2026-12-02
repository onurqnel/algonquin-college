# Chicago Traffic Crashes: What Drives Injury Severity?

A data mining project on City of Chicago crash data, built to find which road, vehicle and person factors are linked to more severe injuries, so that safety work can be targeted where it matters most.

> Two-person team project (with Pinqi Wang) for CST8390 Business Intelligence and Data Analytics (Summer 2023).
> Full write-up: [`presentation.pdf`](presentation.pdf)

![Random Forest: actual vs. predicted injury classification by weather condition](random-forest-actual-vs-predicted.png)

## Results

| Question | Method | Outcome |
| --- | --- | --- |
| Can injury severity be predicted from crash conditions? | Random Forest, 70/30 train/test split, 10-fold cross-validation | **~95% test accuracy** (~96% train) |
| What kinds of crashes occur together? | k-Means (k = 3 and k = 5, chosen with the elbow method) | Distinct crash profiles, e.g. the largest cluster (34%): intersections with signal controls, clear weather, traffic-rule disregard |
| Which records are anomalies? | Isolation Forest + Local Outlier Factor ensemble | 9 outliers identified and explained (e.g. 14 people injured in a 2-vehicle crash) |
| Which conditions co-occur with medium injuries? | Apriori association rules (support ≥ 0.2, confidence ≥ 0.7) | Top-10 rules for medium-injury crashes |

## Data and preparation

- **Source:** City of Chicago Data Portal (*Traffic Crashes – Crashes* and *Traffic Crashes – People*), pulled through the Socrata API with Python/Pandas
- **Cleaning:** dropped columns with more than 40% missing values, kept only drivers and passengers, merged the two datasets on `crash_record_id`
- **Final dataset:** 18,632 records × 37 attributes
- **Feature engineering:** injury classification collapsed from 5 to 3 classes and traffic-control device from 17 to 5 categories, to reduce sparsity; one-hot encoding and binning where needed

## Tech stack

**Tools:** Python · Pandas · Socrata API · Weka

**Techniques:** Random Forest · k-Nearest Neighbors · Decision Trees · k-Means · Isolation Forest · Local Outlier Factor · Apriori · cross-validation · one-hot encoding
