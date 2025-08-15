package com.fxministudio.controller;

import com.fxministudio.service.FileService;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class LayoutPlaygroundController {

    private final ObservableList<String> listViewItems;
    private final FileService fileService;
    private ListView<String> listView;

    public LayoutPlaygroundController(ObservableList<String> listViewItems, FileService fileService) {
        this.listViewItems = listViewItems;
        this.fileService = fileService;
    }

    public Tab createTab() {
        Tab tab = new Tab("Layout Playground - Task Manager Demo");
        tab.setClosable(false);

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        BorderPane mainLayout = createMainLayout();
        scrollPane.setContent(mainLayout);

        tab.setContent(scrollPane);
        return tab;
    }

    /**
     * Creates the main BorderPane layout for the Task Manager application.
     * @return a BorderPane configured with top, center, right, and bottom sections.
     */
    private BorderPane createMainLayout() {
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(15));
        borderPane.setStyle("-fx-background-color: #f8f9fa;"); // Default light background

        HBox topToolbar = createApplicationToolbar();
        borderPane.setTop(topToolbar);

        VBox centerContentArea = createMainContentArea();
        borderPane.setCenter(centerContentArea);

        VBox rightPropertiesPanel = createPropertiesPanel();
        borderPane.setRight(rightPropertiesPanel);

        FlowPane bottomStatusBar = createStatusBar();
        borderPane.setBottom(bottomStatusBar);

        return borderPane;
    }

    /**
     * Creates an application toolbar (TOP section) simulating real application toolbars.
     * Demonstrates HBox usage for horizontal tool arrangement.
     * @return HBox representing a realistic application toolbar.
     */
    private HBox createApplicationToolbar() {
        HBox toolbar = new HBox(15);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setPadding(new Insets(10, 15, 15, 15));
        toolbar.getStyleClass().add("toolbar-top"); // Add a CSS class for styling
        
        // App logo/title
        Label appTitle = new Label("📋 Task Manager");
        appTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: white;");
        
        // Toolbar separator
        Label separator = new Label("|");
        separator.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 16px;"); // Adjusted color for visibility
        
        // Add task input (primary action)
        Label addLabel = new Label("New Task:");
        addLabel.setStyle("-fx-text-fill: #e9ecef; -fx-font-weight: bold;");
        
        TextField taskInput = new TextField();
        taskInput.setPromptText("Enter task description...");
        taskInput.setPrefWidth(300);
        taskInput.getStyleClass().add("text-field-toolbar"); // Specific style for toolbar text field
        
        Button addTaskBtn = new Button("➕ Add Task");
        addTaskBtn.getStyleClass().add("button-primary"); // Specific style for primary button
        addTaskBtn.setOnAction(e -> addItemToList(taskInput));
        
        // Quick action buttons (common in toolbars)
        Button refreshBtn = new Button("🔄");
        refreshBtn.getStyleClass().add("button-info"); // Specific style for info button
        refreshBtn.setOnAction(e -> showSimpleAlert("Refresh", "Task list refreshed!"));
        
        // Enter key support for quick task addition
        taskInput.setOnAction(e -> addItemToList(taskInput));
        
        toolbar.getChildren().addAll(appTitle, separator, addLabel, taskInput, addTaskBtn, refreshBtn);
        return toolbar;
    }

    /**
     * Creates the main content area (CENTER) simulating application content display.
     * Demonstrates VBox usage for vertical content stacking.
     * @return VBox representing main application content area.
     */
    private VBox createMainContentArea() {
        VBox contentArea = new VBox(10);
        contentArea.setPadding(new Insets(15, 15, 10, 15));
        contentArea.setAlignment(Pos.TOP_LEFT);
        contentArea.getStyleClass().add("content-area"); // Add a CSS class for styling

        // Content header with statistics
        HBox contentHeader = new HBox(20);
        contentHeader.setAlignment(Pos.CENTER_LEFT);
        
        Label contentTitle = new Label("📋 Active Tasks");
        contentTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; -fx-text-fill: #495057;"); // Default color, CSS will override
        
        Label taskCount = new Label();
        taskCount.textProperty().bind(
            javafx.beans.binding.Bindings.format("Total: %d tasks", 
            javafx.beans.binding.Bindings.size(listViewItems))
        );
        taskCount.setStyle("-fx-text-fill: #6c757d; -fx-font-style: italic;"); // Default color, CSS will override
        
        contentHeader.getChildren().addAll(contentTitle, taskCount);
        
        // Main task list (this is the primary content)
        listView = new ListView<>(listViewItems);
        listView.setPrefHeight(250);
        listView.getStyleClass().add("task-list-view"); // Add a CSS class for styling
        
        // List placeholder when empty
        Label placeholderLabel = new Label("No tasks yet. Add some tasks using the toolbar above!");
        placeholderLabel.setStyle("-fx-text-fill: #6c757d; -fx-font-style: italic; -fx-padding: 20px;");
        listView.setPlaceholder(placeholderLabel);
        
        contentArea.getChildren().addAll(contentHeader, listView);
        return contentArea;
    }

    /**
     * Creates properties panel (RIGHT section) simulating application side panels.
     * Demonstrates VBox usage for vertical control stacking.
     * @return VBox representing application properties/settings panel.
     */
    private VBox createPropertiesPanel() {
        VBox propertiesPanel = new VBox(15);
        propertiesPanel.setPadding(new Insets(15, 15, 10, 10));
        propertiesPanel.setMinWidth(220);
        propertiesPanel.setMaxWidth(220);
        propertiesPanel.getStyleClass().add("properties-panel"); // Add a CSS class for styling
        
        // Panel header
        Label panelTitle = new Label("⚙️ Task Properties");
        panelTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: #495057;"); // Default color, CSS will override
        
        // Theme selection (affects panel appearance)
        VBox themeSection = new VBox(8);
        Label themeLabel = new Label("Panel Theme:");
        themeLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        
        ComboBox<String> themeComboBox = new ComboBox<>();
        themeComboBox.getItems().addAll("Professional", "Dark Mode", "Ocean Blue", "Forest Green");
        themeComboBox.setValue("Professional");
        themeComboBox.setMaxWidth(Double.MAX_VALUE);
        // Apply theme to the propertiesPanel itself, not recursively to children
        themeComboBox.setOnAction(e -> applyThemeToPropertiesPanel(themeComboBox.getValue(), propertiesPanel));
        
        themeSection.getChildren().addAll(themeLabel, themeComboBox);
        
        // Task display options
        VBox displaySection = new VBox(8);
        Label displayLabel = new Label("Display Options:");
        displayLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        
        CheckBox wrapTextBox = new CheckBox("Enable text wrapping");
        wrapTextBox.setOnAction(e -> toggleTextWrapping(wrapTextBox.isSelected()));
        
        CheckBox showNumbersBox = new CheckBox("Show task numbers");
        showNumbersBox.setSelected(true);
        showNumbersBox.setOnAction(e -> toggleTaskNumbering(showNumbersBox.isSelected()));
        
        displaySection.getChildren().addAll(displayLabel, wrapTextBox, showNumbersBox);
        
        // Quick action form (GridPane demonstration)
        VBox quickActionsSection = createQuickActionsForm();
        
        // Task management actions
        VBox actionsSection = new VBox(8);
        Label actionsLabel = new Label("Task Actions:");
        actionsLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        
        Button completeBtn = new Button("✓ Complete Selected");
        completeBtn.getStyleClass().add("button-success"); // Specific style for success button
        completeBtn.setMaxWidth(Double.MAX_VALUE);
        completeBtn.setOnAction(e -> markTaskComplete());
        
        Button removeBtn = new Button("🗑️ Remove Selected");
        removeBtn.getStyleClass().add("button-danger"); // Specific style for danger button
        removeBtn.setMaxWidth(Double.MAX_VALUE);
        removeBtn.setOnAction(e -> removeSelectedItem());
        
        Button clearAllBtn = new Button("🗑️ Clear All Tasks");
        clearAllBtn.getStyleClass().add("button-secondary"); // Specific style for secondary button
        clearAllBtn.setMaxWidth(Double.MAX_VALUE);
        clearAllBtn.setOnAction(e -> clearAllItems());
        
        actionsSection.getChildren().addAll(actionsLabel, completeBtn, removeBtn, clearAllBtn);
        
        propertiesPanel.getChildren().addAll(panelTitle, themeSection, displaySection, 
                                           quickActionsSection, actionsSection);
        return propertiesPanel;
    }

    /**
     * Creates status bar (BOTTOM section) simulating application status bars.
     * Demonstrates FlowPane usage for flexible button arrangement.
     * @return FlowPane representing application status bar.
     */
    private FlowPane createStatusBar() {
        FlowPane statusBar = new FlowPane();
        statusBar.setHgap(10);
        statusBar.setVgap(8);
        statusBar.setPadding(new Insets(15, 15, 10, 15));
        statusBar.setAlignment(Pos.CENTER_LEFT);
        statusBar.getStyleClass().add("status-bar"); // Add a CSS class for styling
        
        // Status info
        Label statusInfo = new Label("📊 Status:");
        statusInfo.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: #495057;"); // Default color, CSS will override
        
        // Layout demonstration buttons (showing what each layout achieves)
        Button borderPaneInfo = new Button("BorderPane: App Layout");
        borderPaneInfo.getStyleClass().add("button-info-small");
        borderPaneInfo.setOnAction(e -> showLayoutPurpose("BorderPane", 
            """
            ✅ Purpose: Main Application Layout Structure
            
            🏗️ Architecture Decision:
            This layout simulates a real Task Management Application to demonstrate 
            how BorderPane creates professional application structures.
            
            🔹 TOP (Toolbar): App branding + primary actions (like VS Code menu bar)
            🔹 CENTER (Content): Main task list display (like email message list)  
            🔹 RIGHT (Properties): Settings panel with controls (like IDE sidebar)
            🔹 BOTTOM (Status): Layout info and actions (like file manager status)
            
            🌟 Real-world examples:
            • VS Code: menu bar, editor pane, explorer sidebar, status bar
            • Gmail: toolbar, email list, settings panel, footer
            • File Manager: toolbar, file list, properties panel, status
            • Photoshop: menu, canvas, tools panel, layers panel
            
            📊 Why this structure?
            Users expect applications to follow this familiar 5-region layout pattern.
            It provides logical separation of concerns and intuitive navigation.
            """
        ));
        
        Button vboxInfo = new Button("VBox: Vertical Stacking");
        vboxInfo.getStyleClass().add("button-info-small");
        vboxInfo.setOnAction(e -> showLayoutPurpose("VBox", 
            """
            ✅ Purpose: Vertical Content Organization
            
            🎯 Design Rationale:
            VBox stacks components vertically to create logical content flow
            from top to bottom, following natural reading patterns.
            
             Task Manager Usage:
            🔹 Content Area: Header with statistics → Main task list
            🔹 Properties Panel: Title → Theme settings → Display options → Form → Actions
            🔹 Form Section: Label → Input fields → Submit button
            
            🌟 Real-world examples:
            • Settings pages with grouped options (iOS Settings)
            • Forms with sequential input fields (registration forms)
            • Navigation menus with stacked items (mobile apps)
            • Chat applications with message bubbles
            
            📊 Why vertical stacking?
            Humans read top-to-bottom, so VBox follows natural information hierarchy.
            Perfect for forms, lists, and sequential workflows.
            """
        ));
        
        Button hboxInfo = new Button("HBox: Horizontal Tools");
        hboxInfo.getStyleClass().add("button-info-small");
        hboxInfo.setOnAction(e -> showLayoutPurpose("HBox", 
            """
            ✅ Purpose: Horizontal Tool and Action Arrangement
            
            ⚡ Design Philosophy:
            HBox arranges related tools and actions side-by-side for
            quick access and efficient screen space utilization.
            
            🛠️ Toolbar Components:
            🔹 App Identity: Logo/title for branding (left-aligned)
            🔹 Primary Action: Task input field (center focus)
            🔹 Action Buttons: Add task, refresh (right-aligned)
            🔹 Visual Separator: Divider for logical grouping
            
            🌟 Real-world examples:
            • Browser toolbar: back/forward, address bar, bookmarks
            • Media player: play, pause, skip, volume controls
            • Word processor: file, edit, view menus in a row
            • Mobile app headers: back button, title, settings icon
            
            📊 Why horizontal layout?
            Related actions belong together for muscle memory and efficiency.
            Horizontal space is precious - HBox maximizes tool accessibility.
            """
        ));
        
        Button gridInfo = new Button("GridPane: Form Layout");
        gridInfo.getStyleClass().add("button-info-small");
        gridInfo.setOnAction(e -> showLayoutPurpose("GridPane", 
            """
            ✅ Purpose: Structured Data Entry Form Layout
            
             Form Design Logic:
            GridPane creates aligned, professional forms by organizing
            labels and inputs in a predictable row/column structure.
            
            🎯 Quick Add Form Structure:
            🔹 Row 0: Priority Label → Priority ComboBox
            🔹 Row 1: Category Label → Category ComboBox  
            🔹 Row 2: Submit Button (spans 2 columns for emphasis)
            
            ✨ Design Benefits:
            • Labels and inputs perfectly aligned (professional appearance)
            • Consistent spacing and proportions (visual harmony)
            • Easy to scan and fill out (user experience)
            • Scalable for complex forms (maintainability)
            
            🌟 Real-world examples:
            • User registration forms (name, email, password fields)
            • Settings dialogs with key-value pairs
            • Contact forms with structured input fields
            • Data entry screens in business applications
            
            📊 Why GridPane for forms?
            Forms need visual structure - GridPane provides professional
            alignment that users expect from quality applications.
            """
        ));
        
        Button flowInfo = new Button("FlowPane: Auto-Wrap");
        flowInfo.getStyleClass().add("button-info-small");
        flowInfo.setOnAction(e -> showLayoutPurpose("FlowPane", 
            """
            ✅ Purpose: Responsive Content That Adapts to Screen Size
            
            🎨 Responsive Design Goal:
            FlowPane automatically wraps content to new lines when
            horizontal space runs out - perfect for varying screen sizes.
            
             Status Bar Button Behavior:
            🔹 Wide Screen: All buttons display in single horizontal row
            🔹 Medium Screen: Buttons wrap to 2-3 rows as needed
            🔹 Narrow Screen: Buttons stack vertically for mobile viewing
            🔹 Automatic: No code changes needed for different sizes!
            
            ⚡ Try This:
            Resize this window horizontally and watch these status bar
            buttons automatically rearrange themselves!
            
            🌟 Real-world examples:
            • Tag clouds that adjust to container width
            • Toolbar buttons that wrap on small screens  
            • Photo galleries with responsive thumbnails
            • Chip/badge collections in mobile apps
            
            📊 Why FlowPane for responsive design?
            Modern apps must work on phones, tablets, and desktops.
            FlowPane provides automatic responsive behavior without media queries.
            """
        ));
        
        statusBar.getChildren().addAll(statusInfo, borderPaneInfo, vboxInfo, hboxInfo, gridInfo, flowInfo);
        return statusBar;
    }

    /**
     * Creates a GridPane form for quick task creation (demonstrates GridPane layout).
     * @return VBox containing the GridPane form.
     */
    private VBox createQuickActionsForm() {
        VBox formSection = new VBox(8);
        
        Label formLabel = new Label("Quick Add Form:");
        formLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");
        
        javafx.scene.layout.GridPane gridPane = new javafx.scene.layout.GridPane();
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setPadding(new Insets(8));
        gridPane.getStyleClass().add("grid-form-panel"); // Add a CSS class for styling
        
        // Create 2x2 form for task priority and category
        Label priorityLabel = new Label("Priority:");
        priorityLabel.setStyle("-fx-font-size: 10px;");
        ComboBox<String> priorityField = new ComboBox<>();
        priorityField.getItems().addAll("High", "Medium", "Low");
        priorityField.setValue("Medium");
        priorityField.setPrefWidth(100);
        priorityField.setStyle("-fx-font-size: 10px;"); // Inline style for font size
        
        Label categoryLabel = new Label("Category:");
        categoryLabel.setStyle("-fx-font-size: 10px;");
        ComboBox<String> categoryField = new ComboBox<>();
        categoryField.getItems().addAll("Work", "Personal", "Study", "Other");
        categoryField.setValue("Work");
        categoryField.setPrefWidth(100);
        categoryField.setStyle("-fx-font-size: 10px;"); // Inline style for font size
        
        Button quickAddButton = new Button("Quick Add");
        quickAddButton.getStyleClass().add("button-primary-small"); // Specific style for small primary button
        quickAddButton.setOnAction(e -> {
            String priority = priorityField.getValue();
            String category = categoryField.getValue();
            String taskText = String.format("[%s] %s Task", priority.toUpperCase(), category);
            listViewItems.add(taskText);
            fileService.saveItems(listViewItems);
            showSimpleAlert("Quick Add", "Added " + priority + " priority " + category + " task!");
        });
        
        // Add to GridPane (2x2 layout)
        gridPane.add(priorityLabel, 0, 0);
        gridPane.add(priorityField, 1, 0);
        gridPane.add(categoryLabel, 0, 1);
        gridPane.add(categoryField, 1, 1);
        gridPane.add(quickAddButton, 0, 2, 2, 1); // Span 2 columns
        
        formSection.getChildren().addAll(formLabel, gridPane);
        return formSection;
    }

    /**
     * Toggles task numbering display feature in the ListView.
     * @param enableNumbering true to show task numbers, false to hide.
     */
    private void toggleTaskNumbering(boolean enableNumbering) {
        if (enableNumbering) {
            listView.setCellFactory(listView -> new javafx.scene.control.ListCell<String>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        int index = getIndex() + 1;
                        setText(index + ". " + item);
                    }
                }
            });
            showSimpleAlert("Task Numbering", "Task numbering enabled - tasks now show their position in the list.");
        } else {
            listView.setCellFactory(null); // Reset to default cell factory
            showSimpleAlert("Task Numbering", "Task numbering disabled - showing plain task text.");
        }
    }

    /**
     * Marks selected task as complete by adding a checkmark.
     */
    private void markTaskComplete() {
        String selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showValidationAlert("No Selection", "Please select a task to mark as complete.");
            return;
        }
        
        if (selected.startsWith("✓")) {
            showValidationAlert("Already Complete", "This task is already marked as complete.");
            return;
        }
        
        int index = listViewItems.indexOf(selected);
        listViewItems.set(index, "✓ " + selected);
        fileService.saveItems(listViewItems);
        showSimpleAlert("Task Complete", "Task marked as completed!");
    }

    /**
     * Shows detailed information about layout purposes and real-world usage.
     * @param layoutType The type of layout being explained.
     * @param explanation Detailed explanation of the layout's purpose.
     */
    private void showLayoutPurpose(String layoutType, String explanation) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Layout Purpose: " + layoutType);
        alert.setHeaderText(layoutType + " - Real-World Application Layout");
        alert.setContentText(explanation);
        
        // Make the dialog larger to show all content
        alert.getDialogPane().setPrefWidth(600);
        alert.getDialogPane().setPrefHeight(400);
        
        alert.showAndWait();
    }
    
    /**
     * Applies a theme to the specific VBox properties panel by changing its background and border.
     * This method now relies on CSS classes for child component styling.
     * @param theme The selected theme name.
     * @param targetVBox The VBox to apply the theme to.
     */
    private void applyThemeToPropertiesPanel(String theme, VBox targetVBox) {
        String backgroundColor;
        String borderColor;
        
        // Remove existing theme classes
        targetVBox.getStyleClass().removeAll("theme-professional", "theme-dark-mode", "theme-ocean-blue", "theme-forest-green");

        switch (theme) {
            case "Professional" -> {
                backgroundColor = "white";
                borderColor = "#dee2e6";
                targetVBox.getStyleClass().add("theme-professional");
            }
            case "Dark Mode" -> {
                backgroundColor = "#2b2d31"; // Slightly lighter dark for panel
                borderColor = "#4f545c";
                targetVBox.getStyleClass().add("theme-dark-mode");
            }
            case "Ocean Blue" -> {
                backgroundColor = "#e3f2fd";
                borderColor = "#1976d2";
                targetVBox.getStyleClass().add("theme-ocean-blue");
            }
            case "Forest Green" -> {
                backgroundColor = "#e8f5e8";
                borderColor = "#4caf50";
                targetVBox.getStyleClass().add("theme-forest-green");
            }
            default -> { // Fallback to Professional
                backgroundColor = "white";
                borderColor = "#dee2e6";
                targetVBox.getStyleClass().add("theme-professional");
            }
        }
        
        // Apply the theme colors to the main VBox using setStyle for direct background/border
        targetVBox.setStyle(String.format(
            "-fx-background-color: %s; -fx-border-color: %s; -fx-border-width: 0 0 0 2; -fx-border-radius: 0 0 0 8px;",
            backgroundColor, borderColor
        ));
        
        showSimpleAlert("Panel Theme Applied", 
            String.format("Applied '%s' theme to the properties panel!\n\nColors updated:\n• Background: %s\n• Border: %s", 
            theme, backgroundColor, borderColor));
    }
    
    /**
     * Clears all items from the ListView.
     */
    private void clearAllItems() {
        if (listViewItems.isEmpty()) {
            showSimpleAlert("List Empty", "There are no items to clear.");
            return;
        }
        
        listViewItems.clear();
        fileService.saveItems(listViewItems);
        showSimpleAlert("List Cleared", "All items have been removed from the list.");
    }
    
    /**
     * Shows a simple informational alert.
     * @param title The alert title.
     * @param message The alert message.
     */
    private void showSimpleAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Toggles text wrapping feature in the ListView.
     * @param enableWrapping true to enable wrapping, false to disable.
     */
    private void toggleTextWrapping(boolean enableWrapping) {
        if (enableWrapping) {
            listView.setCellFactory(listViewParam -> {
                return new javafx.scene.control.ListCell<String>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item);
                            setWrapText(true);
                            setPrefWidth(0); // Allow cell to resize
                        }
                    }
                };
            });
            showInfoAlert("Text Wrapping", "Text wrapping enabled for ListView items.");
        } else {
            listView.setCellFactory(null); // Reset to default cell factory
            showInfoAlert("Text Wrapping", "Text wrapping disabled for ListView items.");
        }
    }
    
    /**
     * Adds an item to the ListView with validation.
     * @param inputField The text field containing the item to add.
     */
    private void addItemToList(TextField inputField) {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            showValidationAlert("Input Required", "Please enter some text before adding to the list.");
            return;
        }
        
        if (listViewItems.contains(text)) {
            showValidationAlert("Duplicate Item", "This item already exists in the list.");
            return;
        }
        
        listViewItems.add(text);
        inputField.clear();
        fileService.saveItems(listViewItems);
    }
    
    /**
     * Removes the selected item from the ListView.
     */
    private void removeSelectedItem() {
        String selected = listView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showValidationAlert("No Selection", "Please select an item to remove.");
            return;
        }
        
        listViewItems.remove(selected);
        fileService.saveItems(listViewItems);
        showSimpleAlert("Item Removed", "Selected item has been removed.");
    }
    
    /**
     * Shows a validation alert with error styling.
     * @param title The alert title.
     * @param message The validation message.
     */
    private void showValidationAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText("Validation Error");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Shows an informational alert dialog.
     * @param title The title of the dialog.
     * @param message The message to display.
     */
    private void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
