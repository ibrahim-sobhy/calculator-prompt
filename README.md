# Calculator
This project will open CLI prompt to calculate arithmetic integer operations like:
- 2+3
- 2*4-5/6
- 4*-2+3*7
## Run the project
You can run the main class `com.ibrahim.calculator.Main`. This will prompt you
with:
```shell
Application is running.

=== Menu ===
1. Calculate
2. Exit
Enter your choice: 
```

Enter value `1` then enter the expression to be calculated
```shell
Enter your choice: 1
Enter expression: 2+3
Result: 5.0
```

## Run the project through Jar
You can build uber jar and then run the jar itself

First build the uber jar
```shell
./gradlew shadowJar
```

Then you can run the jar with
```shell
java -jar build/libs/calculator-app-1.0.0.jar
```

## Run Tests
You can run tests either by run
```shell
./gradlew test
```

Or go directly and run the tests in your IDE 
at `com.ibrahim.calculator.CalculatorTest` under `test` package