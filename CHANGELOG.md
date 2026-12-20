# Changelog & Upgrade Notes

## 2026-12 — Kotlin 2.5.0 & Gradle 9.9.3 Upgrade

Summary of toolchain, dependency, test infrastructure, and CI upgrades:

### Toolchain & Build
| Component | Old Version | New Version | Notes |
| :--- | :--- | :--- | :--- |
| Kotlin | `1.9.22` (`settings`: `1.9.20`) | `2.5.0` | Centralized in `gradle/libs.versions.toml`, K2 compiler enabled |
| Gradle | `8.6` | `9.9.3` | Wrapper regenerated for Gradle 9.9.3 |
| `foojay-resolver-convention` | `0.5.0` | `1.0.0` | Configured in `settings.gradle.kts` |
| JDK Toolchain | Java 17 | Java 17 | Temurin 17 in CI |

### Core & Runtime Dependencies
| Library | Old Version | New Version | Notes |
| :--- | :--- | :--- | :--- |
| `kotlinx-coroutines` | `1.8.0-RC2` | `1.11.0` | Core and `kotlinx-coroutines-test` |
| `kotlinx-serialization-json` | `1.6.2` | `1.13.0` | Version catalog updated |
| `kotlinx-datetime` | `0.5.0` | `0.8.0` | Migrated in Part C: `Instant` and `Clock` moved to `kotlin.time` |
| `kotlinx-cli` | `0.3.6` | `0.3.6` | Unchanged (latest stable) |
| `kotlin-result` | `1.1.18` | `2.3.1` | Full API migration (`unwrap()`, `is Ok`/`is Err`, `getError()`) |
| `kotlin-logging` | `6.0.3` | `8.0.7` | Updated in version catalog |
| `logback-classic` | `1.4.14` | `1.6.8` | Updated in version catalog |
| `ktor` | `2.3.4` | `3.6.2` | Catalog updated (`ktor-server-test-host`) |
| `xmlutil` | `0.86.3` | `1.0.2.1` | Version catalog updated |
| `pbandk` | `0.14.2` | `0.16.0` | Version catalog updated (`nativeMain` disabled) |
| `progressbar` | `0.9.3` | `0.10.2` | Updated in version catalog |

### Test Infrastructure & CI
| Component | Old Version | New Version | Notes |
| :--- | :--- | :--- | :--- |
| `junit-jupiter` | `5.10.0` | `6.1.3` | Added `junit-platform-launcher` for Gradle 9 |
| `kotest-property` | `5.7.2` | `6.2.7` | Property-based test suite verified |
| `mockk` | `1.13.7` | `1.14.13` | JVM test mocking verified |
| GitHub Actions (`unit-tests.yml`) | `checkout@v2`, `setup-java@v2` (Zulu) | `checkout@v4`, `setup-java@v4` (Temurin 17), `gradle/actions/setup-gradle@v4` | Runs `./gradlew :egklib:jvmTest` on push and PR |
| GitHub Actions (`codeql.yml`) | `checkout@v3`, `setup-java@v3`, `codeql-action@v2` | `checkout@v4`, `setup-java@v4` (Temurin 17), `setup-gradle@v4`, `codeql-action@v3` | Updated to supported action versions. Known limitation: the CodeQL Kotlin extractor supports Kotlin below 2.4.30, so analysis is skipped with a warning until CodeQL supports Kotlin 2.5.0 |


### Source Code Migration
| Part | Change | Notes |
| :--- | :--- | :--- |
| A | Gradle and Kotlin upgrade, version catalog, build script cleanup | K2 compiler enabled |
| B | `kotlin-result` 2.3.1 API migration | `unwrap()`, `is Ok`/`is Err`, `getError()` |
| C | `kotlinx-datetime` 0.8.0, enum `.values()` replaced by `.entries`, K2 warning cleanup | Redundant `@OptIn` removed |
| D | Test, CI and documentation upgrade | Deprecated `Arb.single()` calls removed, redundant `!!` and `.toInt()` removed in tests |

### Verification
`./gradlew clean build` and `./gradlew :egklib:jvmTest` were run on Java 17 on the integrated `main` branch (Parts A, B, C and D combined). Result: 406 tests, 405 passed, 1 skipped, 0 failed. The `--help` option was checked for `RunCreateElectionConfig` and `RunAccumulateTally`.
