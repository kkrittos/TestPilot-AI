# Test case schema

Requirement: FR-02 (structured generation).
Jira: [KAN-17](https://nure-team-zapfixso.atlassian.net/browse/KAN-17).

Each generated test case must contain a non-empty title, ordered execution steps and an expected result. Scenario category is positive, negative or boundary.

Example: Login with valid credentials; steps: enter valid credentials, submit; expected result: authenticated session is created.

The existing Java prototype returns scenario labels only; this document describes the target contract, not implemented behavior.
