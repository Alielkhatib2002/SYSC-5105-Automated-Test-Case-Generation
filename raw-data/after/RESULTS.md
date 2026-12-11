# After results: Quadratic and DateHelper

Five JUnit runs and one PIT run per program/technique; combined runs select all three technique classes.

| Program | Technique | Tests/run | Failures/run | Main branch % | All class-family branch % | Mutation % | Mean ± sample SD (s) |
|---|---|---:|---:|---:|---:|---:|---:|
| Quadratic | CategoryPartition | 70 | 6 | 76.47 | 76.47 | 68.33 | 0.335 ± 0.045 |
| Quadratic | Combinatorial | 39 | 5 | 58.82 | 58.82 | 61.67 | 0.299 ± 0.028 |
| Quadratic | Metamorphic | 117 | 0 | 47.06 | 47.06 | 60.00 | 0.366 ± 0.028 |
| Quadratic | Combined | 226 | 11 | 76.47 | 76.47 | 68.33 | 0.500 ± 0.027 |
| DateHelper | CategoryPartition | 13774 | 28 | 100.00 | 50.00 | 69.23 | 7.691 ± 0.221 |
| DateHelper | Combinatorial | 2185 | 28 | 100.00 | 50.00 | 69.23 | 3.222 ± 0.053 |
| DateHelper | Metamorphic | 72 | 0 | 0.00 | 0.00 | 17.95 | 0.268 ± 0.026 |
| DateHelper | Combined | 16031 | 56 | 100.00 | 50.00 | 69.23 | 8.490 ± 0.416 |

## Numeric comparisons (second technique minus first)

| Program | Comparison | Test count Δ | Main branch Δ (pp) | Family branch Δ (pp) | Mutation Δ (pp) | Mean time Δ (s) |
|---|---|---:|---:|---:|---:|---:|
| Quadratic | Combinatorial − CategoryPartition | -31.00 | -17.65 | -17.65 | -6.66 | -0.04 |
| Quadratic | Metamorphic − CategoryPartition | +47.00 | -29.41 | -29.41 | -8.33 | +0.03 |
| Quadratic | Combined − CategoryPartition | +156.00 | +0.00 | +0.00 | +0.00 | +0.17 |
| Quadratic | Metamorphic − Combinatorial | +78.00 | -11.76 | -11.76 | -1.67 | +0.07 |
| Quadratic | Combined − Combinatorial | +187.00 | +17.65 | +17.65 | +6.66 | +0.20 |
| Quadratic | Combined − Metamorphic | +109.00 | +29.41 | +29.41 | +8.33 | +0.13 |
| DateHelper | Combinatorial − CategoryPartition | -11589.00 | +0.00 | +0.00 | +0.00 | -4.47 |
| DateHelper | Metamorphic − CategoryPartition | -13702.00 | -100.00 | -50.00 | -51.28 | -7.42 |
| DateHelper | Combined − CategoryPartition | +2257.00 | +0.00 | +0.00 | +0.00 | +0.80 |
| DateHelper | Metamorphic − Combinatorial | -2113.00 | -100.00 | -50.00 | -51.28 | -2.95 |
| DateHelper | Combined − Combinatorial | +13846.00 | +0.00 | +0.00 | +0.00 | +5.27 |
| DateHelper | Combined − Metamorphic | +15959.00 | +100.00 | +50.00 | +51.28 | +8.22 |

## Measurement definitions

- Tests are JUnit invocations, including failed, errored and skipped cases; counts and coverage are ranges if repetitions differ.
- JUnit time sums XML suite durations, not Gradle or PIT wall-clock time. Sample SD uses n−1; five repetitions per suite.
- Main-class branch coverage is JaCoCo covered/total branches of the named class. Family coverage includes its nested classes; report both consistently.
- PIT targets the main class only (matching the existing experiment). Mutation score = detected=true / total mutants; KILLED, NO_COVERAGE, SURVIVED, TIMED_OUT and other statuses are also exported separately. The PIT log provides its displayed score.
- The project may skip failing tests in PIT; mutation results then describe the passing subset, not all JUnit invocations. See environment.txt and warnings.
- Clock-dependent inputs and JVM environment can affect reproducibility. No production code or assertions are changed by this script.

## Evidence

- `summary.csv` and `runs.csv`: results and all 40 timing runs.
- `uncovered_branches.csv`: source lines with missed branch counts (not explanations).
- `mutants.csv`: mutant identities and outcomes (equivalence requires manual analysis).
- `test_invocations.csv`: JUnit invocation names and outcomes from run 1; not a full mapping to frames/combinations/relations.
- Program/suite folders: raw JUnit XML and Gradle logs (gzip-compressed), JaCoCo XML, final HTML coverage report, PIT XML/HTML and logs.
- `environment.txt`, `source-manifest.csv`, `source-changes.diff`: configuration and source provenance. Commit source separately to reproduce this phase.

## Warnings

- Quadratic/CategoryPartition: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.
- Quadratic/Combinatorial: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.
- Quadratic/Combined: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.
- DateHelper/CategoryPartition: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.
- DateHelper/Combinatorial: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.
- DateHelper/Combined: 5/5 Gradle test runs failed; PIT may exclude failing tests under skipFailingTests.

## Before/after comparison (after minus baseline)

| Program | Technique | Metric | Before | After | Change |
|---|---|---|---:|---:|---:|
| Quadratic | CategoryPartition | tests | 70 | 70 | +0.00 |
| Quadratic | CategoryPartition | main_branch_percent | 76.47 | 76.47 | +0.00 |
| Quadratic | CategoryPartition | family_branch_percent | 76.47 | 76.47 | +0.00 |
| Quadratic | CategoryPartition | mutation_score_percent | 68.33 | 68.33 | +0.00 |
| Quadratic | CategoryPartition | mean_junit_seconds | 0.291400 | 0.334600 | +0.04 |
| Quadratic | CategoryPartition | sample_sd_seconds | 0.010479 | 0.044758 | +0.03 |
| Quadratic | Combinatorial | tests | 39 | 39 | +0.00 |
| Quadratic | Combinatorial | main_branch_percent | 58.82 | 58.82 | +0.00 |
| Quadratic | Combinatorial | family_branch_percent | 58.82 | 58.82 | +0.00 |
| Quadratic | Combinatorial | mutation_score_percent | 61.67 | 61.67 | +0.00 |
| Quadratic | Combinatorial | mean_junit_seconds | 0.279800 | 0.299000 | +0.02 |
| Quadratic | Combinatorial | sample_sd_seconds | 0.047230 | 0.028284 | -0.02 |
| Quadratic | Metamorphic | tests | 117 | 117 | +0.00 |
| Quadratic | Metamorphic | main_branch_percent | 47.06 | 47.06 | +0.00 |
| Quadratic | Metamorphic | family_branch_percent | 47.06 | 47.06 | +0.00 |
| Quadratic | Metamorphic | mutation_score_percent | 60.00 | 60.00 | +0.00 |
| Quadratic | Metamorphic | mean_junit_seconds | 0.309800 | 0.366200 | +0.06 |
| Quadratic | Metamorphic | sample_sd_seconds | 0.014061 | 0.027671 | +0.01 |
| Quadratic | Combined | tests | 226 | 226 | +0.00 |
| Quadratic | Combined | main_branch_percent | 76.47 | 76.47 | +0.00 |
| Quadratic | Combined | family_branch_percent | 76.47 | 76.47 | +0.00 |
| Quadratic | Combined | mutation_score_percent | 68.33 | 68.33 | +0.00 |
| Quadratic | Combined | mean_junit_seconds | 0.432800 | 0.500000 | +0.07 |
| Quadratic | Combined | sample_sd_seconds | 0.024570 | 0.026889 | +0.00 |
| DateHelper | CategoryPartition | tests | 13774 | 13774 | +0.00 |
| DateHelper | CategoryPartition | main_branch_percent | 100.00 | 100.00 | +0.00 |
| DateHelper | CategoryPartition | family_branch_percent | 50.00 | 50.00 | +0.00 |
| DateHelper | CategoryPartition | mutation_score_percent | 69.23 | 69.23 | +0.00 |
| DateHelper | CategoryPartition | mean_junit_seconds | 7.361000 | 7.690600 | +0.33 |
| DateHelper | CategoryPartition | sample_sd_seconds | 0.138667 | 0.220627 | +0.08 |
| DateHelper | Combinatorial | tests | 2185 | 2185 | +0.00 |
| DateHelper | Combinatorial | main_branch_percent | 100.00 | 100.00 | +0.00 |
| DateHelper | Combinatorial | family_branch_percent | 50.00 | 50.00 | +0.00 |
| DateHelper | Combinatorial | mutation_score_percent | 69.23 | 69.23 | +0.00 |
| DateHelper | Combinatorial | mean_junit_seconds | 3.139200 | 3.221600 | +0.08 |
| DateHelper | Combinatorial | sample_sd_seconds | 0.107674 | 0.053486 | -0.05 |
| DateHelper | Metamorphic | tests | 51 | 72 | +21.00 |
| DateHelper | Metamorphic | main_branch_percent | 0.00 | 0.00 | +0.00 |
| DateHelper | Metamorphic | family_branch_percent | 0.00 | 0.00 | +0.00 |
| DateHelper | Metamorphic | mutation_score_percent | 5.13 | 17.95 | +12.82 |
| DateHelper | Metamorphic | mean_junit_seconds | 0.208800 | 0.268400 | +0.06 |
| DateHelper | Metamorphic | sample_sd_seconds | 0.010498 | 0.025599 | +0.02 |
| DateHelper | Combined | tests | 16010 | 16031 | +21.00 |
| DateHelper | Combined | main_branch_percent | 100.00 | 100.00 | +0.00 |
| DateHelper | Combined | family_branch_percent | 50.00 | 50.00 | +0.00 |
| DateHelper | Combined | mutation_score_percent | 69.23 | 69.23 | +0.00 |
| DateHelper | Combined | mean_junit_seconds | 8.410800 | 8.490000 | +0.08 |
| DateHelper | Combined | sample_sd_seconds | 0.204805 | 0.415903 | +0.21 |
