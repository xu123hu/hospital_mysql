# Upgrade Plan: hospital_mysql (20260607052034)

- **Generated**: 2026-06-07 05:20 UTC
- **HEAD Branch**: main
- **HEAD Commit ID**: N/A (to be determined during execution)

## Available Tools

**JDKs**
- JDK 11.0.27: D:\JDK11\bin (not used in this upgrade)
- JDK 25.0.2: D:\JAVA_SDK\bin (target JDK, used by all steps)

**Build Tools**
- Maven Wrapper 3.9.16: `mvnw` (project root)

## Guidelines

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: appmod/java-upgrade-20260607052034
- Run tests before and after the upgrade: true

## Upgrade Goals

| Goal | Current | Target |
|------|---------|--------|
| Java Runtime | 21 | 25 (latest LTS) |

## Technology Stack

| Technology/Dependency    | Current | Min Compatible | Why Incompatible                               |
| ------------------------ | ------- | -------------- | ---------------------------------------------- |
| Java                     | 21      | 25             | User requested — upgrade to latest LTS         |
| Spring Boot              | 4.0.6   | 4.0.0          | Spring Boot 4.0.x natively supports Java 25    |
| Spring Framework         | 7.0.x   | 7.0.0          | Spring Framework 7.0 supports Java 17–25       |
| Maven Wrapper            | 3.9.16  | 3.9.0          | Maven 3.9.x supports Java 25                   |
| maven-compiler-plugin    | (managed)| 3.11+         | Managed by spring-boot-starter-parent; compatible with Java 25 |
| MySQL Connector/J        | (managed)| —              | Runtime only; no JDK sensitivity                |
| Lombok                   | (managed)| —              | Annotation processor; compatible with Java 25   |
| Thymeleaf                | (managed)| —              | Template engine; no JDK sensitivity             |
| JPA / Hibernate          | (managed)| —              | Managed by Spring Boot; compatible              |

## Derived Upgrades

No derived upgrades required. Spring Boot 4.0.6 already supports Java 25 natively. All managed dependencies are compatible.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|-----------|---------|--------|--------|--------|
| pom.xml | java.version property | 21 | upgrade | 25 | User requested — latest LTS |

### Source Code Changes

No source code changes required. Java 21 → 25 is source-compatible for standard application code. The project does not use any internal JDK APIs or deprecated-then-removed methods.

### Configuration Changes

No configuration changes required.

### CI/CD Changes

No CI/CD configuration files found in the project.

### Risks & Warnings

- **Minimal risk upgrade**: Java 21 → 25 is a straightforward JDK version bump. Spring Boot 4.0.6 and all managed dependencies already support Java 25. No breaking API changes affect this project's dependency set.

## Upgrade Steps

- **Step 1: Setup Environment**
  - **Rationale**: Ensure JDK 25 is available for compilation and testing. JDK 25.0.2 is already installed at `D:\JAVA_SDK\bin`.
  - **Changes to Make**: None — JDK 25 already present. Verify availability.
  - **Verification**: `D:\JAVA_SDK\bin\java -version` → Expected: Java 25.0.2

- **Step 2: Setup Baseline**
  - **Rationale**: Establish pre-upgrade compilation and test baseline. The project's current `java.version` is 21, but JDK 21 is not installed on this system — baseline will be skipped.
  - **Changes to Make**: None — skipped.
  - **Verification**: Skipped (JDK 21 not available).

- **Step 3: Upgrade Java Version to 25**
  - **Rationale**: Update the `java.version` property to target Java 25. This is the sole configuration change needed; all dependencies are already compatible.
  - **Changes to Make**: Update `<java.version>21</java.version>` → `<java.version>25</java.version>` in `pom.xml`.
  - **Verification**: `mvnw clean test-compile -q` with JDK 25 → Expected: Compilation SUCCESS.

- **Step 4: CVE Validation & Fix**
  - **Rationale**: Scan direct dependencies for known vulnerabilities and apply fixes if any are found.
  - **Changes to Make**: Run CVE scan; upgrade any vulnerable dependencies if needed.
  - **Verification**: CVE re-scan confirms all vulnerabilities resolved.

- **Step 5: Final Validation**
  - **Rationale**: Full rebuild and test suite execution with JDK 25 to confirm upgrade success.
  - **Changes to Make**: None — verify everything works.
  - **Verification**: `mvnw clean test` with JDK 25 → Expected: Compilation SUCCESS, all tests pass.
