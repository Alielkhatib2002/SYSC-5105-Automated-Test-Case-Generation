# Baseline results: Quadratic and DateHelper

Five JUnit runs and one PIT run per program/technique; combined runs select all three technique classes.

| Program | Technique | Tests/run | Failures/run | Main branch % | All class-family branch % | Mutation % | Mean ± sample SD (s) |
|---|---|---:|---:|---:|---:|---:|---:|
| Quadratic | CategoryPartition | 70 | 6 | 76.47 | 76.47 | 68.33 | 0.291 ± 0.010 |
| Quadratic | Combinatorial | 39 | 5 | 58.82 | 58.82 | 61.67 | 0.280 ± 0.047 |
| Quadratic | Metamorphic | 117 | 0 | 47.06 | 47.06 | 60.00 | 0.310 ± 0.014 |
| Quadratic | Combined | 226 | 11 | 76.47 | 76.47 | 68.33 | 0.433 ± 0.025 |
| DateHelper | CategoryPartition | 13774 | 28 | 100.00 | 50.00 | 69.23 | 7.361 ± 0.139 |
| DateHelper | Combinatorial | 2185 | 28 | 100.00 | 50.00 | 69.23 | 3.139 ± 0.108 |
| DateHelper | Metamorphic | 51 | 0 | 0.00 | 0.00 | 5.13 | 0.209 ± 0.010 |
| DateHelper | Combined | 16010 | 56 | 100.00 | 50.00 | 69.23 | 8.411 ± 0.205 |

## Numeric comparisons (second technique minus first)

| Program | Comparison | Test count Δ | Main branch Δ (pp) | Family branch Δ (pp) | Mutation Δ (pp) | Mean time Δ (s) |
|---|---|---:|---:|---:|---:|---:|
| Quadratic | Combinatorial − CategoryPartition | -31.00 | -17.65 | -17.65 | -6.66 | -0.01 |
| Quadratic | Metamorphic − CategoryPartition | +47.00 | -29.41 | -29.41 | -8.33 | +0.02 |
| Quadratic | Combined − CategoryPartition | +156.00 | +0.00 | +0.00 | +0.00 | +0.14 |
| Quadratic | Metamorphic − Combinatorial | +78.00 | -11.76 | -11.76 | -1.67 | +0.03 |
| Quadratic | Combined − Combinatorial | +187.00 | +17.65 | +17.65 | +6.66 | +0.15 |
| Quadratic | Combined − Metamorphic | +109.00 | +29.41 | +29.41 | +8.33 | +0.12 |
| DateHelper | Combinatorial − CategoryPartition | -11589.00 | +0.00 | +0.00 | +0.00 | -4.22 |
| DateHelper | Metamorphic − CategoryPartition | -13723.00 | -100.00 | -50.00 | -64.10 | -7.15 |
| DateHelper | Combined − CategoryPartition | +2236.00 | +0.00 | +0.00 | +0.00 | +1.05 |
| DateHelper | Metamorphic − Combinatorial | -2134.00 | -100.00 | -50.00 | -64.10 | -2.93 |
| DateHelper | Combined − Combinatorial | +13825.00 | +0.00 | +0.00 | +0.00 | +5.27 |
| DateHelper | Combined − Metamorphic | +15959.00 | +100.00 | +50.00 | +64.10 | +8.20 |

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
