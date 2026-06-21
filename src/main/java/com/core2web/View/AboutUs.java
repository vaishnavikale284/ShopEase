package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class AboutUs {

    private Scene scene;

    public AboutUs(Stage stage) {
        Label title = new Label("About Us");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setTextFill(Color.BLACK);
        title.setPadding(new Insets(20, 0, 10, 0));

        // Circular logo
        Image logoImage = new Image("assests\\Logo2.png"); 
        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(120);
        logoView.setFitHeight(120);
        logoView.setClip(new javafx.scene.shape.Circle(60, 60, 60)); 

        Image image = new Image("assests\\ShashiSirlogo.png"); 
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setClip(new javafx.scene.shape.Circle(90, 90, 90)); 


        HBox logoBox = new HBox(20,logoView,imageView);
        logoBox.setAlignment(Pos.CENTER);


        // Thanking note
        Label thanksNote = new Label("Thank you Shashi sir and entire Core2Web team for your support!");

        thanksNote.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        thanksNote.setTextFill(Color.BLACK);
        Text tx= new Text(" We sincerely thank you for your valuable support and guidance throughout our project.\n Your insights, encouragement, and timely feedback played a crucial role in helping me complete it successfully.");
        tx.setFont(Font.font("Arial", 14));
        tx.setFill(Color.BLACK);
        // Description
        Label description = new Label(
                "ShopEase is your one-stop solution for connecting businesses with clients. " +
                        "Whether you're a business looking to showcase your products and services, " +
                        "or a client searching for the best deals and unique offerings, ShopEase " +
                        "provides a seamless and intuitive platform to meet your needs.\n\n" +
                        "Our mission is to simplify commerce and foster strong community connections."
        );
        description.setFont(Font.font("Arial", 14));
        description.setTextFill(Color.BLACK);
        description.setWrapText(true);
        description.setTextAlignment(TextAlignment.CENTER);
        description.setPadding(new Insets(10, 30, 20, 30));

        // Project Title
        Label projectTitle = new Label(" Project: ShopEase");
        projectTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        projectTitle.setTextFill(Color.CORNFLOWERBLUE);

        // Team members
        Label team = new Label(" Developed By:\n• Rutuja Kukde\n• Shital Ingole\n• Vaishnavi Kale");
        team.setFont(Font.font("Arial", 14));
        team.setTextFill(Color.BLACK);
        team.setTextAlignment(TextAlignment.CENTER);

        Button backButton = new Button("Back to Home");
backButton.setPrefWidth(150);
backButton.setFont(Font.font("Arial", 14));

// Base style
String baseStyle = "-fx-background-color: #ce93d8; " +
                   "-fx-text-fill: white; " +
                   "-fx-font-weight: bold; " +
                   "-fx-background-radius: 10; " +
                   "-fx-padding: 8 20;";

// Hover style
String hoverStyle = "-fx-background-color: #ba68c8; " +
                    "-fx-text-fill: white; " +
                    "-fx-font-weight: bold; " +
                    "-fx-background-radius: 10; " +
                    "-fx-padding: 8 20;";

// Apply base style
backButton.setStyle(baseStyle);

// Drop shadow effect
DropShadow shadow = new DropShadow();
shadow.setRadius(5.0);
shadow.setOffsetX(0);
shadow.setOffsetY(2);
shadow.setColor(Color.rgb(0, 0, 0, 0.2)); // soft shadow

// Hover effects
backButton.setOnMouseEntered(e -> {
    backButton.setStyle(hoverStyle);
    backButton.setEffect(shadow);
});

backButton.setOnMouseExited(e -> {
    backButton.setStyle(baseStyle);
    backButton.setEffect(null);
});

// Button action
backButton.setOnAction(e -> {
    HomePage homePage = new HomePage();
    homePage.start(stage);
});


        VBox layout = new VBox(15, logoBox,title, thanksNote,tx, projectTitle, description, team, backButton);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #f5e9f5, #da70d6);");
        layout.setPadding(new Insets(30));

        this.scene = new Scene(layout, 800,620);
    }

    public Scene getScene() {
        return scene;
    }
}

