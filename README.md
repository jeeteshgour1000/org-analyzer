# Org Analyzer
The logic is split into:
- `App` – starting point, reads CSV and wires everything.
- `Employee` – simple data holder with links to manager and direct reports.
- `OrganizationAnalyzer` – builds the hierarchy and performs the checks.


#### NOTE:-
All commands below should be executed from inside the `org-analyzer` folder.


## How to run
Build the project:     mvn clean test
To build the runnable JAR file:  mvn clean test
Provide the CSV file as an argument:   java -jar target/org-analyzer-1.0-SNAPSHOT.jar employees.csv