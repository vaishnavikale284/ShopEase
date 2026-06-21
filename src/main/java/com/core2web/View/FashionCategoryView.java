package com.core2web.View;

import java.util.Optional;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


public class FashionCategoryView {

    private String subCategory;

    public FashionCategoryView(String category, String subCategory) {
        this.subCategory = subCategory;
    }

    public void start(Stage stage) {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color:  #F9F9F9;");

        // ✅ FIXED: Correct methods for each subcategory
        switch (subCategory) {
            case "Boutique":
                loadBoutique(root, stage);  // Correct method
                break;
            case "Tailored":
                loadTailored(root, stage);  // Correct method
                break;
            default:
                Label error = new Label("⚠ Unknown Fashion Subcategory");
                error.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                root.getChildren().add(error);
        }

        stage.setScene(new Scene(root, 800, 620));
        stage.setTitle(subCategory + " - Fashion");
        stage.show();
    }

    private void loadBoutique(VBox root, Stage stage) {
        Label title = new Label("Boutique 👗");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        root.getChildren().add(title);

        root.getChildren().add(createItem("Designer Kurti", "/assests/images/fashion/kurti.jpg", 699, "Elegant ethnic wear", stage));
        root.getChildren().add(createItem("Saree Blouse", "/assests/images/fashion/saree.jpeg", 399, "Stylish custom blouse", stage));
        root.getChildren().add(createItem("Party Gown", "/assests/images/fashion/party.jpeg", 1099, "Perfect for special occasions", stage));

        addBottomButtons(root, stage);
    }

    private void loadTailored(VBox root, Stage stage) {
        Label title = new Label("Tailored ✂️");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        root.getChildren().add(title);

        root.getChildren().add(createItem("Men's Suit", "/assests/images/fashion/mens.webp", 2499, "Made-to-measure formal suit", stage));
        root.getChildren().add(createItem("Custom Pants", "/assests/images/fashion/trouser.png", 899, "Perfect fit pants", stage));
        root.getChildren().add(createItem("Tailored Shirt", "/assests/images/fashion/tshirt.webp", 799, "Comfortable custom shirt", stage));

        addBottomButtons(root, stage);
    }

    private HBox createItem(String name, String imagePath, double price, String description, Stage stage) {
        ImageView imageView;
        try {
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            imageView = new ImageView(image);
            imageView.setFitWidth(100);
            imageView.setFitHeight(100);
            imageView.setClip(new Circle(50, 50, 50));
        } catch (Exception e) {
            imageView = new ImageView();
            System.out.println("⚠ Image not found: " + imagePath);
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
        addToCartBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addToCartBtn.setOnAction(e -> {
            Cart.addItem(name, price);
            showAddedPopup(stage);
        });

        textContainer.getChildren().addAll(nameLabel, descLabel, priceLabel, addToCartBtn);

        HBox box = new HBox(20, imageView, textContainer);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 10; -fx-background-radius: 10;");
        return box;
    }

    private void addBottomButtons(VBox root, Stage stage) {
        HBox bottom = new HBox(20);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(20, 0, 0, 0));

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setOnAction(e -> new Explore().start(stage));

        Button cartBtn = new Button("View Cart");
        cartBtn.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        cartBtn.setOnAction(e -> new Cart().start(stage));

        bottom.getChildren().addAll(backBtn, cartBtn);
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
