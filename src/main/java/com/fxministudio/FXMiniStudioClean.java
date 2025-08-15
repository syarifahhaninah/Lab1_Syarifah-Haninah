package com.fxministudio;

import com.fxministudio.controller.ClockPaneController;
import com.fxministudio.controller.GraphicsBindingController;
import com.fxministudio.controller.LayoutPlaygroundController;
import com.fxministudio.service.FileService;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FXMiniStudioClean extends Application {

    private static final String CSS_FILE = "/styles.css";
    private static final String CSS_DARK_FILE = "/styles-dark.css";
    private static final String WINDOW_TITLE = "FX Mini Studio - Clean OOP Design Demo";
    private static final int WINDOW_WIDTH = 900;
    private static final int WINDOW_HEIGHT = 600;

    private LayoutPlaygroundController layoutController;
    private GraphicsBindingController graphicsController;
    private ClockPaneController clockPaneController;
    private final ObservableList<String> listViewItems = FXCollections.observableArrayList();
    private final FileService fileService = new FileService();
    private boolean isDarkTheme = false;
    private Scene mainScene;

    @Override
    public void start(Stage primaryStage) {
        try {
            initializeControllers();
            mainScene = createMainScene(); // Assign to mainScene
            setupStage(primaryStage, mainScene);
        } catch (Exception e) {
            showErrorAlert("Application Startup Error",
                         "Failed to start FXMiniStudio: " + e.getMessage());
        }
    }

    private void initializeControllers() {
        try {
            listViewItems.addAll(fileService.loadItems());
            layoutController = new LayoutPlaygroundController(listViewItems, fileService);
            graphicsController = new GraphicsBindingController();
            clockPaneController = new ClockPaneController();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize controllers", e);
        }
    }

    private Scene createMainScene() {
        BorderPane root = new BorderPane();
        MenuBar menuBar = createMenuBar();
        TabPane tabPane = createMainTabPane();

        HBox topSection = new HBox();
        topSection.setAlignment(Pos.CENTER_LEFT);
        topSection.setSpacing(20);
        topSection.setPadding(new Insets(10, 15, 15, 15));
        topSection.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa); -fx-border-color: #dee2e6; -fx-border-width: 0 0 1px 0;");

        ToggleButton themeToggle = new ToggleButton("🌙 Dark Theme");
        themeToggle.setStyle("-fx-background-color: linear-gradient(to bottom, #6c757d, #545b62); -fx-text-fill: white; -fx-background-radius: 20px; -fx-padding: 8px 16px; -fx-font-weight: bold;");
        themeToggle.setOnAction(e -> toggleTheme(themeToggle, root));
        
        topSection.getChildren().addAll(menuBar, themeToggle);

        root.setTop(topSection);
        root.setCenter(tabPane);
        root.setPadding(new Insets(0));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa);");

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        applyCssTheme(scene);

        return scene;
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();
        Menu aboutMenu = new Menu("About");
        MenuItem aboutItem = new MenuItem("About FX Mini Studio");
        aboutItem.setOnAction(e -> showAboutDialog());
        aboutMenu.getItems().add(aboutItem);
        menuBar.getMenus().add(aboutMenu);
        return menuBar;
    }

    private void showAboutDialog() {
        Stage aboutStage = new Stage();
        aboutStage.setTitle("About FX Mini Studio");

        VBox aboutContent = new VBox(15);
        aboutContent.setPadding(new Insets(20));
        aboutContent.setAlignment(Pos.CENTER);

        Label headerLabel = new Label("FX Mini Studio");
        headerLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label versionLabel = new Label("JavaFX Fundamentals Demonstration");
        versionLabel.setStyle("-fx-font-size: 14px;");

        Label featuresLabel = new Label("Application Features:");
        featuresLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        Label featuresText = new Label("""
            ✓ Layout management (BorderPane, HBox, VBox, GridPane, FlowPane)
            ✓ Property binding (unidirectional & bidirectional)
            ✓ Graphics manipulation and animations
            ✓ Image loading with error handling
            ✓ Reusable ClockPane component
            ✓ CSS theming and styling
            ✓ Multiple Stages demonstration
            """);
        featuresText.setWrapText(true);

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> aboutStage.close());

        aboutContent.getChildren().addAll(headerLabel, versionLabel, featuresLabel, featuresText, closeButton);

        Scene aboutScene = new Scene(aboutContent, 400, 350);

        try {
            String cssFile = isDarkTheme ? CSS_DARK_FILE : CSS_FILE;
            String cssPath = getClass().getResource(cssFile).toExternalForm();
            aboutScene.getStylesheets().add(cssPath);
            if (isDarkTheme) {
                aboutScene.getRoot().getStyleClass().add("dark-theme");
            } else {
                aboutScene.getRoot().getStyleClass().remove("dark-theme");
            }
        } catch (Exception e) {
            System.err.println("Warning: Could not load CSS for About dialog: " + e.getMessage());
        }

        aboutStage.setScene(aboutScene);
        aboutStage.setResizable(false);
        aboutStage.show();
    }

    private void toggleTheme(ToggleButton themeToggle, BorderPane root) {
        isDarkTheme = !isDarkTheme;

        if (isDarkTheme) {
            themeToggle.setText("☀️ Light Theme");
            themeToggle.setStyle("-fx-background-color: linear-gradient(to bottom, #ffc107, #e0a800); -fx-text-fill: #212529; -fx-background-radius: 20px; -fx-padding: 8px 16px; -fx-font-weight: bold;");
            root.getStyleClass().add("dark-theme");
            root.setStyle("-fx-background-color: linear-gradient(to bottom, #22272e, #1a1d22);");
        } else {
            themeToggle.setText("🌙 Dark Theme");
            themeToggle.setStyle("-fx-background-color: linear-gradient(to bottom, #6c757d, #545b62); -fx-text-fill: white; -fx-background-radius: 20px; -fx-padding: 8px 16px; -fx-font-weight: bold;");
            root.getStyleClass().remove("dark-theme");
            root.setStyle("-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa);");
        }

        if (mainScene != null) {
            mainScene.getStylesheets().clear();
            applyCssTheme(mainScene);
        }
    }

    private TabPane createMainTabPane() {
        TabPane tabPane = new TabPane();

        try {
            Tab layoutTab = createLayoutTab();
            Tab graphicsTab = createGraphicsTab();
            Tab clockPaneTab = createClockPaneTab();

            tabPane.getTabs().addAll(layoutTab, graphicsTab, clockPaneTab);
            tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        } catch (Exception e) {
            showErrorAlert("Tab Creation Error",
                         "Failed to create application tabs: " + e.getMessage());
        }

        return tabPane;
    }

    private Tab createLayoutTab() {
        return layoutController.createTab();
    }

    private Tab createGraphicsTab() {
        return graphicsController.createTab();
    }

    private Tab createClockPaneTab() {
        return clockPaneController.createTab();
    }

    private void applyCssTheme(Scene scene) {
        try {
            String cssFile = isDarkTheme ? CSS_DARK_FILE : CSS_FILE;
            String cssPath = getClass().getResource(cssFile).toExternalForm();
            scene.getStylesheets().add(cssPath);
        } catch (Exception e) {
            System.err.println("Warning: Could not load CSS file: " + e.getMessage());
        }
    }

    private void setupStage(Stage primaryStage, Scene scene) {
        primaryStage.setTitle(WINDOW_TITLE);
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(WINDOW_WIDTH * 0.75);
        primaryStage.setMinHeight(WINDOW_HEIGHT * 0.75);
        primaryStage.show();
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        try {
            String cssFile = isDarkTheme ? CSS_DARK_FILE : CSS_FILE;
            String cssPath = getClass().getResource(cssFile).toExternalForm();
            alert.getDialogPane().getStylesheets().add(cssPath);
            if (isDarkTheme) {
                alert.getDialogPane().getStyleClass().add("dark-theme");
            } else {
                alert.getDialogPane().getStyleClass().remove("dark-theme");
            }
        } catch (Exception e) {
            System.err.println("Warning: Could not load CSS for Alert dialog: " + e.getMessage());
        }

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
