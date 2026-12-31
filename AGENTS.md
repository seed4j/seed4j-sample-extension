# Repository Guidelines

## Project Structure & Module Organization

- Main code lives in `src/main/java/com/seed4j/extension`.
- This is a library of Seed4J modules, loaded by seed4j-server or seed4j-cli as a module source (see README).
- Each module is a flat package under `generator/**`: a package-private `*ModuleFactory` and a `*ModuleResource` annotated `@AutoService(Seed4JModuleResourceProvider.class)` (one per module).
- Dependencies versions of the modules are declared by `shared/dependencies/.../Seed4jSampleExtensionDependenciesVersions`.
- Shared cross-module utilities live in `shared/**`.
- Generator templates and versions files are in `src/main/resources/generator/**`.
- Tests are split across `src/test/java` (JUnit/Cucumber glue), `src/test/features` (Gherkin), and `src/test/resources` (fixtures).
- Supporting docs are in `documentation/`.

## Build, Test, and Development Commands

- `./mvnw clean verify`: full build (unit + cucumber tests, checkstyle, JaCoCo checks). It needs Seed4J 3.0: until it is released, install seed4j `main` first.
- `./mvnw test`: fast test pass (Surefire; excludes `*IT*` and `*CucumberTest*`).
- `./mvnw failsafe:integration-test failsafe:verify`: run integration and Cucumber suites only.
- `npm ci`: install Node-based tooling.
- `npm run prettier:check`: verify formatting.
- `npm run prettier:format`: apply formatting fixes.

## Coding Style & Naming Conventions

- Follow `.editorconfig`: UTF-8, LF, final newline, 2-space indentation.
- Java style is enforced by Checkstyle (`checkstyle.xml`): lower-case packages, `UpperCamelCase` types, `lowerCamelCase` methods/fields.
- Use JUnit 5 (`org.junit.jupiter`); non-Jupiter `org.junit` imports are blocked.
- Depend only on `seed4j-api` and the `toolkit` jar of seed4j-core-modules; no Spring.
- Run Prettier for changed files (`.husky/pre-commit` executes `lint-staged`).

## Testing Guidelines

- Frameworks: JUnit 5, AssertJ, Cucumber, with the tools of `seed4j-test` (`assertThatModule`, the Cucumber steps of `com.seed4j.test.cucumber`).
- Preferred test annotations: `@UnitTest`, `@ComponentTest`.
- Naming: unit/component tests as `*Test`; integration tests as `*IT*`; Cucumber launcher as `*CucumberTest*`.
- Coverage is strict: JaCoCo enforces 100% line and branch coverage at class level during `verify`.
- Keep Gherkin scenarios in `src/test/features` and glue code in `src/test/java/.../cucumber`.

## Commit & Pull Request Guidelines

- Follow existing history style: short imperative subjects (example: `Fix sonar configuration`).
- Conventional commit prefixes are used for dependency automation (example: `chore(deps): ...`, `fix(deps): ...`).
- Keep commits focused and atomic; avoid mixing refactors with behavior changes.
- PRs should include: what changed, why, validation steps run (at least `./mvnw clean verify` and `npm run prettier:check`), and linked issue/context.

## Execution Plans for Complex Tasks

For complex features or significant refactors, use an Execution Plan (see `.agent/PLANS.md`) from design through implementation.

## Sonar and Cleanup Learnings

For Sonar-specific cleanup patterns and the validated local Sonar workflow used in this repository, see `.agent/SONAR_LEARNINGS.md`.
