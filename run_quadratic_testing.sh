#!/bin/bash

# AI Declaration: ChatGPT helped with this measurement script and the automation of PIT mutation testing to allow people to reproduce report results.

./gradlew testClasses || exit 1

for suite in Combinatorial CategoryPartition Metamorphic Combined
do
    mkdir -p "raw-data/$suite"

    filter="org.TestCaseGeneration.cases.QuadraticTests.Quadratic${suite}Test"

    if [ "$suite" = "Combined" ]; then
        filter="org.TestCaseGeneration.cases.QuadraticTests.*Test"
    fi

    for i in {1..5}
    do
        echo "===== $suite - Run $i ====="

        ./gradlew cleanTest test --tests "$filter"

        grep -h "<testsuite " build/test-results/test/TEST-*.xml \
            | tee "raw-data/$suite/run$i.txt"
    done

    # Branch coverage
    ./gradlew jacocoTestReport -x test
    cp -r build/jacocoHtml "raw-data/$suite/"
    cp -r build/customJacocoReportDir "raw-data/$suite/"

    # Mutation testing
    echo "===== $suite - Mutation Testing ====="
    echo "PIT filter: $filter"

    rm -rf build/reports/pitest "raw-data/$suite/pitest"

    if ./gradlew pitest -PpitFilter="$filter" --rerun-tasks \
        > "raw-data/$suite/pitest.txt" 2>&1
    then
        cp -r build/reports/pitest "raw-data/$suite/"
    else
        echo "PIT failed for $suite"
    fi
done