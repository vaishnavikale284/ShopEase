package com.core2web.View;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Optional;

public class ParlorCategoryView {

    public ParlorCategoryView(String string) {
        //TODO Auto-generated constructor stub
    }

    public ParlorCategoryView(String string, String string2) {
        //TODO Auto-generated constructor stub
    }

    public void start(Stage stage, String category) {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color:  #F9F9F9;");

        switch (category) {
            case "Onsite":
                loadOnsiteServices(root, stage);
            break;
            case "Visit":
                loadVisitServices(root, stage);
                break;
            default:
                Label error = new Label("⚠ Unknown Category");
                error.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                root.getChildren().add(error);
                break;
        }

        stage.setScene(new Scene(root, 800, 620));
        stage.setTitle(category);
        stage.show();
    }

    // Removed duplicate method 'loadOnsiteServices'

    private void loadOnsiteServices(VBox root, Stage stage) {
        Label title = new Label("Hair Services 💇‍♀");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        root.getChildren().add(title);

        root.getChildren().add(createItem("Hair Spa", "/assests/images/parlor/1.jpeg", 499, "Relaxing scalp & hair treatment", stage));
        root.getChildren().add(createItem("Hair Cut", "/assests/images/parlor/haircut.webp", 299, "Trendy styles by experts", stage));
        root.getChildren().add(createItem("Hair Color", "/assests/images/parlor/3.jpg", 699, "Fashion colors and highlights", stage));

        addBottomButtons(root, stage);
    }
    private void loadVisitServices(VBox root, Stage stage) {
        // Example implementation: you can customize this as needed
        Label title = new Label("Visit Services 🏠");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        root.getChildren().add(title);

        root.getChildren().add(createItem("Home Facial", "/assests/images/parlor/ffacial.webp", 799, "Facial at your doorstep", stage));
        root.getChildren().add(createItem("Home Hair Cut", "/assests/images/parlor/ffacial.webp", 499, "Haircut at home", stage));
        root.getChildren().add(createItem("Home Spa", "/assests/images/parlor/hspa.webp", 999, "Spa at your home", stage));

        addBottomButtons(root, stage);
    }


    private HBox createItem(String name, String imagePath, double price, String description, Stage stage) {
        ImageView imageView = new ImageView();
        try {
            Image image = new Image(imagePath);
            imageView.setImage(image);
            imageView.setFitWidth(100);
            imageView.setFitHeight(100);
            imageView.setClip(new Circle(50, 50, 50));
        } catch (Exception e) {
            System.out.println("Image not found: " + imagePath);
        }

        VBox textContainer = new VBox(5);
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label descLabel = new Label(description);
        descLabel.setTextFill(Color.GRAY);

        Label priceLabel = new Label("₹" + price);
        priceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        priceLabel.setTextFill(Color.DARKGREEN);

        Button addToCartBtn = new Button("Add to Cart");
        addToCartBtn.setStyle("-fx-background-color: #4CAF50;; -fx-text-fill: white;");
        addToCartBtn.setOnAction(e -> {
            Cart.addItem(name, price);
            showAddedPopup(stage);
        });

        textContainer.getChildren().addAll(nameLabel, descLabel, priceLabel, addToCartBtn);

        HBox box = new HBox(20, imageView, textContainer);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white;");

        return box;
    }

    private void addBottomButtons(VBox root, Stage stage) {
        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        backBtn.setOnAction(e -> new Explore().start(stage));

        Button cartBtn = new Button("🛒 View Cart");
        cartBtn.setStyle("-fx-background-color:  #ba68c8;-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        cartBtn.setOnAction(e -> new Cart().start(stage));

        HBox bottom = new HBox(20, backBtn, cartBtn);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(10));

        root.getChildren().add(bottom);
    }

    private void showAddedPopup(Stage stage) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Item Added");
        alert.setHeaderText(null);
        alert.setContentText("Item successfully added to cart.");

        ButtonType goToCart = new ButtonType("Go to Cart");
        ButtonType ok = new ButtonType("OK", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(goToCart, ok);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == goToCart) {
            new Cart().start(stage);
        }
    }
}
