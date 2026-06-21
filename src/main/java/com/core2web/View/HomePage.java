package com.core2web.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class HomePage extends Application {
    private Scene scene;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Welcome to ShopEase");         

        // Logo
        Image logo = new Image("assests/images/logo.jpg");
        ImageView logoView = new ImageView(logo);
        logoView.setFitHeight(100);
        logoView.setFitWidth(100);
        logoView.setClip(new javafx.scene.shape.Circle(50, 50, 50));

        // Description
        Label description = new Label("Your one-stop platform to connect local businesses and customers.\nBrowse unique services, amazing products, and get things delivered with ease.");
        description.setTextFill(Color.BLACK);
        description.setFont(Font.font("Arial", 16));
        description.setTextAlignment(TextAlignment.CENTER);
        description.setWrapText(true);
        description.setMaxWidth(600);

        // Button styles
        String baseStyle = "-fx-background-color: #ce93d8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 8 20;";
        String hoverStyle = "-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 8 20;";

        DropShadow shadow = new DropShadow();
        shadow.setRadius(5.0);
        shadow.setOffsetX(0);
        shadow.setOffsetY(2);
        shadow.setColor(Color.rgb(0, 0, 0, 0.2));

        // Business Button
        Button businessButton = new Button("Business Side");
        businessButton.setPrefWidth(200);
        businessButton.setFont(Font.font("Arial", 14));
        businessButton.setStyle(baseStyle);
        businessButton.setOnMouseEntered(e -> {
            businessButton.setStyle(hoverStyle);
            businessButton.setEffect(shadow);
        });
        businessButton.setOnMouseExited(e -> {
            businessButton.setStyle(baseStyle);
            businessButton.setEffect(null);
        });
        businessButton.setOnAction(e -> {
            BusinessLogin businessLogin = new BusinessLogin(primaryStage);
            primaryStage.setScene(businessLogin.getScene());
        });

        // Client Button
        Button clientButton = new Button("Client Side");
        clientButton.setPrefWidth(200);
        clientButton.setFont(Font.font("Arial", 14));
        clientButton.setStyle(baseStyle);
        clientButton.setOnMouseEntered(e -> {
            clientButton.setStyle(hoverStyle);
            clientButton.setEffect(shadow);
        });
        clientButton.setOnMouseExited(e -> {
            clientButton.setStyle(baseStyle);
            clientButton.setEffect(null);
        });
        clientButton.setOnAction(e -> {
            ClientLogin clientLogin = new ClientLogin(primaryStage);
            primaryStage.setScene(clientLogin.getScene());
        });

        // About Us Button
        Button aboutUsButton = new Button("About Us");
        aboutUsButton.setPrefWidth(200);
        aboutUsButton.setFont(Font.font("Arial", 14));
        aboutUsButton.setStyle(baseStyle);
        aboutUsButton.setOnMouseEntered(e -> {
            aboutUsButton.setStyle(hoverStyle);
            aboutUsButton.setEffect(shadow);
        });
        aboutUsButton.setOnMouseExited(e -> {
            aboutUsButton.setStyle(baseStyle);
            aboutUsButton.setEffect(null);
        });
        aboutUsButton.setOnAction(e -> {
            AboutUs aboutUs = new AboutUs(primaryStage);
            primaryStage.setScene(aboutUs.getScene());
        });

        // Layout
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40, 30, 40, 30)); // padding top/right/bottom/left
        root.getChildren().addAll(logoView, description, businessButton, clientButton, aboutUsButton);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f3e5f5, #e1bee7);");

        scene = new Scene(root, 800, 620);   //900 720
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public Scene getScene() {
        return scene;
    }
}


