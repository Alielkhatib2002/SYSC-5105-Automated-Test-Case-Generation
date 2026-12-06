#!/bin/bash

# AI Declaration: ChatGPT helped with this measurement script

./gradlew testClasses || exit 1

for suite in Combinatorial CategoryPartition Metamorphic Combined
do
    mkdir -p "raw-data/$suite"

    filter="*Quadratic${suite}Test"

    if [ "$suite" = "Combined" ]; then
        filter="*QuadraticTests.*Test"
    fi

    for i in {1..5}
    do
        echo "===== $suite - Run $i ====="

        ./gradlew cleanTest test --tests "$filter"

        grep -h "<testsuite " build/test-results/test/TEST-*.xml \
            | tee "raw-data/$suite/run$i.txt"
    done

    ./gradlew jacocoTestReport -x test
    cp -r build/jacocoHtml "raw-data/$suite/"
    cp -r build/customJacocoReportDir "raw-data/$suite/"
done