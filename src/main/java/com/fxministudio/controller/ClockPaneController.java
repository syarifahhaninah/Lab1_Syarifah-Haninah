package com.fxministudio.controller;

import com.fxministudio.view.ClockPane;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ClockPaneController {
    
    private ClockPane clockPane;
    private ClockPane borderClock;
    private ClockPane vboxClock;
    private ClockPane gridClock;
    private ClockPane demonstrationClock;
    
    public Tab createTab() {
        Tab tab = new Tab("ClockPane Component - Time Management Dashboard");
        tab.setClosable(false);
        
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        
        VBox mainContent = createTimeDashboard();
        scrollPane.setContent(mainContent);
        
        tab.setContent(scrollPane);
        return tab;
    }
    
    /**
     * Creates the main time management dashboard simulating professional time applications.
     * Layout follows time management and dashboard design patterns:
     * - Header with dashboard title and description
     * - Primary clock display (like main time in smart home systems)
     * - Widget gallery showing component reusability (like dashboard widgets)
     * - Control center for time management (like productivity app controls)
     * - Property binding demonstrations (like real-time dashboard updates)
     *
     * @return a VBox containing all time dashboard components
     */
    private VBox createTimeDashboard() {
        VBox timeDashboard = new VBox(20);
        timeDashboard.setPadding(new Insets(20));
        timeDashboard.setAlignment(Pos.TOP_CENTER);
        
        // Dashboard header
        Label dashboardTitle = new Label("⏰ Time Management Dashboard");
        dashboardTitle.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label dashboardSubtitle = new Label("Demonstrating ClockPane component reusability like professional dashboard widgets");
        dashboardSubtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #6c757d; -fx-font-style: italic;");
        
        // Primary time display (main clock)
        VBox primaryTimeDisplay = createPrimaryTimeDisplay();
        
        // Widget gallery (component reusability demonstration)
        VBox widgetGallery = createWidgetGallery();
        
        // Control center (time management controls)
        VBox controlCenter = createTimeControlCenter();
        
        // Dashboard insights (educational information)
        VBox dashboardInsights = createDashboardInsights();
        
        timeDashboard.getChildren().addAll(dashboardTitle, dashboardSubtitle, primaryTimeDisplay, 
                                         widgetGallery, controlCenter, dashboardInsights);
        return timeDashboard;
    }
    
    /**
     * Creates the primary time display area simulating main dashboard clocks.
     * Like the primary time display in smart home dashboards or digital signage.
     *
     * @return VBox containing the main clock display
     */
    private VBox createPrimaryTimeDisplay() {
        VBox primaryDisplay = new VBox(15);
        primaryDisplay.setPadding(new Insets(20));
        primaryDisplay.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #007bff; -fx-border-width: 2px; -fx-border-radius: 12px; -fx-background-radius: 12px;");
        primaryDisplay.setAlignment(Pos.CENTER);
        
        Label displayTitle = new Label("🏠 Primary Time Display (like Smart Home Dashboard)");
        displayTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #007bff;");
        
        // Initialize the main ClockPane
        clockPane = new ClockPane();
        clockPane.setStyle("-fx-border-color: #dee2e6; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        
        // Control buttons for the main clock
        HBox clockControls = new HBox(15);
        clockControls.setAlignment(Pos.CENTER);
        
        Button startStopBtn = new Button("▶️ Start/Stop");
        startStopBtn.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6px;");
        startStopBtn.setOnAction(e -> toggleMainClock());
        
        Button themeBtn = new Button("🎨 Toggle Theme");
        themeBtn.setStyle("-fx-background-color: #6f42c1; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6px;");
        themeBtn.setOnAction(e -> toggleClockTheme());
        
        clockControls.getChildren().addAll(startStopBtn, themeBtn);
        
        primaryDisplay.getChildren().addAll(displayTitle, clockPane, clockControls);
        return primaryDisplay;
    }
    
    /**
     * Creates the widget gallery section showing ClockPane component reusability.
     * Demonstrates how the component can be used in different contexts like dashboard widgets.
     *
     * @return VBox containing widget gallery components
     */
    private VBox createWidgetGallery() {
        VBox widgetGallery = new VBox(15);
        widgetGallery.setPadding(new Insets(20));
        widgetGallery.setStyle("-fx-background-color: #e8f5e8; -fx-border-color: #28a745; -fx-border-width: 2px; -fx-border-radius: 12px; -fx-background-radius: 12px;");
        
        Label galleryTitle = new Label("🔧 Widget Gallery - Component Reusability");
        galleryTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #28a745;");
        
        Label galleryDescription = new Label("Same ClockPane component used in different dashboard widgets");
        galleryDescription.setStyle("-fx-font-style: italic; -fx-text-fill: #6c757d;");
        
        VBox reusabilityDemo = createReusabilityDemo();
        VBox bindingDemo = createPropertyBindingDemo();
        
        widgetGallery.getChildren().addAll(galleryTitle, galleryDescription, reusabilityDemo, bindingDemo);
        return widgetGallery;
    }

    /**
     * Creates a demonstration of ClockPane reusability in different containers.
     * Shows how the component can be dropped into any container.
     *
     * @return a VBox containing multiple ClockPane instances in different layouts
     */
    private VBox createReusabilityDemo() {
        VBox reusabilityBox = new VBox(15);
        reusabilityBox.setPadding(new Insets(15));
        reusabilityBox.setStyle("-fx-background-color: #f8d7da; -fx-background-radius: 8px;");
        
        Label reusabilityTitle = new Label("ClockPane Reusability Demonstration");
        reusabilityTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        
        Label explanationLabel = new Label("The same ClockPane component can be dropped into any container:");
        explanationLabel.setStyle("-fx-font-style: italic;");
        
        // Create multiple containers with ClockPane instances
        HBox containersBox = new HBox(20);
        containersBox.setAlignment(Pos.CENTER);
        
        // ClockPane in BorderPane
        BorderPane borderContainer = new BorderPane();
        borderContainer.setStyle("-fx-border-color: #ccc; -fx-border-width: 2px; -fx-padding: 10px;");
        Label borderLabel = new Label("In BorderPane");
        borderLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        borderClock = new ClockPane(); // Store reference for control
        borderClock.setMaxSize(150, 120);
        borderContainer.setTop(borderLabel);
        borderContainer.setCenter(borderClock);
        borderClock.start(); // Auto-start for demo
        
        // ClockPane in VBox
        VBox vboxContainer = new VBox(5);
        vboxContainer.setAlignment(Pos.CENTER);
        vboxContainer.setStyle("-fx-border-color: #ccc; -fx-border-width: 2px; -fx-padding: 10px;");
        Label vboxLabel = new Label("In VBox");
        vboxLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        vboxClock = new ClockPane(); // Store reference for control
        vboxClock.setMaxSize(150, 120);
        vboxContainer.getChildren().addAll(vboxLabel, vboxClock);
        vboxClock.start(); // Auto-start for demo
        
        // ClockPane in GridPane
        GridPane gridContainer = new GridPane();
        gridContainer.setStyle("-fx-border-color: #ccc; -fx-border-width: 2px; -fx-padding: 10px;");
        gridContainer.setAlignment(Pos.CENTER);
        Label gridLabel = new Label("In GridPane");
        gridLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
        gridClock = new ClockPane(); // Store reference for control
        gridClock.setMaxSize(150, 120);
        gridContainer.add(gridLabel, 0, 0);
        gridContainer.add(gridClock, 0, 1);
        gridClock.start(); // Auto-start for demo
        
        containersBox.getChildren().addAll(borderContainer, vboxContainer, gridContainer);
        
        reusabilityBox.getChildren().addAll(reusabilityTitle, explanationLabel, containersBox);
        return reusabilityBox;
    }
    
    /**
     * Creates a demonstration of ClockPane property binding capabilities.
     * Shows how external components can bind to clock properties.
     *
     * @return a VBox containing property binding examples
     */
    private VBox createPropertyBindingDemo() {
        VBox bindingBox = new VBox(15);
        bindingBox.setPadding(new Insets(15));
        bindingBox.setStyle("-fx-background-color: #d1ecf1; -fx-background-radius: 8px;");
        
        Label bindingTitle = new Label("ClockPane Property Binding Demonstration");
        bindingTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        
        Label explanationLabel = new Label("External components can bind to ClockPane properties:");
        explanationLabel.setStyle("-fx-font-style: italic;");
        
        // Create labels bound to clock properties
        GridPane bindingGrid = new GridPane();
        bindingGrid.setHgap(15);
        bindingGrid.setVgap(10);
        bindingGrid.setAlignment(Pos.CENTER);
        
        // Hour binding
        Label hourLabel = new Label("Hour:");
        hourLabel.setStyle("-fx-font-weight: bold;");
        Label hourValue = new Label();
        hourValue.textProperty().bind(clockPane.hourProperty().asString("%02d"));
        hourValue.setStyle("-fx-background-color: #fff; -fx-padding: 5px; -fx-border-color: #ccc; -fx-border-radius: 3px;");
        
        // Minute binding
        Label minuteLabel = new Label("Minute:");
        minuteLabel.setStyle("-fx-font-weight: bold;");
        Label minuteValue = new Label();
        minuteValue.textProperty().bind(clockPane.minuteProperty().asString("%02d"));
        minuteValue.setStyle("-fx-background-color: #fff; -fx-padding: 5px; -fx-border-color: #ccc; -fx-border-radius: 3px;");
        
        // Second binding
        Label secondLabel = new Label("Second:");
        secondLabel.setStyle("-fx-font-weight: bold;");
        Label secondValue = new Label();
        secondValue.textProperty().bind(clockPane.secondProperty().asString("%02d"));
        secondValue.setStyle("-fx-background-color: #fff; -fx-padding: 5px; -fx-border-color: #ccc; -fx-border-radius: 3px;");
        
        // Running status binding
        Label runningLabel = new Label("Running:");
        runningLabel.setStyle("-fx-font-weight: bold;");
        Label runningValue = new Label();
        runningValue.textProperty().bind(Bindings.when(clockPane.runningProperty())
                .then("Status: Running")
                .otherwise("Status: Stopped"));
        runningValue.setStyle("-fx-background-color: #fff; -fx-padding: 5px; -fx-border-color: #ccc; -fx-border-radius: 3px;");
        
        // Add to grid
        bindingGrid.add(hourLabel, 0, 0);
        bindingGrid.add(hourValue, 1, 0);
        bindingGrid.add(minuteLabel, 2, 0);
        bindingGrid.add(minuteValue, 3, 0);
        bindingGrid.add(secondLabel, 0, 1);
        bindingGrid.add(secondValue, 1, 1);
        bindingGrid.add(runningLabel, 2, 1);
        bindingGrid.add(runningValue, 3, 1);
        
        bindingBox.getChildren().addAll(bindingTitle, explanationLabel, bindingGrid);
        return bindingBox;
    }
    
    /**
     * Creates the time control center section with management controls.
     * Simulates productivity app time management controls like focus timers and task tracking.
     *
     * @return VBox containing time management controls
     */
    private VBox createTimeControlCenter() {
        VBox controlCenter = new VBox(15);
        controlCenter.setPadding(new Insets(20));
        controlCenter.setStyle("-fx-background-color: #fff3cd; -fx-border-color: #ffc107; -fx-border-width: 2px; -fx-border-radius: 12px; -fx-background-radius: 12px;");
        
        Label centerTitle = new Label("⚡ Time Control Center (like Productivity Apps)");
        centerTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #856404;");
        
        Label centerDescription = new Label("Central controls for managing time display and settings");
        centerDescription.setStyle("-fx-font-style: italic; -fx-text-fill: #6c757d;");
        
        HBox masterControls = new HBox(15);
        masterControls.setAlignment(Pos.CENTER);
        
        Button masterStart = new Button("🚀 Start All Clocks");
        masterStart.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 6px;");
        masterStart.setOnAction(e -> startAllClocks());
        
        Button masterStop = new Button("⏹️ Stop All Clocks");
        masterStop.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 6px;");
        masterStop.setOnAction(e -> stopAllClocks());
        
        Button resetAll = new Button("🔄 Reset All");
        resetAll.setStyle("-fx-background-color: #fd7e14; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 6px;");
        resetAll.setOnAction(e -> resetAllClocks());
        
        masterControls.getChildren().addAll(masterStart, masterStop, resetAll);
        
        controlCenter.getChildren().addAll(centerTitle, centerDescription, masterControls);
        return controlCenter;
    }
    
    /**
     * Creates the main clock section with the custom ClockPane component.
     *
     * @return a VBox containing clock demonstration
     */
    private VBox createClockSection() {
        VBox clockSection = new VBox(15);
        clockSection.setAlignment(Pos.CENTER);
        clockSection.setPadding(new Insets(15));
        clockSection.setStyle("-fx-background-color: #e8f4fd; -fx-background-radius: 8px;");
        
        Label clockTitle = new Label("Main ClockPane Component");
        clockTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Create the ClockPane component
        clockPane = new ClockPane();
        clockPane.setPrefSize(250, 200);
        
        // Create control buttons
        HBox clockControls = createClockControls();
        
        clockSection.getChildren().addAll(clockTitle, clockPane, clockControls);
        return clockSection;
    }
    
    /**
     * Creates control buttons for the main ClockPane.
     *
     * @return an HBox containing clock control buttons
     */
    private HBox createClockControls() {
        HBox controls = new HBox(10);
        controls.setAlignment(Pos.CENTER);
        
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");
        Button styleButton = new Button("Toggle Style");
        
        // Event handlers
        startButton.setOnAction(_ -> startClock());
        stopButton.setOnAction(_ -> stopClock());
        styleButton.setOnAction(_ -> toggleClockStyle());
        
        // Button state management
        clockPane.runningProperty().addListener((_, __, isRunning) -> {
            updateButtonStates(startButton, stopButton);
        });
        
        controls.getChildren().addAll(startButton, stopButton, styleButton);
        
        // Initial state
        updateButtonStates(startButton, stopButton);
        
        return controls;
    }
    /**
     * Creates dashboard insights section with educational information.
     *
     * @return VBox containing dashboard insights
     */
    private VBox createDashboardInsights() {
        VBox insights = new VBox(15);
        insights.setPadding(new Insets(20));
        insights.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #6c757d; -fx-border-width: 2px; -fx-border-radius: 12px; -fx-background-radius: 12px;");
        
        Label insightsTitle = new Label("📊 Dashboard Insights - Educational Information");
        insightsTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #495057;");
        
        Label insight1 = new Label("• Component reusability enables rapid dashboard development");
        Label insight2 = new Label("• Property binding creates responsive real-time interfaces");
        Label insight3 = new Label("• Timeline animations provide smooth user experiences");
        Label insight4 = new Label("• Encapsulation makes components easy to integrate and maintain");
        
        insights.getChildren().addAll(insightsTitle, insight1, insight2, insight3, insight4);
        return insights;
    }
    
    /**
     * Starts all clock instances in the dashboard.
     */
    private void startAllClocks() {
        if (clockPane != null) {
            clockPane.start();
        }
        if (borderClock != null) {
            borderClock.start();
        }
        if (vboxClock != null) {
            vboxClock.start();
        }
        if (gridClock != null) {
            gridClock.start();
        }
        if (demonstrationClock != null) {
            demonstrationClock.start();
        }
    }
    
    /**
     * Stops all clock instances in the dashboard.
     */
    /**
     * Stops all clock instances in the dashboard.
     */
    private void stopAllClocks() {
        if (clockPane != null) {
            clockPane.stop();
        }
        if (borderClock != null) {
            borderClock.stop();
        }
        if (vboxClock != null) {
            vboxClock.stop();
        }
        if (gridClock != null) {
            gridClock.stop();
        }
        if (demonstrationClock != null) {
            demonstrationClock.stop();
        }
    }
    
    /**
     * Resets all clock instances in the dashboard.
     */
    private void resetAllClocks() {
        // Stop all clocks first
        stopAllClocks();
        
        // Reset any clock states if ClockPane has reset functionality
        // Since ClockPane doesn't have a built-in reset method, 
        // we'll restart them to show a "reset" effect
        try {
            Thread.sleep(500); // Brief pause for visual effect
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
        
        // Restart all clocks
        startAllClocks();
    }
    
    /**
     * Toggles the main clock start/stop state.
     */
    private void toggleMainClock() {
        if (clockPane != null) {
            if (clockPane.isRunning()) {
                clockPane.stop();
            } else {
                clockPane.start();
            }
        }
    }
    
    /**
     * Toggles the clock theme/style.
     */
    private void toggleClockTheme() {
        if (clockPane != null) {
            clockPane.toggleStyle();
        }
    }
    
    private void updateButtonStates(Button startButton, Button stopButton) {
        boolean isRunning = clockPane.isRunning();
        startButton.setDisable(isRunning);
        stopButton.setDisable(!isRunning);
    }
    
    /**
     * Starts the clock.
     */
    private void startClock() {
        if (!clockPane.isRunning()) {
            clockPane.start();
        }
    }
    
    /**
     * Stops the clock.
     */
    private void stopClock() {
        if (clockPane.isRunning()) {
            clockPane.stop();
        }
    }
    
    /**
     * Toggles the clock visual style between light and dark themes.
     */
    private void toggleClockStyle() {
        clockPane.toggleStyle();
    }
    
    /**
     * Creates an information panel explaining the ClockPane component.
     *
     * @return a VBox containing component information
     */
    private VBox createInfoPanel() {
        VBox infoPanel = new VBox(10);
        infoPanel.setPadding(new Insets(20));
        infoPanel.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #dee2e6; -fx-border-width: 1; -fx-background-radius: 8; -fx-border-radius: 8;");
        
        Label infoTitle = new Label("ClockPane Component Features");
        infoTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #495057;");
        
        Label feature1 = new Label("• Reusable analog clock component");
        Label feature2 = new Label("• Observable properties for data binding");
        Label feature3 = new Label("• Timeline-based real-time updates");
        Label feature4 = new Label("• Container-agnostic design");
        Label feature5 = new Label("• Start/stop controls");
        Label feature6 = new Label("• Style switching capabilities");
        
        infoPanel.getChildren().addAll(infoTitle, feature1, feature2, feature3, feature4, feature5, feature6);
        return infoPanel;
    }
}
