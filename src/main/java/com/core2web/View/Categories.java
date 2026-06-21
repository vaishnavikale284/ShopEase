
package com.core2web.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Categories {
    private final String category;

    public Categories(String category) {
        this.category = category;
    }

    public void start(Stage stage) {
        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(20));
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setStyle("-fx-background-color:linear-gradient(to bottom right, #f5e9f5, #da70d6); ");

        if ("Food".equals(category)) {
            mainBox.getChildren().addAll(
                createCategoryRow("Special Meals", "Premium curated dishes.", "assests\\images\\pictures\\special_meal.jpeg", e -> new MealCategoryView("Food", "Special").start(stage)),
                createCategoryRow("Regular Meals", "Everyday tasty options.", "assests\\images\\pictures\\regular_meal.jpeg", e -> new MealCategoryView("Food", "Regular").start(stage)),
                createCategoryRow("Box Meal", "Perfectly packed lunch/dinner.", "assests\\images\\pictures\\box_meal.jpeg", e -> new MealCategoryView("Food", "Box").start(stage))
            );
        } else if ("Parlor".equals(category)) {
            mainBox.getChildren().addAll(
                createCategoryRow("Onsite Services", "Get pampered at your place.", "assests\\images\\pictures\\onsite.jpeg", e -> new ParlorCategoryView("Onsite").start(stage, category)),
                createCategoryRow("Parlor Visit", "Visit us for a full experience.", "assests\\images\\pictures\\parlour_visit.jpeg", e -> new ParlorCategoryView("Visit").start(stage, category))
            );
        } else if ("Fashion".equals(category)) {
            mainBox.getChildren().addAll(
                createCategoryRow("Boutique Style", "Trendy and unique wear.", "assests\\images\\pictures\\boutique.png", e -> new FashionCategoryView("Fashion", "Boutique").start(stage)),
                createCategoryRow("Tailored Clothes", "Perfect fit, just for you.", "assests\\images\\pictures\\tailoured.png", e -> new FashionCategoryView("Fashion", "Tailored").start(stage))
            );
        } else if ("Gifts".equals(category)) {
            mainBox.getChildren().addAll(
                createCategoryRow("Handmade Gifts", "Crafted with love.", "assests\\images\\pictures\\handmade.jpeg", e -> new GiftsAndCraftView("Gifts", "Handmade Gifts").start(stage, category)),
                createCategoryRow("Art & Painting", "Personalized creative pieces.", "assests\\images\\pictures\\painted.jpeg", e -> new GiftsAndCraftView("Gifts", "Art And Painting").start(stage, category))
            );
        } else if ("Bakery".equals(category)) {
            mainBox.getChildren().addAll(
                createCategoryRow("Cakes", "Delicious creamy cakes.", "assests\\images\\pictures\\cake.jpeg", e -> new BakeryCategoryView("Cakes").start(stage)),
                createCategoryRow("Pastries", "Sweet bites of joy.", "assests\\images\\pictures\\pastry.jpeg", e -> new BakeryCategoryView("Pastries").start(stage)),
                createCategoryRow("Cookies", "Soft and Crunchy.", "assests\\images\\pictures\\cookies.jpeg", e -> new BakeryCategoryView("Cookies").start(stage))
            );
        }

        Button backBtn = new Button("← Back to Explore");
        backBtn.setOnAction(e -> new Explore().start(stage));
        backBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setPrefWidth(150);
        backBtn.setAlignment(Pos.CENTER);
        mainBox.getChildren().add(backBtn);

        Scene scene = new Scene(mainBox, 800, 620);
        stage.setTitle(category + " Category View");
        stage.setScene(scene);
        stage.show();
    }

    private HBox createCategoryRow(String titleText, String descText, String imagePath, javafx.event.EventHandler<javafx.scene.input.MouseEvent> handler) {
        ImageView imageView = new ImageView(new Image(imagePath));
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setClip(new Circle(50, 50, 50));

        Text title = new Text(titleText);
        title.setFill(Color.BLACK);

        Text desc = new Text(descText);
        desc.setFill(Color.BLACK);

        VBox textBox = new VBox(title, desc);
        HBox row = new HBox(30, imageView, textBox);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setOnMouseClicked(handler);
        return row;
    }
}
