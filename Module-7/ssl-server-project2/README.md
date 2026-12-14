# Artemis Financial – Secure Software Application

**Developer:** Richard Hren  
**Course:** CS 305 – Software Security  
**Assignment:** Project Two

## Overview

Educational demonstration of SHA-256 checksum generation, HTTPS/TLS, self-signed certificates, dependency analysis and JUnit testing. This portfolio copy preserves the submitted Java source, tests and Maven configuration. It excludes private keys, certificates, credentials and generated build files.

**Not production-ready:** The original Spring Boot 2.2.4.RELEASE dependencies have known vulnerability findings. Run only locally with non-sensitive demonstration data. Upgrade and reassess dependencies before any deployment. Publish course-provided code only if permitted by SNHU.

## Local setup (Windows PowerShell)

Install a JDK with keytool and Apache Maven. The original project used Java 21 runtime with Java 8 source compatibility. From this project directory, generate a new local keystore:

```powershell
keytool -genkeypair -alias artemis -keyalg RSA -keysize 2048 -sigalg SHA256withRSA -storetype PKCS12 -keystore artemis.p12 -validity 365 -dname "CN=localhost" -ext "SAN=dns:localhost,ip:127.0.0.1"
```

Choose a new unique password when prompted. Set the same password in the current PowerShell session without putting it in command history:

```powershell
$secret = Read-Host "Local keystore password" -AsSecureString
$env:KEYSTORE_PASSWORD = [System.Net.NetworkCredential]::new('', $secret).Password
Remove-Variable secret
mvn test
mvn spring-boot:run
```

Open `https://localhost:8443/hash`. The self-signed certificate is not publicly trusted; verify its identity locally before trusting it. Do not disable certificate verification globally. The application binds to loopback only. Stop it with Ctrl+C and remove the environment variable with `Remove-Item Env:KEYSTORE_PASSWORD`.

For Eclipse, import as an existing Maven project and set KEYSTORE_PASSWORD in the local run configuration. Set the working directory to the project root. Do not share the run configuration or keystore.

## Original submission results

The original project README reported eight passing JUnit tests, zero compilation errors, successful local HTTPS and checksum verification. Baseline and secondary OWASP Dependency-Check scans reported 49 dependencies, 31 unique dependencies, 16 vulnerable dependencies and 295 vulnerability findings, with no increase and no suppressions. OSS Index was disabled. These are historical reported results, not a fresh test or security certification of this portfolio copy.

## Security notes

SHA-256 demonstrates data integrity checking against a trusted reference; it does not encrypt data or authenticate a sender by itself. The local keystore is excluded from version control and its password is supplied through an environment variable. Production use requires supported dependencies, trusted certificates, secure secret management and further security testing.

[Project Two report](../CS%20305%20Project%20Two%20Document.docx)
