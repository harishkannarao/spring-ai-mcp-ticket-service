# Project Setup and Execution Guide

## JDK Version
This project requires **Java 25** as the target JDK version.

## Build Tool
This project uses **Maven Wrapper** for build execution. 

### Running Commands
To execute Maven commands, use the Maven wrapper script instead of installing Maven directly:

```bash
# To compile the project
./mvnw clean install -DskipTests -DskipITs
```

```bash
# To run all unit tests
./mvnw clean test
```

```bash
# To run single unit tests
./mvnw clean test -Dtest=SampleTest#testSomething
```

```bash
# To run all integration tests
./mvnw clean verify -DskipTests
```

```bash
# To run single integration tests
./mvnw clean verify -DskipTests -Dit.test=SampleIT#testSomeIntegration
```

```bash
# To build the project
./mvnw clean install
```

```bash
# To run the application
./mvnw spring-boot:run
```

### Why Maven Wrapper?
The Maven wrapper (`mvnw`) ensures that everyone working on this project uses the same Maven version, avoiding compatibility issues. It automatically downloads and uses the correct Maven version specified in the project.

## Documentation
For additional documentation and references, please see the [HELP.md](HELP.md) or [README.md](README.md) file which contains:
- Reference documentation links
- Guide references
- Maven parent overrides information

## Project Structure
- Main application: `src/main/java/com/harishkannarao/ai/mcp/ticket/SpringAiMcpTicketServiceApplication.java`
- Test files: `src/test/java/com/harishkannarao/ai/mcp/ticket/`

## Running the Application
To run the Spring Boot application:
1. Make sure you're in the project root directory
2. Execute: `./mvnw spring-boot:run`
3. The application will start and be available at `http://localhost:8080`