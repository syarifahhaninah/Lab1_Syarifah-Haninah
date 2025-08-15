package com.fxministudio.view;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class ClockPane extends VBox {
    
    private final IntegerProperty hour = new SimpleIntegerProperty();
    private final IntegerProperty minute = new SimpleIntegerProperty();
    private final IntegerProperty second = new SimpleIntegerProperty();
    private final BooleanProperty running = new SimpleBooleanProperty(false);
    
    private final Pane clockFace;
    private final Circle clockCircle;
    private final Line hourHand;
    private final Line minuteHand;
    private final Line secondHand;
    private final Label digitalClock;
    private final Timeline timeline;
    
    private boolean isDarkStyle = false;
    private final Color lightBackgroundColor = Color.WHITE;
    private final Color lightHandColor = Color.BLACK;
    private final Color darkBackgroundColor = Color.valueOf("#2c313a");
    private final Color darkHandColor = Color.valueOf("#e6edf3");
    private final Color darkSecondHandColor = Color.valueOf("#ff8c00"); // Orange for dark mode second hand
    
    // Alarm properties
    private LocalTime alarmTime = null;
    private final BooleanProperty alarmSet = new SimpleBooleanProperty(false);
    
    public ClockPane() {
        super(10);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(10));
        
        clockFace = new Pane();
        clockFace.setPrefSize(200, 200);
        clockFace.setMinSize(200, 200);
        clockFace.setMaxSize(200, 200);
        
        clockCircle = new Circle(100, 100, 90);
        clockCircle.setFill(lightBackgroundColor);
        clockCircle.setStroke(Color.BLACK);
        clockCircle.setStrokeWidth(3);
        
        createTickMarks();
        
        hourHand = new Line(100, 100, 100, 40);
        hourHand.setStrokeWidth(4);
        hourHand.setStroke(lightHandColor);
        
        minuteHand = new Line(100, 100, 100, 20);
        minuteHand.setStrokeWidth(3);
        minuteHand.setStroke(lightHandColor);
        
        secondHand = new Line(100, 100, 100, 25);
        secondHand.setStrokeWidth(1);
        secondHand.setStroke(Color.RED);
        
        Circle centerDot = new Circle(100, 100, 5);
        centerDot.setFill(Color.BLACK);
        
        clockFace.getChildren().addAll(clockCircle, hourHand, minuteHand, secondHand, centerDot);
        
        digitalClock = new Label();
        digitalClock.setFont(Font.font("Monospace", 16));
        digitalClock.setStyle("-fx-border-color: #ccc; -fx-border-width: 1; -fx-padding: 5; -fx-background-color: white; -fx-text-fill: black;");
        
        // Add both clocks to the VBox
        getChildren().addAll(clockFace, digitalClock);
        
        // Create timeline for updates
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateClock()));
        timeline.setCycleCount(Animation.INDEFINITE);
        
        // Initialize time
        updateClock();
        start(); // Auto-start the clock for demonstration
    }
    
    /**
     * Creates tick marks around the clock face.
     */
    private void createTickMarks() {
        // Clear existing tick marks before creating new ones (important for style toggle)
        clockFace.getChildren().removeIf(node -> node instanceof Line && node != hourHand && node != minuteHand && node != secondHand);

        Color currentTickColor = isDarkStyle ? darkHandColor : lightHandColor;

        for (int i = 0; i < 12; i++) {
            double angle = Math.toRadians(i * 30 - 90); // Start from 12 o'clock
            
            // Hour marks
            double startX = 100 + 80 * Math.cos(angle);
            double startY = 100 + 80 * Math.sin(angle);
            double endX = 100 + 90 * Math.cos(angle);
            double endY = 100 + 90 * Math.sin(angle);
            
            Line hourMark = new Line(startX, startY, endX, endY);
            hourMark.setStrokeWidth(2);
            hourMark.setStroke(currentTickColor);
            
            clockFace.getChildren().add(hourMark);
            
            // Minute marks
            for (int j = 1; j < 5; j++) {
                double minuteAngle = Math.toRadians((i * 30 + j * 6) - 90);
                double minStartX = 100 + 85 * Math.cos(minuteAngle);
                double minStartY = 100 + 85 * Math.sin(minuteAngle);
                double minEndX = 100 + 90 * Math.cos(minuteAngle);
                double minEndY = 100 + 90 * Math.sin(minuteAngle);
                
                Line minuteMark = new Line(minStartX, minStartY, minEndX, minEndY);
                minuteMark.setStrokeWidth(1);
                minuteMark.setStroke(currentTickColor);
                
                clockFace.getChildren().add(minuteMark);
            }
        }
    }
    
    /**
     * Updates the clock hands and digital display based on current time.
     */
    private void updateClock() {
        LocalTime now = LocalTime.now();
        
        // Update properties
        hour.set(now.getHour());
        minute.set(now.getMinute());
        second.set(now.getSecond());
        
        // Calculate angles for hands
        double secondAngle = Math.toRadians(now.getSecond() * 6 - 90);
        double minuteAngle = Math.toRadians(now.getMinute() * 6 + now.getSecond() * 0.1 - 90);
        double hourAngle = Math.toRadians((now.getHour() % 12) * 30 + now.getMinute() * 0.5 - 90);
        
        // Update hand positions
        secondHand.setEndX(100 + 75 * Math.cos(secondAngle));
        secondHand.setEndY(100 + 75 * Math.sin(secondAngle));
        
        minuteHand.setEndX(100 + 65 * Math.cos(minuteAngle));
        minuteHand.setEndY(100 + 65 * Math.sin(minuteAngle));
        
        hourHand.setEndX(100 + 45 * Math.cos(hourAngle));
        hourHand.setEndY(100 + 45 * Math.sin(hourAngle));
        
        // Update digital clock
        digitalClock.setText(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        
        // Check alarm
        checkAlarm(now);
    }
    
    /**
     * Checks if alarm time has been reached.
     * @param currentTime The current LocalTime.
     */
    private void checkAlarm(LocalTime currentTime) {
        if (alarmTime != null && alarmSet.get()) {
            if (currentTime.getHour() == alarmTime.getHour() && 
                currentTime.getMinute() == alarmTime.getMinute() && 
                currentTime.getSecond() == alarmTime.getSecond()) {
                
                // Flash background
                flashAlarm();
                
                // Show alert
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alarm");
                alert.setHeaderText("Alarm Time Reached!");
                alert.setContentText("Current time: " + currentTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                alert.showAndWait();
                
                // Reset alarm
                alarmSet.set(false);
            }
        }
    }
    
    /**
     * Flashes the clock background for alarm.
     */
    private void flashAlarm() {
        Timeline flash = new Timeline(
            new KeyFrame(Duration.millis(200), e -> clockCircle.setFill(Color.RED)),
            new KeyFrame(Duration.millis(400), e -> clockCircle.setFill(isDarkStyle ? darkBackgroundColor : lightBackgroundColor)),
            new KeyFrame(Duration.millis(600), e -> clockCircle.setFill(Color.RED)),
            new KeyFrame(Duration.millis(800), e -> clockCircle.setFill(isDarkStyle ? darkBackgroundColor : lightBackgroundColor))
        );
        flash.play();
    }
    
    /**
     * Starts the clock animation.
     */
    public void start() {
        if (!timeline.getStatus().equals(Animation.Status.RUNNING)) {
            timeline.play();
            running.set(true);
        }
    }
    
    /**
     * Stops the clock animation.
     */
    public void stop() {
        timeline.stop();
        running.set(false);
    }
    
    /**
     * Toggles between light and dark style for the clock.
     */
    public void toggleStyle() {
        isDarkStyle = !isDarkStyle;
        
        if (isDarkStyle) {
            clockCircle.setFill(darkBackgroundColor);
            clockCircle.setStroke(darkHandColor); // Use darkHandColor for circle stroke
            hourHand.setStroke(darkHandColor);
            minuteHand.setStroke(darkHandColor);
            secondHand.setStroke(darkSecondHandColor); // Specific color for second hand in dark mode
            digitalClock.setStyle("-fx-background-color: #2c313a; -fx-text-fill: #e6edf3; " + // Adjusted colors
                                "-fx-border-color: #4f545c; -fx-border-width: 1; -fx-padding: 5;"); // Adjusted colors
            
            // Update tick marks
            createTickMarks(); // Recreate tick marks with new color
        } else {
            clockCircle.setFill(lightBackgroundColor);
            clockCircle.setStroke(Color.BLACK);
            hourHand.setStroke(lightHandColor);
            minuteHand.setStroke(lightHandColor);
            secondHand.setStroke(Color.RED);
            digitalClock.setStyle("-fx-background-color: white; -fx-text-fill: black; " +
                                "-fx-border-color: #ccc; -fx-border-width: 1; -fx-padding: 5;");
            
            // Update tick marks
            createTickMarks(); // Recreate tick marks with new color
        }
    }
    
    /**
     * Sets the alarm time.
     * @param time The LocalTime to set the alarm to.
     */
    public void setAlarmTime(LocalTime time) {
        this.alarmTime = time;
        this.alarmSet.set(true);
    }
    
    /**
     * Clears the alarm.
     */
    public void clearAlarm() {
        this.alarmTime = null;
        this.alarmSet.set(false);
    }
    
    // Property getters
    public ReadOnlyIntegerProperty hourProperty() { return hour; }
    public ReadOnlyIntegerProperty minuteProperty() { return minute; }
    public ReadOnlyIntegerProperty secondProperty() { return second; }
    public ReadOnlyBooleanProperty runningProperty() { return running; }
    public ReadOnlyBooleanProperty alarmSetProperty() { return alarmSet; }
    
    public int getHour() { return hour.get(); }
    public int getMinute() { return minute.get(); }
    public int getSecond() { return second.get(); }
    public boolean isRunning() { return running.get(); }
    public boolean isAlarmSet() { return alarmSet.get(); }
    
    /**
     * Returns whether the clock is currently using dark style.
     * @return true if dark style is active, false for light style.
     */
    public boolean isDarkStyle() { return isDarkStyle; }
}
