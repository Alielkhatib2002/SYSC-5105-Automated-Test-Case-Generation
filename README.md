

SYSC 5105 Automated Test Case Generation
Contributors:
 - Ali El-Khatib
 - Hasan Al-hasoo

This project automatically generates tests cases based on combinatorial, category partition, and metamorphic testing techniques on a DateHelper, and a Quadratic Solver.

The project analyzes the coverage score, run times, mutation score of the tests generated for the Quadratic and Date helper programs.

For characteristics and blocks of each program please refer to CharacteristicsAndBlocks.md


### Getting Started

Requriements:
 - Java jdk 21
 - Gradle 9.3.0
 - Python 3.8 (This is only necessary if you would like to use run_generate_data.sh which performs 5 runs automatically for all cases. This script does take a while to run due to the size of the date helper tests)

 Running the Testcases


Implementation of techniques:
 - Category-partition testing: Divides the input characteristics into blocks, then does nested loops through each characteristics and pairs combinations up based on order
 - Combinatorial Testing: The same techniques as category partition, but uses order 2 to indicate pairs
 - Metamorphic: Tests different relations for both programs
 
To run the all the tests on bash:
```bash
./gradlew test
```

To run the all the tests on powershell:
```powershell
.\gradlew.bat test
```

To run on mac: 
```bash
sed -i '' 's/\r$//' gradlew && chmod +x gradlew && ./gradlew test
```

The Results for the testcases is available in raw-data/after/RESULTS.md

 
