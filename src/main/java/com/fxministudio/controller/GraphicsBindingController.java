package com.fxministudio.controller;

import java.io.File;
import java.io.InputStream;

import javafx.animation.ScaleTransition;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Slider;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.util.Duration;

public class GraphicsBindingController {
    
    private Shape currentShape;
    private Circle animatedCircle;
    private Rectangle animatedRectangle;
    private Polygon animatedPolygon;
    private Pane graphicsPane;
    
    private ComboBox<String> shapeSelector;
    private Slider radiusSlider;
    private Slider rotationSlider;
    private TextField bindingTextField;
    private Label bindingLabel;
    private ColorPicker colorPicker;
    
    private ImageView imageView;
    private Slider imageWidthSlider;
    private ComboBox<String> fontSelector;
    private Label customFontLabel;
    
    /**
     * Creates and returns the Graphics & Binding tab simulating a Digital Design Tool.
     * 
     * This tab demonstrates real-world design application concepts:
     * - Canvas area with shape manipulation (like Illustrator artboard)
     * - Property panels with real-time binding (like Figma properties panel)
     * - Tool palettes and controls (like Photoshop toolbox)
     * - Asset management (images/fonts like design software libraries)
     * 
     * Educational Goals:
     * Students learn how professional design tools implement:
     * - Unidirectional binding: Tool → Object properties
     * - Bidirectional binding: Property panel ↔ Object state
     * - Real-time updates and visual feedback
     * - Animation and transformation controls
     * - Asset loading and management systems
     *
     * @return a fully configured Tab simulating professional design software
     */
    public Tab createTab() {
        Tab tab = new Tab("Graphics & Binding - Digital Design Tool");
        tab.setClosable(false);
        
        // Main scrollable container for responsiveness
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        
        VBox mainContent = createMainContent();
        scrollPane.setContent(mainContent);
        
        tab.setContent(scrollPane);
        return tab;
    }
    
    /**
     * Creates the main content area simulating a Digital Design Tool interface.
     * Layout follows professional design software patterns:
     * - Tool selection header (like Illustrator tool palette)
     * - Canvas area for design work (like Figma artboard)
     * - Property panels for object manipulation (like Photoshop properties)
     * - Animation timeline controls (like After Effects)
     * - Asset library for images and fonts (like design software assets)
     *
     * @return a VBox containing all design tool components
     */
    private VBox createMainContent() {
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20));
        mainContent.setAlignment(Pos.TOP_CENTER);
        
        // Design tool header
        Label titleLabel = new Label("🎨 Digital Design Tool - Shape Editor");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        // Tool palette (shape selection)
        VBox toolPalette = createDesignToolPalette();
        
        // Canvas area for design work
        graphicsPane = createDesignCanvas();
        
        // Properties panel for object manipulation
        VBox propertiesPanel = createObjectPropertiesPanel();
        
        // Animation timeline controls
        VBox animationTimeline = createAnimationControls();
        
        // Asset library (images & fonts)
        VBox assetLibrary = createAssetLibrary();
        
        // Design principles information
        VBox designInfo = createDesignPrinciplesInfo();
        
        mainContent.getChildren().addAll(titleLabel, toolPalette, graphicsPane, 
                                       propertiesPanel, animationTimeline, 
                                       assetLibrary, designInfo);
        return mainContent;
    }
    
    /**
     * Creates the design tool palette (shape selection) simulating professional design software.
     * Like the shape tools in Illustrator or Figma's shape picker.
     *
     * @return VBox containing shape selection tools
     */
    private VBox createDesignToolPalette() {
        VBox toolPalette = new VBox(10);
        toolPalette.setPadding(new Insets(15));
        toolPalette.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #dee2e6; -fx-border-radius: 8px;");
        
        Label paletteTitle = new Label("🔧 Shape Tools (like Illustrator/Figma)");
        paletteTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        HBox shapeTools = new HBox(10);
        shapeTools.setAlignment(Pos.CENTER_LEFT);
        
        Label toolLabel = new Label("Select Shape Tool:");
        shapeSelector = new ComboBox<>();
        shapeSelector.getItems().addAll("Circle Tool", "Rectangle Tool", "Triangle Tool");
        shapeSelector.setValue("Circle Tool");
        shapeSelector.setOnAction(e -> switchDesignTool(shapeSelector.getValue()));
        
        Label purposeLabel = new Label("Purpose: Shape selection like professional design tools");
        purposeLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #6c757d; -fx-font-size: 12px;");
        
        shapeTools.getChildren().addAll(toolLabel, shapeSelector);
        toolPalette.getChildren().addAll(paletteTitle, shapeTools, purposeLabel);
        
        return toolPalette;
    }
    
    /**
     * Creates the design canvas area simulating an artboard in design software.
     * Like the canvas in Figma, Illustrator, or Sketch.
     *
     * @return Pane representing the design canvas/artboard
     */
    private Pane createDesignCanvas() {
        graphicsPane = new Pane();
        graphicsPane.setPrefSize(400, 300);
        graphicsPane.setMinSize(300, 200);
        graphicsPane.setStyle("-fx-background-color: white; -fx-border-color: #007bff; -fx-border-width: 2px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        
        // Add canvas label
        Label canvasLabel = new Label("🎨 Design Canvas (Artboard)");
        canvasLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #007bff; -fx-font-weight: bold;");
        canvasLabel.setLayoutX(10);
        canvasLabel.setLayoutY(5);
        graphicsPane.getChildren().add(canvasLabel);
        
        // Create all shapes but start with circle
        createAllDesignObjects();
        switchDesignTool("Circle Tool"); // Set initial tool
        
        return graphicsPane;
    }
    
    /**
     * Creates all available design objects and initializes their properties.
     * Like objects in a design software's object library.
     */
    private void createAllDesignObjects() {
        // Create circle design object
        animatedCircle = new Circle();
        animatedCircle.setFill(Color.DODGERBLUE);
        animatedCircle.setStroke(Color.DARKBLUE);
        animatedCircle.setStrokeWidth(2);
        animatedCircle.centerXProperty().bind(graphicsPane.widthProperty().divide(2));
        animatedCircle.centerYProperty().bind(graphicsPane.heightProperty().divide(2));
        
        // Create rectangle design object
        animatedRectangle = new Rectangle();
        animatedRectangle.setFill(Color.LIMEGREEN);
        animatedRectangle.setStroke(Color.DARKGREEN);
        animatedRectangle.setStrokeWidth(2);
        animatedRectangle.setWidth(100);
        animatedRectangle.setHeight(80);
        // Center the rectangle
        animatedRectangle.xProperty().bind(graphicsPane.widthProperty().divide(2).subtract(animatedRectangle.widthProperty().divide(2)));
        animatedRectangle.yProperty().bind(graphicsPane.heightProperty().divide(2).subtract(animatedRectangle.heightProperty().divide(2)));
        
        // Create triangle design object
        animatedPolygon = new Polygon();
        animatedPolygon.setFill(Color.ORANGE);
        animatedPolygon.setStroke(Color.DARKORANGE);
        animatedPolygon.setStrokeWidth(2);
        // Triangle points (relative to center)
        animatedPolygon.getPoints().addAll(new Double[]{
            0.0, -50.0,    // Top point
            -43.3, 25.0,   // Bottom left
            43.3, 25.0     // Bottom right
        });
        // Center the triangle
        animatedPolygon.layoutXProperty().bind(graphicsPane.widthProperty().divide(2));
        animatedPolygon.layoutYProperty().bind(graphicsPane.heightProperty().divide(2));
    }
    
    /**
     * Switches the current design tool based on user selection.
     * Like switching between different tools in design software.
     *
     * @param toolName the name of the design tool to activate
     */
    private void switchDesignTool(String toolName) {
        // Clear current shape
        graphicsPane.getChildren().removeIf(node -> node instanceof Shape);
        
        // Set current shape and add to canvas
        switch (toolName) {
            case "Circle Tool" -> {
                currentShape = animatedCircle;
                graphicsPane.getChildren().add(animatedCircle);
            }
            case "Rectangle Tool" -> {
                currentShape = animatedRectangle;
                graphicsPane.getChildren().add(animatedRectangle);
            }
            case "Triangle Tool" -> {
                currentShape = animatedPolygon;
                graphicsPane.getChildren().add(animatedPolygon);
            }
        }
        
        // Update property bindings for current shape
        if (rotationSlider != null) {
            currentShape.rotateProperty().bind(rotationSlider.valueProperty());
        }
        
        // Update size/radius binding for the new shape
        updateRadiusBinding();
        
        // Update color
        if (colorPicker != null) {
            currentShape.setFill(colorPicker.getValue());
        }
    }
    
    /**
     * Creates the object properties panel simulating design software property panels.
     * Like the properties panel in Figma, Illustrator, or Photoshop.
     *
     * @return VBox containing object property controls
     */
    private VBox createObjectPropertiesPanel() {
        VBox propertiesPanel = new VBox(15);
        propertiesPanel.setPadding(new Insets(15));
        propertiesPanel.setStyle("-fx-background-color: #e8f4fd; -fx-background-radius: 8px;");
        
        Label propertiesTitle = new Label("🎛️ Object Properties Panel (like Figma/Photoshop)");
        propertiesTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Size/radius property (unidirectional binding)
        VBox sizeProperty = createSizeProperty();
        
        // Text binding property (bidirectional binding)
        VBox textProperty = createTextProperty();
        
        // Rotation property
        VBox rotationProperty = createRotationProperty();
        
        // Color property
        VBox colorProperty = createColorProperty();
        
        propertiesPanel.getChildren().addAll(propertiesTitle, sizeProperty, textProperty, 
                                           rotationProperty, colorProperty);
        return propertiesPanel;
    }
    
    /**
     * Creates the size/radius property control section.
     *
     * @return VBox containing size property controls
     */
    private VBox createSizeProperty() {
        VBox sizeBox = new VBox(5);
        
        Label sizeTitle = new Label("Size/Radius Control:");
        sizeTitle.setStyle("-fx-font-weight: bold;");
        
        HBox sizeControls = new HBox(10);
        sizeControls.setAlignment(Pos.CENTER_LEFT);
        
        Label sliderLabel = new Label("Size:");
        radiusSlider = new Slider(10, 100, 50);
        radiusSlider.setShowTickLabels(true);
        radiusSlider.setShowTickMarks(true);
        radiusSlider.setMajorTickUnit(20);
        
        Label valueLabel = new Label();
        valueLabel.textProperty().bind(
            Bindings.format("%.0f px", radiusSlider.valueProperty())
        );
        
        // Bind current shape size to slider
        updateRadiusBinding();
        
        sizeControls.getChildren().addAll(sliderLabel, radiusSlider, valueLabel);
        sizeBox.getChildren().addAll(sizeTitle, sizeControls);
        
        return sizeBox;
    }
    
    /**
     * Creates the text property control section for bidirectional binding.
     *
     * @return VBox containing text property controls
     */
    private VBox createTextProperty() {
        VBox textBox = new VBox(5);
        
        Label textTitle = new Label("Text Synchronization (Bidirectional):");
        textTitle.setStyle("-fx-font-weight: bold;");
        
        HBox textControls = new HBox(10);
        textControls.setAlignment(Pos.CENTER_LEFT);
        
        Label textFieldLabel = new Label("Text Field:");
        bindingTextField = new TextField("Edit me!");
        bindingTextField.setPrefWidth(150);
        
        Label arrowLabel = new Label("↔");
        arrowLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        Label labelLabel = new Label("Label:");
        bindingLabel = new Label();
        bindingLabel.setStyle("-fx-border-color: #ccc; -fx-border-radius: 3px; -fx-padding: 5px; -fx-background-color: #fff;");
        bindingLabel.setMinWidth(150);
        
        // Bidirectional binding between TextField and Label
        bindingTextField.textProperty().bindBidirectional(bindingLabel.textProperty());
        
        textControls.getChildren().addAll(textFieldLabel, bindingTextField, arrowLabel, labelLabel, bindingLabel);
        textBox.getChildren().addAll(textTitle, textControls);
        
        return textBox;
    }
    
    /**
     * Creates the rotation property control section.
     *
     * @return VBox containing rotation property controls
     */
    private VBox createRotationProperty() {
        VBox rotationBox = new VBox(5);
        
        Label rotationTitle = new Label("Rotation Control:");
        rotationTitle.setStyle("-fx-font-weight: bold;");
        
        HBox rotationControls = new HBox(10);
        rotationControls.setAlignment(Pos.CENTER_LEFT);
        
        Label rotationLabel = new Label("Rotation:");
        rotationSlider = new Slider(0, 360, 0);
        rotationSlider.setShowTickLabels(true);
        rotationSlider.setShowTickMarks(true);
        rotationSlider.setMajorTickUnit(90);
        
        Label rotationValueLabel = new Label();
        rotationValueLabel.textProperty().bind(
            Bindings.format("%.0f°", rotationSlider.valueProperty())
        );
        
        // Bind shape rotation to slider
        if (currentShape != null) {
            currentShape.rotateProperty().bind(rotationSlider.valueProperty());
        }
        
        rotationControls.getChildren().addAll(rotationLabel, rotationSlider, rotationValueLabel);
        rotationBox.getChildren().addAll(rotationTitle, rotationControls);
        
        return rotationBox;
    }
    
    /**
     * Creates the color property control section.
     *
     * @return VBox containing color property controls
     */
    private VBox createColorProperty() {
        VBox colorBox = new VBox(5);
        
        Label colorTitle = new Label("Color Control:");
        colorTitle.setStyle("-fx-font-weight: bold;");
        
        HBox colorControls = new HBox(10);
        colorControls.setAlignment(Pos.CENTER_LEFT);
        
        Label colorLabel = new Label("Shape Color:");
        colorPicker = new ColorPicker(Color.DODGERBLUE);
        
        // Bind shape color to color picker
        colorPicker.valueProperty().addListener((obs, oldColor, newColor) -> {
            if (currentShape != null) {
                currentShape.setFill(newColor);
            }
        });
        
        colorControls.getChildren().addAll(colorLabel, colorPicker);
        colorBox.getChildren().addAll(colorTitle, colorControls);
        
        return colorBox;
    }

    /**
     * Updates the radius/size binding based on the current shape type.
     */
    private void updateRadiusBinding() {
        if (radiusSlider == null || currentShape == null) return;
        
        // Clear any existing listeners to prevent multiple bindings
        radiusSlider.valueProperty().removeListener(this::onRadiusChange);
        
        switch (currentShape) {
            case Circle circle -> {
                // Direct binding for circle radius
                circle.radiusProperty().bind(radiusSlider.valueProperty());
            }
            case Rectangle rect -> {
                // Direct binding for rectangle dimensions
                rect.widthProperty().bind(radiusSlider.valueProperty().multiply(2));
                rect.heightProperty().bind(radiusSlider.valueProperty().multiply(1.6));
            }
            case Polygon triangle -> {
                // For triangle, we need to use a listener to update points
                radiusSlider.valueProperty().addListener(this::onRadiusChange);
                // Initial triangle size
                updateTriangleSize(radiusSlider.getValue());
            }
            default -> { /* No binding for other shapes */ }
        }
    }
    
    /**
     * Listener for radius changes to update triangle size.
     */
    private void onRadiusChange(javafx.beans.value.ObservableValue<? extends Number> obs, 
                               Number oldVal, Number newVal) {
        if (currentShape instanceof Polygon) {
            updateTriangleSize(newVal.doubleValue());
        }
    }
    
    /**
     * Updates triangle points based on the given size value.
     */
    private void updateTriangleSize(double size) {
        if (currentShape instanceof Polygon triangle) {
            double scale = size / 50.0; // Base scale factor
            triangle.getPoints().clear();
            triangle.getPoints().addAll(new Double[]{
                0.0, -50.0 * scale,           // Top point
                -43.3 * scale, 25.0 * scale,  // Bottom left
                43.3 * scale, 25.0 * scale    // Bottom right
            });
        }
    }
    
    /**
     * Creates the asset library section for images and fonts.
     * Simulates design software asset management like Creative Cloud libraries.
     *
     * @return VBox containing asset library controls
     */
    private VBox createAssetLibrary() {
        VBox assetLibrary = new VBox(15);
        assetLibrary.setPadding(new Insets(15));
        assetLibrary.setStyle("-fx-background-color: #e2d9f3; -fx-background-radius: 8px;");
        
        Label assetTitle = new Label("📁 Asset Library (like Creative Cloud/Figma Assets)");
        assetTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Image loading section
        VBox imageSection = createImageSection();
        
        // Font selection section
        VBox fontSection = createFontSection();
        
        assetLibrary.getChildren().addAll(assetTitle, imageSection, fontSection);
        return assetLibrary;
    }

    /**
     * Creates binding controls demonstrating unidirectional and bidirectional binding.
     *
     * @return a VBox containing binding demonstration controls
     */
    private VBox createBindingControls() {
        VBox bindingBox = new VBox(15);
        bindingBox.setPadding(new Insets(15));
        bindingBox.setStyle("-fx-background-color: #e8f4fd; -fx-background-radius: 8px;");
        
        Label bindingTitle = new Label("Property Binding Demonstrations");
        bindingTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Unidirectional binding: Circle radius ← Slider value
        VBox unidirectionalDemo = createUnidirectionalBindingDemo();
        
        // Bidirectional binding: TextField ↔ Label
        VBox bidirectionalDemo = createBidirectionalBindingDemo();
        
        // Rotation binding
        VBox rotationDemo = createRotationBindingDemo();
        
        // Color binding
        VBox colorDemo = createColorBindingDemo();
        
        bindingBox.getChildren().addAll(bindingTitle, unidirectionalDemo, bidirectionalDemo, rotationDemo, colorDemo);
        return bindingBox;
    }
    
    /**
     * Creates a unidirectional binding demonstration with radius control.
     *
     * @return a VBox containing radius binding controls
     */
    private VBox createUnidirectionalBindingDemo() {
        VBox demo = new VBox(5);
        
        Label radiusLabel = new Label("Unidirectional Binding - Circle Radius:");
        radiusLabel.setStyle("-fx-font-weight: bold;");
        
        HBox radiusControls = new HBox(10);
        radiusControls.setAlignment(Pos.CENTER_LEFT);
        
        Label sliderLabel = new Label("Radius:");
        radiusSlider = new Slider(10, 100, 50);
        radiusSlider.setShowTickLabels(true);
        radiusSlider.setShowTickMarks(true);
        radiusSlider.setMajorTickUnit(20);
        
        Label valueLabel = new Label();
        valueLabel.textProperty().bind(
            Bindings.format("%.0f px", radiusSlider.valueProperty())
        );
        
        // Bind circle radius to slider (unidirectional)
        updateRadiusBinding();
        
        radiusControls.getChildren().addAll(sliderLabel, radiusSlider, valueLabel);
        demo.getChildren().addAll(radiusLabel, radiusControls);
        
        return demo;
    }
    
    /**
     * Creates a bidirectional binding demonstration with text synchronization.
     *
     * @return a VBox containing bidirectional binding controls
     */
    private VBox createBidirectionalBindingDemo() {
        VBox demo = new VBox(5);
        
        Label bindingTitle = new Label("Bidirectional Binding - Text Synchronization:");
        bindingTitle.setStyle("-fx-font-weight: bold;");
        
        HBox textControls = new HBox(10);
        textControls.setAlignment(Pos.CENTER_LEFT);
        
        Label textFieldLabel = new Label("Text Field:");
        bindingTextField = new TextField("Edit me!");
        bindingTextField.setPrefWidth(150);
        
        Label arrowLabel = new Label("↔");
        arrowLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        Label labelLabel = new Label("Label:");
        bindingLabel = new Label();
        bindingLabel.setStyle("-fx-border-color: #ccc; -fx-border-radius: 3px; -fx-padding: 5px; -fx-background-color: #fff;");
        bindingLabel.setMinWidth(150);
        
        // Bidirectional binding between TextField and Label
        bindingTextField.textProperty().bindBidirectional(bindingLabel.textProperty());
        
        textControls.getChildren().addAll(textFieldLabel, bindingTextField, arrowLabel, labelLabel, bindingLabel);
        demo.getChildren().addAll(bindingTitle, textControls);
        
        return demo;
    }
    
    /**
     * Creates rotation control demonstration.
     *
     * @return a VBox containing rotation controls
     */
    private VBox createRotationBindingDemo() {
        VBox demo = new VBox(5);
        
        Label rotationTitle = new Label("Rotation Binding:");
        rotationTitle.setStyle("-fx-font-weight: bold;");
        
        HBox rotationControls = new HBox(10);
        rotationControls.setAlignment(Pos.CENTER_LEFT);
        
        Label rotationLabel = new Label("Rotation:");
        rotationSlider = new Slider(0, 360, 0);
        rotationSlider.setShowTickLabels(true);
        rotationSlider.setShowTickMarks(true);
        rotationSlider.setMajorTickUnit(90);
        
        Label rotationValueLabel = new Label();
        rotationValueLabel.textProperty().bind(
            Bindings.format("%.0f°", rotationSlider.valueProperty())
        );
        
        // Bind shape rotation to slider
        if (currentShape != null) {
            currentShape.rotateProperty().bind(rotationSlider.valueProperty());
        }
        
        rotationControls.getChildren().addAll(rotationLabel, rotationSlider, rotationValueLabel);
        demo.getChildren().addAll(rotationTitle, rotationControls);
        
        return demo;
    }
    
    /**
     * Creates color selection demonstration.
     *
     * @return a VBox containing color controls
     */
    private VBox createColorBindingDemo() {
        VBox demo = new VBox(5);
        
        Label colorTitle = new Label("Dynamic Color Control:");
        colorTitle.setStyle("-fx-font-weight: bold;");
        
        HBox colorControls = new HBox(10);
        colorControls.setAlignment(Pos.CENTER_LEFT);
        
        Label colorLabel = new Label("Circle Color:");
        colorPicker = new ColorPicker(Color.DODGERBLUE);
        
        // Bind shape color to color picker
        colorPicker.valueProperty().addListener((obs, oldColor, newColor) -> {
            if (currentShape != null) {
                currentShape.setFill(newColor);
            }
        });
        
        colorControls.getChildren().addAll(colorLabel, colorPicker);
        demo.getChildren().addAll(colorTitle, colorControls);
        
        return demo;
    }
    
    /**
     * Creates animation controls for the circle.
     *
     * @return a VBox containing animation controls
     */
    private VBox createAnimationControls() {
        VBox animationBox = new VBox(10);
        animationBox.setPadding(new Insets(15));
        animationBox.setStyle("-fx-background-color: #fff3cd; -fx-background-radius: 8px;");
        
        Label animationTitle = new Label("Animation Controls");
        animationTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button pulseButton = new Button("Pulse Animation");
        pulseButton.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
        pulseButton.setOnAction(e -> startPulseAnimation());
        
        Button resetButton = new Button("Reset Circle");
        resetButton.setStyle("-fx-background-color: #6c757d; -fx-text-fill: white;");
        resetButton.setOnAction(e -> resetCircle());
        
        buttonBox.getChildren().addAll(pulseButton, resetButton);
        animationBox.getChildren().addAll(animationTitle, buttonBox);
        
        return animationBox;
    }
    
    /**
     * Creates the Images & Fonts demonstration section.
     * Includes image loading with robust error handling and custom font selection.
     *
     * @return a VBox containing images and fonts demonstrations
     */
    private VBox createImagesFontsSection() {
        VBox imagesFontsBox = new VBox(15);
        imagesFontsBox.setPadding(new Insets(15));
        imagesFontsBox.setStyle("-fx-background-color: #e2d9f3; -fx-background-radius: 8px;");
        
        Label sectionTitle = new Label("Images & Fonts Demo");
        sectionTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        
        // Image loading section
        VBox imageSection = createImageSection();
        
        // Font selection section
        VBox fontSection = createFontSection();
        
        imagesFontsBox.getChildren().addAll(sectionTitle, imageSection, fontSection);
        return imagesFontsBox;
    }
    
    /**
     * Creates the image loading demonstration with robust error handling.
     *
     * @return a VBox containing image controls
     */
    private VBox createImageSection() {
        VBox imageBox = new VBox(10);
        
        Label imageTitle = new Label("Image Loading & Display:");
        imageTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Image controls
        HBox imageControls = new HBox(10);
        imageControls.setAlignment(Pos.CENTER_LEFT);
        
        Button loadImageButton = new Button("Load Image");
        loadImageButton.setStyle("-fx-background-color: #007bff; -fx-text-fill: white;");
        loadImageButton.setOnAction(e -> loadImageFile());
        
        Button loadDefaultButton = new Button("Load Default Image");
        loadDefaultButton.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
        loadDefaultButton.setOnAction(e -> loadDefaultImage());
        
        imageControls.getChildren().addAll(loadImageButton, loadDefaultButton);
        
        // ImageView with controls
        imageView = new ImageView();
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(200);
        imageView.setFitHeight(150);
        imageView.setStyle("-fx-border-color: #ccc; -fx-border-width: 1px;");
        
        // Width slider for image
        HBox imageSliderBox = new HBox(10);
        imageSliderBox.setAlignment(Pos.CENTER_LEFT);
        
        Label widthLabel = new Label("Image Width:");
        imageWidthSlider = new Slider(50, 400, 200);
        imageWidthSlider.setShowTickLabels(true);
        imageWidthSlider.setShowTickMarks(true);
        imageWidthSlider.setMajorTickUnit(100);
        
        Label widthValueLabel = new Label();
        widthValueLabel.textProperty().bind(
            Bindings.format("%.0f px", imageWidthSlider.valueProperty())
        );
        
        // Bind ImageView width to slider (unidirectional binding)
        imageView.fitWidthProperty().bind(imageWidthSlider.valueProperty());
        
        imageSliderBox.getChildren().addAll(widthLabel, imageWidthSlider, widthValueLabel);
        
        imageBox.getChildren().addAll(imageTitle, imageControls, imageView, imageSliderBox);
        return imageBox;
    }
    
    /**
     * Creates the font selection demonstration.
     *
     * @return a VBox containing font controls
     */
    private VBox createFontSection() {
        VBox fontBox = new VBox(10);
        
        Label fontTitle = new Label("Custom Font Demo:");
        fontTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        // Font selection controls
        HBox fontControls = new HBox(10);
        fontControls.setAlignment(Pos.CENTER_LEFT);
        
        Label fontLabel = new Label("Choose Font:");
        fontSelector = new ComboBox<>();
        fontSelector.getItems().addAll(
            "System Default",
            "Arial",
            "Times New Roman", 
            "Courier New",
            "Verdana",
            "Comic Sans MS",
            "Impact"
        );
        fontSelector.setValue("System Default");
        fontSelector.setOnAction(e -> updateCustomFont());
        
        fontControls.getChildren().addAll(fontLabel, fontSelector);
        
        // Custom font label
        customFontLabel = new Label("This text demonstrates custom font selection!");
        customFontLabel.setStyle("-fx-font-size: 16px; -fx-padding: 10px; -fx-border-color: #ccc; -fx-border-radius: 5px; -fx-background-color: #fff;");
        customFontLabel.setWrapText(true);
        
        fontBox.getChildren().addAll(fontTitle, fontControls, customFontLabel);
        return fontBox;
    }
    
    /**
     * Loads an image file using FileChooser with robust error handling.
     */
    private void loadImageFile() {
        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Image File");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
            );
            
            File selectedFile = fileChooser.showOpenDialog(null);
            if (selectedFile != null) {
                try {
                    Image image = new Image(selectedFile.toURI().toString());
                    if (image.isError()) {
                        throw new RuntimeException("Failed to load image: Invalid image format");
                    }
                    imageView.setImage(image);
                    showImageLoadSuccessAlert("Image loaded successfully from: " + selectedFile.getName());
                } catch (IllegalArgumentException e) {
                    showImageLoadErrorAlert("Failed to load image file", 
                        "Invalid image format selected. Please choose a valid image file.\n\nError: " + e.getMessage());
                } catch (NullPointerException e) {
                    showImageLoadErrorAlert("Failed to load image file", 
                        "Could not load the selected image file.\n\nError: " + e.getMessage());
                }
            }
        } catch (SecurityException e) {
            showImageLoadErrorAlert("File Selection Error", 
                "Security error occurred while selecting the file.\n\nError: " + e.getMessage());
        } catch (IllegalStateException e) {
            showImageLoadErrorAlert("File Selection Error", 
                "File chooser state error occurred.\n\nError: " + e.getMessage());
        }
    }
    
    /**
     * Loads a default image from resources with error handling.
     */
    private void loadDefaultImage() {
        try {
            // Try to load a default image from resources
            InputStream imageStream = getClass().getResourceAsStream("/images/default.png");
            if (imageStream != null) {
                Image image = new Image(imageStream);
                imageView.setImage(image);
                showImageLoadSuccessAlert("Default image loaded successfully!");
            } else {
                // Create a simple colored rectangle as fallback
                createFallbackImage();
                showImageLoadSuccessAlert("Fallback image created (no default image found in resources)");
            }
        } catch (Exception e) {
            // Create fallback image if resource loading fails
            createFallbackImage();
            showImageLoadErrorAlert("Default Image Error", 
                "Could not load default image from resources. Created a fallback image instead.\n\nError: " + e.getMessage());
        }
    }
    
    /**
     * Creates a fallback image when default image loading fails.
     */
    private void createFallbackImage() {
        try {
            // Create a simple pattern image programmatically
            javafx.scene.image.WritableImage fallbackImage = new javafx.scene.image.WritableImage(200, 150);
            javafx.scene.image.PixelWriter pixelWriter = fallbackImage.getPixelWriter();
            
            // Create a simple checkerboard pattern
            for (int x = 0; x < 200; x++) {
                for (int y = 0; y < 150; y++) {
                    boolean isChecked = ((x / 20) + (y / 20)) % 2 == 0;
                    javafx.scene.paint.Color color = isChecked ? 
                        javafx.scene.paint.Color.LIGHTBLUE : javafx.scene.paint.Color.LIGHTGRAY;
                    pixelWriter.setColor(x, y, color);
                }
            }
            
            imageView.setImage(fallbackImage);
        } catch (Exception e) {
            // Ultimate fallback - clear the image
            imageView.setImage(null);
        }
    }
    
    /**
     * Updates the custom font based on the selected font family.
     */
    private void updateCustomFont() {
        try {
            String selectedFont = fontSelector.getValue();
            if ("System Default".equals(selectedFont)) {
                customFontLabel.setFont(Font.getDefault());
            } else {
                Font customFont = Font.font(selectedFont, 16);
                customFontLabel.setFont(customFont);
            }
            customFontLabel.setText("Font: " + selectedFont + " - This text demonstrates the selected font family!");
        } catch (Exception e) {
            // Fallback to default font if custom font fails
            customFontLabel.setFont(Font.getDefault());
            customFontLabel.setText("Font loading failed, using default font. Error: " + e.getMessage());
        }
    }
    
    /**
     * Shows success alert for image loading.
     *
     * @param message the success message
     */
    private void showImageLoadSuccessAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Image Load Success");
        alert.setHeaderText("Image Loading Successful");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Shows error alert for image loading failures.
     *
     * @param title the error title
     * @param message the error message
     */
    private void showImageLoadErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText("Image Loading Error");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Creates an information panel explaining the binding concepts.
     *
     * @return a VBox containing informational content
     */
    private VBox createInfoPanel() {
        VBox infoPanel = new VBox(10);
        infoPanel.setPadding(new Insets(15));
        infoPanel.setStyle("-fx-background-color: #d1ecf1; -fx-background-radius: 8px;");
        
        Label infoTitle = new Label("Property Binding Information:");
        infoTitle.setStyle("-fx-font-weight: bold;");
        
        Label infoText = new Label(
            """
            • Unidirectional Binding: Shape radius/size automatically follows slider value
            • Bidirectional Binding: TextField and Label stay synchronized in both directions  
            • Multiple Shapes: Circle, Rectangle, and Triangle with different binding behaviors
            • Responsive Design: Shapes stay centered as window resizes
            • Dynamic Properties: Color and rotation update in real-time for all shapes
            • Animations: ScaleTransition demonstrates smooth property changes
            • Image Loading: Robust file handling with try/catch and user feedback
            • Custom Fonts: Dynamic font family selection with error handling
            • Property Preservation: setPreserveRatio(true) maintains image aspect ratio
            """
        );
        infoText.setWrapText(true);
        
        infoPanel.getChildren().addAll(infoTitle, infoText);
        return infoPanel;
    }
    
    /**
     * Starts a pulse animation on the current shape using ScaleTransition.
     * Demonstrates smooth property animation with easing.
     */
    private void startPulseAnimation() {
        if (currentShape == null) {
            showAnimationCompleteAlert("No shape selected for animation!");
            return;
        }
        
        ScaleTransition pulse = new ScaleTransition(Duration.seconds(0.8), currentShape);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.5);
        pulse.setToY(1.5);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(2);
        
        pulse.setOnFinished(e -> showAnimationCompleteAlert("Pulse animation completed for " + shapeSelector.getValue() + "!"));
        pulse.play();
    }
    
    /**
     * Resets the current shape to its default state and properties.
     */
    private void resetCircle() {
        // Reset slider values
        if (radiusSlider != null) {
            radiusSlider.setValue(50);
        }
        if (rotationSlider != null) {
            rotationSlider.setValue(0);
        }
        if (bindingTextField != null) {
            bindingTextField.setText("Edit me!");
        }
        
        // Reset any transformations
        if (currentShape != null) {
            currentShape.setScaleX(1.0);
            currentShape.setScaleY(1.0);
            
            // Reset colors and properties based on shape type
            if (currentShape instanceof Circle circle) {
                circle.setFill(Color.DODGERBLUE);
                if (colorPicker != null) {
                    colorPicker.setValue(Color.DODGERBLUE);
                }
            } else if (currentShape instanceof Rectangle rect) {
                rect.setFill(Color.LIMEGREEN);
                if (colorPicker != null) {
                    colorPicker.setValue(Color.LIMEGREEN);
                }
            } else if (currentShape instanceof Polygon triangle) {
                triangle.setFill(Color.ORANGE);
                if (colorPicker != null) {
                    colorPicker.setValue(Color.ORANGE);
                }
                // Reset triangle size
                updateTriangleSize(50.0);
            }
        }
        
        showResetAlert();
    }
    
    /**
     * Shows an alert when animation completes.
     *
     * @param message the completion message
     */
    private void showAnimationCompleteAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Animation Complete");
        alert.setHeaderText("Animation Finished");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Shows an alert when circle is reset.
     */
    private void showResetAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Circle Reset");
        alert.setHeaderText("Properties Restored");
        alert.setContentText("All circle properties have been reset to their default values.");
        alert.showAndWait();
    }
    
    /**
     * Creates the design principles information section.
     * Explains the design patterns and principles used in the application.
     *
     * @return VBox containing design principles information
     */
    private VBox createDesignPrinciplesInfo() {
        VBox designInfo = new VBox(10);
        designInfo.setPadding(new Insets(15));
        designInfo.setStyle("-fx-background-color: #f8d7da; -fx-background-radius: 8px;");
        
        Label infoTitle = new Label("📚 Design Principles & Patterns Used");
        infoTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        
        Label infoText = new Label(
            """
            Design Patterns Demonstrated:
            • Observer Pattern: Property binding automatically updates UI when values change
            • Strategy Pattern: Different shape tools with unique behaviors (Circle, Rectangle, Triangle)
            • Factory Pattern: Shape creation and management through tool selection
            • MVC Pattern: Controller manages view updates and user interactions
            
            Professional Design Tool Concepts:
            • Artboard/Canvas: Central workspace for design elements
            • Tool Palette: Shape selection mimicking Illustrator/Figma tools
            • Properties Panel: Real-time object manipulation like Photoshop/Figma
            • Asset Library: Image and font management like Creative Cloud
            • Animation Timeline: Smooth transitions like After Effects
            
            JavaFX Features Showcased:
            • Property Binding (Unidirectional & Bidirectional)
            • Scene Graph Management
            • Animation & Transitions
            • File I/O with Error Handling
            • Custom Styling & Layout Management
            """
        );
        infoText.setWrapText(true);
        infoText.setStyle("-fx-font-size: 12px;");
        
        designInfo.getChildren().addAll(infoTitle, infoText);
        return designInfo;
    }
}
