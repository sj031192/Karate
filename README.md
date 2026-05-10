# Karate API Automation Framework

A simple Karate-based API automation framework for writing, running, and extending automated API tests.

## Overview

This project is built with:
- Karate DSL for API automation
- JUnit 5 for test execution
- Maven for build and dependency management
- Java 17 as the target runtime

## Prerequisites

Make sure the following are installed:
- Java 17
- Maven 4.0.0-rc-5 (or compatible Maven 4+)

Confirm with:
```bash
java --version
mvn --version
```

## Project Structure

- `pom.xml` — Maven configuration and dependencies
- `src/test/resources/features/` — Karate feature files
- `src/test/resources/karate-config.js` — Karate configuration and global variables
- `src/test/java/` — JUnit runner classes and test entry points

## How to Add Automation for a New API

1. Add a new Karate feature file in `src/test/resources/features/`.
   - Example: `src/test/resources/features/new-api.feature`
   - Define one or more scenarios using Karate syntax.

2. Use the existing `karate-config.js` file for shared configuration.
   - Add or update global variables like `baseUrl`, headers, tokens, or environment values.

3. Create or update a JUnit runner if needed.
   - You can reuse `TestLocal.java`, `Runner.java`, or `RunnerClass.java`.
   - For a new API feature, you may add a dedicated runner class or invoke the feature via `karate.options`.

### Example new feature entry

```gherkin
Feature: New API automation

  Scenario: Verify GET /api/items returns success
    Given url baseUrl + '/api/items'
    When method get
    Then status 200
```

## Execute Tests

### Run the full test suite

```bash
mvn clean test
```

### Run a single Karate feature via a JUnit runner

```bash
mvn clean test -Dtest=TestLocal
```

### Run a specific feature file directly

```bash
mvn clean test -Dtest=TestLocal -Dkarate.options="classpath:features/new-api.feature"
```

### Run all Karate features

```bash
mvn clean test -Dkarate.options="classpath:features"
```

## If You Add a New API

1. Add the new feature file under `src/test/resources/features/`.
2. Update `karate-config.js` if the API requires new shared data, headers, or baseUrl configuration.
3. Optionally add a dedicated JUnit runner class under `src/test/java/`.
4. Execute the new API test:
   ```bash
   mvn clean test -Dtest=TestLocal -Dkarate.options="classpath:features/<your-file>.feature"
   ```

## Notes

- Keep feature file names meaningful and use `classpath:features/` paths in runners.
- Karate supports data-driven scenarios, JSON payloads, and dynamic configuration via `karate-config.js`.
- When running tests, Maven will compile and execute the suite using the configured Java target.
