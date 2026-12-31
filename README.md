# Seed4J Sample Extension

[![Build Status][github-actions-image]][github-actions-url]

## Prerequisites

### Java

You need to have Java 25:

- [JDK 25](https://openjdk.org/projects/jdk/25/)

### Node.js and NPM

Before you can build this project, you must install and configure the following dependencies on your machine:

[Node.js](https://nodejs.org/): We use Node to run a development web server and build the project.
Depending on your system, you can install Node either from source or as a pre-packaged bundle.

After installing Node, you should be able to run the following command to install development tools.
You will only need to run this command when dependencies change in [package.json](package.json).

```
npm install
```

## Local environment

<!-- seed4j-needle-localEnvironment -->

## Build

This extension is a library of Seed4J modules: build and test it with

```bash
./mvnw clean verify
```

It needs Seed4J 3.0. Until it is released, install it from the `main` branch of
[seed4j](https://github.com/seed4j/seed4j) first (`./mvnw install -DskipTests` in its folder).

## Use

Install the extension (`./mvnw install`), then declare it as a module source of seed4j-server (or seed4j-cli), next to
seed4j-core-modules:

```yaml
seed4j:
  sources:
    - coordinate: com.seed4j:seed4j-core-modules:<seed4j version>
    - coordinate: com.seed4j.extension:seed4j-sample-extension:0.0.1-SNAPSHOT
```

Its modules (`banner-seed4j-v7`, `spring-boot-startup-report`, `prettier-plugin-properties`...) are then listed and
applied like the modules of seed4j-core-modules.

## Sonar

```bash
docker compose -f src/main/docker/sonar.yml up -d
```

```bash
./mvnw clean verify sonar:sonar
```

<!-- seed4j-needle-startupCommand -->

## Documentation

- [Package types](documentation/package-types.md)
- [Assertions](documentation/assertions.md)
- [Module creation](documentation/module-creation.md)
- [Hexagonal architecture](documentation/hexagonal-architecture.md)
- [sonar](documentation/sonar.md)

<!-- seed4j-needle-documentation -->

[github-actions-image]: https://github.com/seed4j/seed4j-sample-extension/workflows/build/badge.svg
[github-actions-url]: https://github.com/seed4j/seed4j-sample-extension/actions
