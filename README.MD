# MCP Match List

A Spring Boot application that demonstrates a Match list service with Model Context Protocol (MCP) server integration and Spring AI capabilities.

## Project Overview

This project is built with:
- **Spring Boot** 4.0.3
- **Java** 17
- **Spring AI** 2.0.0-M2
- **Maven** for build management
- **MCP Server** for model context protocol integration

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK)** 17 or higher
  - Download from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
  - Verify installation: `java -version`

- **Maven** 3.6 or higher
  - Download from: https://maven.apache.org/download.cgi
  - Verify installation: `mvn -version`

- **Git** (optional, for cloning the repository)
  - Download from: https://git-scm.com/

## Setup Steps

### Step 1: Clone or Navigate to Project Directory

If you haven't cloned the project yet:
```bash
git clone <repository-url>
cd mcp_shopping_list
```

Or navigate to the existing project directory:
```bash
cd c:\Users\hp\OneDrive\Documents\AI_WorkSpache\mcp_shopping_list
```

### Step 2: Build the Project

Clean and build the project using Maven:
```bash
mvn clean install
```

This command will:
- Clean any previous build artifacts
- Download dependencies
- Compile the source code
- Run tests
- Package the application

**Expected output:** Build SUCCESS message at the end

### Step 3: Verify Build Artifacts

Check that the JAR file has been created:
```bash
ls -la target/mcp_shopping_list-0.0.1-SNAPSHOT.jar
```

## Running the Application

### Option 1: Run Using Maven

Start the Spring Boot application:
```bash
mvn spring-boot:run
```

The application will start on the default port `8080`.

### Option 2: Run JAR File Directly

After building the project:
```bash
java -jar target/mcp_shopping_list-0.0.1-SNAPSHOT.jar
```

### Option 3: Run from IDE

1. Open the project in your IDE (VS Code, IntelliJ IDEA, Eclipse)
2. Locate `McpShoppingListApplication.java`
3. Right-click and select "Run" or press `Ctrl+Shift+F10` (IntelliJ) / `Ctrl+F11` (Eclipse)

## Application Access

Once the application is running:

- **Base URL:** `http://localhost:8080`
- **Test Endpoint:** `http://localhost:8080/test` (if available)

## Project Structure

```
mcp_shopping_list/
├── src/
│   ├── main/
│   │   ├── java/com/example/mcp_shopping_list/
│   │   │   ├── McpShoppingListApplication.java      # Main Spring Boot app
│   │   │   ├── config/
│   │   │   │   └── McpConfig.java                   # MCP configuration
│   │   │   ├── controller/
│   │   │   │   └── TestController.java              # REST API endpoints
│   │   │   ├── model/
│   │   │   │   └── Match.java                       # Data models
│   │   │   └── service/
│   │   │       └── ScheduleService.java             # Business logic
│   │   └── resources/
│   │       └── application.properties               # Configuration
│   └── test/
│       └── java/com/example/mcp_shopping_list/
│           └── McpShoppingListApplicationTests.java # Unit tests
├── pom.xml                                           # Maven configuration
├── README.MD                                         # This file
├── HELP.md                                          # Additional help
└── mvnw/mvnw.cmd                                    # Maven wrapper scripts
```

## Configuration

### Application Properties

Edit `src/main/resources/application.properties` to modify application settings:

```properties
# Server port (default: 8080)
server.port=8080
spring.application.name=mcp_shopping_list
spring.main.banner-mode=off
logging.level.root=INFO
logging.file.name=mcp-server.log
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n

# Application name
spring.application.name=mcp_shopping_list

# Add more configurations as needed
```

## Development

### Running Tests

Execute unit tests:
```bash
mvn test
```

### Building with Specific Profiles

Clean build:
```bash
mvn clean build
```

Package without running tests:
```bash
mvn clean package -DskipTests
```

## Troubleshooting

### Common Issues

1. **Java not found**
   - Solution: Install JDK 17 and add it to your system PATH

2. **Maven not found**
   - Solution: Install Maven and add it to your system PATH

3. **Port 8080 already in use**
   - Solution: Change the port in `application.properties` or use: `mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"`

4. **Build fails with dependency errors**
   - Solution: Run `mvn clean install` to re-download dependencies

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/test`  | Test endpoint (if configured) |

*Add more endpoints as you develop the application*

## Dependencies

### Core Dependencies
- **spring-ai-starter-mcp-server**: MCP server support
- **spring-boot-starter-web**: Web application framework
- **spring-boot-starter-test**: Testing framework

## References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
- [Model Context Protocol](https://docs.spring.io/spring-ai/reference/api/mcp/mcp-server-boot-starter-docs.html)
- [Maven Documentation](https://maven.apache.org/guides/index.html)

## Next Steps

1. Implement match list business logic
2. Add database integration (JPA/Hibernate)
3. Create REST endpoints for CRUD operations
4. Add authentication and authorization
5. Deploy to cloud platform (AWS, Azure, GCP, etc.)

## Support

For issues or questions:
1. Check the HELP.md file for additional resources
2. Review Spring Boot documentation
3. Consult Spring AI and MCP server documentation
"# springbootwithMcp" 
