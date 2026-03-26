package com.voidmaingirls.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Map;

public class userProfile {

    Scene userScene,dashboardScene;
    public void setUserScene(Scene userScene) {
        this.userScene = userScene;
    }

    public void setUserStage(Stage userStage) {
        this.userStage = userStage;
    }

    Stage userStage;

    public VBox createScene(Runnable back, Map<String, String> userData) {
        VBox outerContainer = new VBox();
        outerContainer.setAlignment(Pos.CENTER);
        outerContainer.setPadding(new Insets(30));
        outerContainer.setStyle("-fx-background-color: #e3ebdbff;");

        VBox content = new VBox(30);
        content.setAlignment(Pos.CENTER);
        
        content.setPadding(new Insets(20));
        content.setStyle(
    "-fx-background-color: rgba(200, 255, 200, 0.6);" +  /* light green with transparency */
    "-fx-background-radius: 15;" +
    "-fx-border-radius: 15;" +
    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.5, 0, 4);"
);


        // Title
        Text title = new Text("User Profile");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setFill(Color.web("#333333"));

        content.getChildren().add(title);

        // Info Grid
        GridPane infoGrid = new GridPane();
        infoGrid.setVgap(15);
        infoGrid.setHgap(40);
        infoGrid.setAlignment(Pos.CENTER);
        infoGrid.setPadding(new Insets(20, 40, 20, 40));

        String[] labels = {
            "name", "email", "address", "age", "height",
            "weight", "goal", "activityLevel", "caloriestoEat", "dietType"
        };

        for (int i = 0; i < labels.length; i++) {
            String key = labels[i];
            String value = userData.getOrDefault(key, "N/A");

            Text label = new Text(capitalize(key) + ":");
            label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
            label.setFill(Color.web("#000000ff"));

            Text val = new Text(value);
            val.setFont(Font.font("Segoe UI", 20));
            val.setFill(Color.web("#222222"));

            infoGrid.add(label, 0, i);
            infoGrid.add(val, 1, i);
        }

        content.getChildren().add(infoGrid);

        Button backButton = new Button("Back");
        backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        backButton.setStyle(
            "-fx-background-color: olivedrab;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 25 10 25;" +
            "-fx-cursor: hand;"
        );
        backButton.setOnAction(e -> {
            intializeDashboard();
            userStage.setScene(dashboardScene);

        }
        );


        // Logout button
        Button logoutButton = new Button("Logout");
        logoutButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        logoutButton.setStyle(
            "-fx-background-color: Red;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 10 25 10 25;" +
            "-fx-cursor: hand;"
        );
        logoutButton.setOnAction(e -> back.run());

        HBox buttonBox = new HBox(20,backButton,logoutButton);
        
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10, 0, 10, 0));

        content.getChildren().add(buttonBox);

        // Make scrollable (just in case window is small)
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        outerContainer.getChildren().add(scrollPane);

        return outerContainer;
    }

    private String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public void intializeDashboard(){
        DashBoard s1 = new DashBoard();
        s1.setDashboardStage(userStage);
        dashboardScene= new Scene(s1.createScene(this:: handleBack),1300,700);
        s1.setDashboardScene(dashboardScene);
    }

    private void handleBack() {
        userStage.setScene(userScene);
    }

}
