package com.core2web.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Explore {

    public void start(Stage stage) {
        
        VBox foodBox = createIconBox("Food", "assests\\images\\icons\\food.jpeg", "Delight in Every Bite");
        VBox bakeryBox = createIconBox("Bakery", "assests\\images\\icons\\bakery.jpeg", "Freshly Baked Love");
        VBox parlorBox = createIconBox("Parlor", "assests\\images\\icons\\parlour.jpeg", "Glow & Style");
        VBox fashionBox = createIconBox("Fashion", "assests\\images\\icons\\fashion.jpeg", "Trendy & Stylish");
        VBox giftsBox = createIconBox("Gifts/Crafts", "assests\\images\\icons\\gifts&crafts.jpeg", "Thoughtful Creations");

        ((Button) bakeryBox.getChildren().get(0)).setOnAction(e -> 
            new Categories("Bakery").start(stage)); 
        ((Button) foodBox.getChildren().get(0)).setOnAction(e -> 
            new Categories("Food").start(stage));
        
        ((Button) parlorBox.getChildren().get(0)).setOnAction(e -> 
            new Categories("Parlor").start(stage));
        ((Button) fashionBox.getChildren().get(0)).setOnAction(e -> 
            new Categories("Fashion").start(stage));
        ((Button) giftsBox.getChildren().get(0)).setOnAction(e -> 
            new Categories("Gifts").start(stage));
          


        
        GridPane grid = new GridPane();
        grid.setHgap(40);
        grid.setVgap(30);
        grid.setPadding(new Insets(30));
        grid.setAlignment(Pos.TOP_CENTER);

        grid.add(bakeryBox, 0, 0);
        grid.add(foodBox, 1, 0);
        grid.add(parlorBox, 2, 0);
        grid.add(fashionBox, 0, 1);
        grid.add(giftsBox, 1, 1);

        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color:  #ba68c8;  -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setOnAction(e -> {
        ClientLogin clientLogin = new ClientLogin(stage);
        stage.setScene(clientLogin.getScene());
    });


        
        VBox outerBox = new VBox(15,grid,backBtn);
        outerBox.setAlignment(Pos.TOP_CENTER);
        outerBox.setStyle("-fx-background-color:  linear-gradient(to bottom right, #f5e9f5, #da70d6);");
        outerBox.setPadding(new Insets(20));

       
        ScrollPane scrollPane = new ScrollPane(outerBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-border-color: transparent;");

        

        Scene scene = new Scene(scrollPane, 800, 620);
        stage.setTitle("Explore Categories");
        stage.setScene(scene);
        stage.show();
    }

    
    private VBox createIconBox(String text, String imagePath, String description) {
        ImageView icon = new ImageView(new Image(imagePath));
        icon.setFitWidth(200);
        icon.setFitHeight(200);

        Button button = new Button(text, icon);
        button.setContentDisplay(ContentDisplay.TOP);
        button.setStyle("-fx-background-color: transparent; -fx-text-fill: black; -fx-font-size: 14px;");

        Text desc = new Text(description);
        desc.setFill(Color.BLACK);
        desc.setStyle("-fx-font-size: 13px;");

        VBox box = new VBox(5, button, desc);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}
