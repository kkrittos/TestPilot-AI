# TestPilot AI

Educational Java 17 prototype for QA test-case generation. The planned product uses AI and Jira integration; this prototype uses deterministic templates, not a live LLM.

## Run checks

```sh
javac -d out src/*.java
java -cp out TestCaseGeneratorTest
```

## Workflow

Feature branches target `main` through pull requests. Review changes and run checks before merging.

## Known limitation

Generated cases are scenario labels, not complete test cases with steps and expected results. This is tracked as a defect against the planned product requirements.
