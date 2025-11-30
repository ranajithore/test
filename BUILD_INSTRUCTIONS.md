# Build and Run Instructions

## Prerequisites
- Java 17 installed ✅ (You have: openjdk 17.0.3)

## Option 1: Install Maven (Recommended)

Since you don't have Maven installed, here are the options:

### Install via Homebrew (after installing Xcode):
```bash
# First install Xcode from App Store if not already installed
xcode-select --install

# Then install Maven
brew install maven

# Verify installation
mvn --version
```

### Or download Maven manually:
```bash
# Download Maven
curl -O https://dlcdn.apache.org/maven/maven-3/3.9.5/binaries/apache-maven-3.9.5-bin.tar.gz

# Extract
tar -xzf apache-maven-3.9.5-bin.tar.gz

# Move to /usr/local
sudo mv apache-maven-3.9.5 /usr/local/maven

# Add to PATH (add to ~/.zshrc)
export PATH=/usr/local/maven/bin:$PATH

# Source the file
source ~/.zshrc

# Verify
mvn --version
```

## Option 2: Use Maven Wrapper (Already Configured)

The project includes Maven wrapper files, but they need the wrapper JAR which requires Maven to initialize.

## Option 3: Use IDE

### IntelliJ IDEA:
1. Open the project folder in IntelliJ IDEA
2. IDEA will automatically detect the `pom.xml` and import the Maven project
3. Wait for dependencies to download
4. Right-click on `Application.java` → Run

### VS Code with Java Extensions:
1. Install "Extension Pack for Java" from Microsoft
2. Install "Spring Boot Extension Pack"
3. Open the project folder
4. VS Code will automatically detect Maven project
5. Click "Run" button or use the Spring Boot Dashboard

## Once Maven is Installed

### Build the project:
```bash
cd /Users/ranajithore/vscode/hackerrank
mvn clean install
```

### Run the application:
```bash
mvn spring-boot:run
```

### Run tests:
```bash
mvn test
```

### Create executable JAR:
```bash
mvn clean package
java -jar target/covid-api-1.0.0.jar
```

## Quick Start (After Maven is ready)

```bash
# Build and run in one go
mvn spring-boot:run

# Application will start at http://localhost:8080

# Test the health endpoint
curl http://localhost:8080/health

# Get all COVID data
curl http://localhost:8080/covid

# Get COVID entry by ID
curl http://localhost:8080/covid/1

# Get top 5 by deaths
curl http://localhost:8080/covid/top5?by=death

# Get total active cases
curl http://localhost:8080/covid/total?by=active
```

## Troubleshooting

### If you get compilation errors:
- Ensure Java 17 is installed: `java -version`
- Ensure JAVA_HOME is set: `echo $JAVA_HOME`
- Set JAVA_HOME if needed: `export JAVA_HOME=$(/usr/libexec/java_home -v 17)`

### If Maven is not found:
- Follow Option 1 above to install Maven
- Or use an IDE (IntelliJ IDEA or VS Code with Java extensions)

## Project Structure Verification

Run this to see the complete structure:
```bash
cd /Users/ranajithore/vscode/hackerrank
find . -name "*.java" -o -name "*.xml" -o -name "*.yml" | grep -v target | sort
```

## Next Steps

1. Install Maven using one of the methods above
2. Run `mvn clean install` to build the project
3. Run `mvn spring-boot:run` to start the application
4. Access the API at http://localhost:8080
5. Run tests with `mvn test`

The complete Spring Boot application is ready with:
- ✅ All entity classes (Covid model)
- ✅ Repository layer (CovidRepository with JPA)
- ✅ Service layer (CovidService with business logic)
- ✅ Controller layer (REST endpoints)
- ✅ Exception handling (3 custom exceptions)
- ✅ Configuration files (application.yml, pom.xml)
- ✅ Initial data script (data.sql)
- ✅ Unit tests (15+ test cases)
- ✅ Integration tests
- ✅ Comprehensive documentation
