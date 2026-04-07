# interview-spring-boot

Minimal Spring Boot 3 web app (Java 21, Maven). The root URL serves `src/main/resources/static/index.html`.

## Prerequisites

- **Java 21** (JDK)
- No global Maven install required; this repo includes the **Maven Wrapper** (`mvnw`, `mvnw.cmd`).

On macOS or Linux, ensure the wrapper is executable:

```bash
chmod +x mvnw
```

On Windows, use `mvnw.cmd` instead of `./mvnw` in the commands below.

## Maven lifecycle (`mvnw`)

Maven runs **phases** in order along the **default lifecycle**. Invoking a phase runs every earlier phase in that lifecycle (for example, `package` runs `compile` and `test` first).

| Phase | Command | What it does |
|--------|---------|----------------|
| `validate` | `./mvnw validate` | Checks the project is correct and dependencies are resolvable. |
| `compile` | `./mvnw compile` | Compiles main sources to `target/classes`. |
| `test-compile` | `./mvnw test-compile` | Compiles test sources to `target/test-classes`. |
| `test` | `./mvnw test` | Runs unit tests (fails the build on failure). |
| `package` | `./mvnw package` | Runs tests, then builds the artifact (here: executable JAR in `target/`). |
| `verify` | `./mvnw verify` | Runs checks (for example, integration tests if configured) after `package`. |
| `install` | `./mvnw install` | Installs the artifact into your local Maven repository (`~/.m2/repository`). |
| `deploy` | `./mvnw deploy` | Uploads the artifact to a remote repository (requires server configuration in `pom.xml` / `settings.xml`). |

**Clean** is a separate lifecycle. It removes `target/`:

```bash
./mvnw clean
```

Typical combinations:

```bash
./mvnw clean compile          # clean output, compile only
./mvnw clean test             # clean, compile, run tests
./mvnw clean package          # clean, full build through package
./mvnw clean verify           # clean, build, run verify phase
```

### Spring Boot plugin goals

```bash
./mvnw spring-boot:run        # Run the app (dev server, default http://localhost:8080)
./mvnw spring-boot:repackage  # Usually run as part of package; builds the fat JAR
```

Skip tests (use sparingly):

```bash
./mvnw package -DskipTests
./mvnw package -Dmaven.test.skip=true   # skips compiling tests too
```

## Debug: attach from Cursor or VS Code

Use the **Debugger for Java** (included in **Extension Pack for Java**). Attach to a JVM that is already listening for debuggers on a port (JDWP).

### 1. Start the app with the debugger listening

From the project root:

```bash
./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005"
```

- **`server=y`**: this JVM waits for a debugger to connect (it is the “server” side of JDWP).
- **`suspend=n`**: the app starts immediately; use `suspend=y` if you want the JVM to wait for the debugger before running main (useful for debugging startup).
- **`address=*:5005`**: listen on port **5005** on all interfaces; you can use `address=5005` for localhost only.

### 2. Add an attach configuration

Create or edit `.vscode/launch.json` in this project:

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "request": "attach",
      "name": "Attach Spring Boot (5005)",
      "hostName": "localhost",
      "port": 5005
    }
  ]
}
```

### 3. Connect

1. Start the app with the `spring-boot:run` command above.
2. In Cursor or VS Code, open **Run and Debug**, choose **Attach Spring Boot (5005)**, and start debugging.

Set breakpoints in Java sources before or after attaching; execution pauses when those lines run.

### Alternative: launch from the IDE

If you use **Spring Boot Dashboard** or a **Launch** configuration with `"request": "launch"`, the IDE starts the process and attaches for you. The attach flow above is for when **you** start the process with `mvnw` in a terminal.
