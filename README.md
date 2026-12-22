# Docker + Selenium Java + TestNG: Checkpoint 1

## Requirements
- Windows PowerShell, Docker Desktop running with Linux containers and WSL 2
- Java 17 (`java -version`) and Maven 3 (`mvn -version`) on PATH
- Internet connection to download Maven dependencies and Docker image and reach the demo website
- Port 4444 available; at least ~2 GB RAM available for Chrome container

## Steps
1. Extract this ZIP to `C:\DockerSeleniumCheckpoint1` (ensure `pom.xml` is directly in this directory).
2. Open PowerShell and `cd C:\DockerSeleniumCheckpoint1`.
3. Run `java -version`, `mvn -version`, `docker version`.
4. Run `powershell -ExecutionPolicy Bypass -File .\start-grid.ps1`.
5. Open `http://localhost:4444` to see Selenium Grid.
6. Run `mvn clean test` (or `powershell -ExecutionPolicy Bypass -File .un-tests.ps1`).
7. Expected: `Tests run: 1, Failures: 0, Errors: 0, Skipped: 0` and `BUILD SUCCESS`.
8. Results: `target\surefire-reports\` including `TEST-TestSuite.xml` or similar XML file and HTML/text outputs.
9. Run `docker compose down` when finished.

## What happens
Java and Maven run on Windows. Docker Compose starts a Linux container containing Selenium Grid + Chrome. `RemoteWebDriver` connects from Windows to `http://localhost:4444`. Chrome inside the container opens `https://the-internet.herokuapp.com/login` and logs in using the public demo credentials. Maven Surefire writes XML reports on Windows.

## Troubleshooting
- `mvn not recognized`: install Maven and configure PATH; `mvn -version` must work before proceeding.
- `java` wrong version: set JAVA_HOME to JDK 17 and ensure PATH points to it.
- Port 4444 already allocated: stop previous Selenium containers using `docker ps`, `docker stop <name>`; then rerun.
- Docker daemon unavailable: open Docker Desktop and wait for engine.
- Browser session error: run `docker compose logs selenium-chrome` and check Grid UI.
- Site unreachable: check network access to the demo URL from Docker environment; public demo uptime is not guaranteed.
- Maven download failures: verify network/proxy and Maven Central access.
- The Selenium image is pinned to 4.30.0 for this learning example; it must be available from Docker Hub.
