# ElectionGuard-Kotlin-Multiplatform

_last update 12/18/2026_

ElectionGuard-Kotlin-Multiplatform (EGK) is a [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) 
implementation of 
[ElectionGuard](https://github.com/microsoft/electionguard), 
[version 2.0.0](https://github.com/microsoft/electionguard/releases/download/v2.0/EG_Spec_2_0.pdf), 
available under an MIT-style open source [License](LICENSE). 

Our GitHub repository is now hosted by [VotingWorks](https://www.voting.works/).

Currently we have ~88% LOC code coverage on the common and jvm core library (7024/7995 LOC). We are focusing on just 
the JVM implementation, and will consider native and other implementations in the future. 

Library dependencies are summarized [here](dependencies.txt).

Currently Java 17, Gradle 9.9.3, and Kotlin 2.5.0 are required.

*Table of contents*:
<!-- TOC -->
* [ElectionGuard-Kotlin-Multiplatform](#electionguard-kotlin-multiplatform)
  * [Getting Started](#getting-started)
  * [Workflow and Command Line Programs](#workflow-and-command-line-programs)
  * [Serialization](#serialization)
    * [JSON Serialization specification](#json-serialization-specification)
  * [Validation](#validation)
  * [Verification](#verification)
  * [Test Vectors](#test-vectors)
  * [Implementation Notes](#implementation-notes)
  * [Upgrade Notes](#upgrade-notes)
  * [Authors](#authors)
<!-- TOC -->

## Getting Started
* [Getting Started](docs/GettingStarted.md)

## Workflow and Command Line Programs
* [Workflow and Command Line Programs](docs/CommandLineInterface.md)
* [Encryption Workflow](docs/Encryption.md)
* [Pre-encryption Workflow](docs/Preencryption.md)


## Serialization

_We are waiting for the 2.0 JSON serialization specification from Microsoft, before finalizing our serialization. For now,
we are still mostly using the 1.9 serialization._

Support for [Protocol Buffers](https://en.wikipedia.org/wiki/Protocol_Buffers) has been moved to [this repo](https://github.com/JohnLCaron/egk-protobuf).

### JSON Serialization specification
* [JSON serialization 1.9](docs/JsonSerializationSpec1.9.md)
* [Election Record JSON directory and file layout](docs/ElectionRecordJson.md)

## Validation
* [Input Validation](docs/InputValidation.md)
* [Tally Validation](docs/TallyValidation.md)

## Verification
* [Verification](docs/Verification.md)

## Test Vectors
These are JSON files that give inputs and expected outputs for the purpose of testing interoperability between implementations.
* [Test Vectors](docs/TestVectors.md)

## Implementation Notes
* [Cryptography Notes](docs/CryptographyNotes.md)
* [Implementation Notes](docs/ImplementationNotes.md)

## Upgrade Notes
This project has been upgraded to **Kotlin 2.5.0** (K2 compiler), **Gradle 9.9.3**, **JUnit 6.1.3**, **Kotest 6.2.7**, **Kotlinx Coroutines 1.11.0**, **Kotlin Result 2.3.1**, and **MockK 1.14.13** on **Java 17**.
Parts A (build), B (`kotlin-result`), C (main-code libraries, `kotlinx-datetime` 0.8.0, enum `entries`, K2 warnings) and D (tests, CI, documentation) are complete. `./gradlew clean build` and `./gradlew :egklib:jvmTest` pass (406 tests, 405 passed, 1 skipped, 0 failed).
For the full list of dependency and toolchain version changes, see [CHANGELOG.md](CHANGELOG.md).

## Authors
- [John Caron](https://github.com/JohnLCaron)
- [Dan S. Wallach](https://www.cs.rice.edu/~dwallach/)
