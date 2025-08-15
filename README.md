# FX Mini Studio

A comprehensive JavaFX desktop application demonstrating layout management, property binding, graphics manipulation, and reusable component development.

## Project Information

Application Name: FX Mini Studio
JavaFX Version: 21.0.2
JDK Version: Java 17+ (Currently configured for Java 23)
Build System: Maven
Main Class: `com.fxministudio.FXMiniStudioClean`

## Build and Run Instructions

### Prerequisites
- Java 17 or higher installed
- Maven 3.6+ installed
- JavaFX 21+ (automatically managed by Maven dependencies)

### Using VS Code 
1. Navigate to the EXPLORER -> JAVA PROJECT -> fx-mini-studio -> Debug (Play Button)


### Using Maven (Recommended)

1. Clean and compile the project:
   ```bash
   mvn clean compile
   ```

2. Run the application:
   ```bash
   mvn javafx:run
   ```

3. Package the application:
   ```bash
   mvn clean package
   ```

### Using IDE (IntelliJ IDEA / Eclipse)

1. Import the project as a Maven project
2. Ensure JavaFX modules are configured 
3. Run the main class: `com.fxministudio.FXMiniStudioClean`
   ```
   --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml,javafx.media,javafx.web
   ```

### Manual Compilation and Execution

1. Compile with module path:
   ```bash
   javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.base,javafx.graphics -d target/classes src/main/java/module-info.java src/main/java/com/fxministudio/*.java src/main/java/com/fxministudio/*/*.java
   ```

2. Run with module path:
   ```bash
   java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.base,javafx.graphics -cp target/classes com.fxministudio.FXMiniStudioClean
   ```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── module-info.java                    # Java module configuration
│   │   └── com/fxministudio/
│   │       ├── FXMiniStudioClean.java         # Main application class
│   │       ├── controller/                     # MVC Controllers
│   │       │   ├── BaseController.java
│   │       │   ├── ClockPaneController.java
│   │       │   ├── GraphicsBindingController.java
│   │       │   └── LayoutPlaygroundController.java
│   │       ├── model/                          # Data models
│   │       │   └── Theme.java
│   │       ├── service/                        # Business logic
│   │       │   └── FileService.java
│   │       └── view/                           # Custom components
│   │           └── ClockPane.java
│   └── resources/
│       ├── styles.css                          # Light theme
│       ├── styles-dark.css                     # Dark theme
│       └── images/
│           └── default.png                     # Default image asset
```

## Author
Syarifah Haninah

