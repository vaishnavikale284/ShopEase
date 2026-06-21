package com.core2web.View;

import com.core2web.Model.ProductService;
import javafx.geometry.Insets;
// import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

public class MealCategoryView {

    private final String subCategory;
    private final String mealType;

    public MealCategoryView(String mealType, String subCategory) {
        this.subCategory = subCategory;
        this.mealType = mealType;
    }

    public void start(Stage stage) {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #F9F9F9;");

        Label title = new Label(subCategory + " Meals");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 30));
        title.setTextFill(Color.DARKOLIVEGREEN);
        root.getChildren().add(title);

        loadStaticImages(root, stage);
        loadDynamicProducts(root, stage);

        Button back = new Button("← Back");
        back.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        back.setOnAction(e -> new Categories(mealType).start(stage));

        root.getChildren().add(back);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        Scene scene = new Scene(scrollPane, 800, 620);
        stage.setScene(scene);
        stage.show();
    }

    private void loadStaticImages(VBox root, Stage stage) {
        if (subCategory.equals("Special")) {
            root.getChildren().add(createItem("Puranpoli", "/assests/images/food/1.jpg", 199, "Spicy grilled paneer", stage));
            root.getChildren().add(createItem("Daal Baati", "/assests/images/food/2.jpg", 249, "Creamy and rich", stage));
            root.getChildren().add(createItem("Mutton Biryani", "/assests/images/food/3.jpg", 299, "Flavorful Hyderabadi biryani", stage));
        } else if (subCategory.equals("Regular")) {
            root.getChildren().add(createItem("Chicken Curry", "/assests/images/food/Chicken-Curry.jpg", 149, "Home-style simple food", stage));
            root.getChildren().add(createItem("Chole Bhature", "/assests/images/food/chole bhature.jpg", 99, "Comfort food combo", stage));
            root.getChildren().add(createItem("Paneer Tikka", "/assests/images/food/Paneer-Tikka.jpg", 89, "Light everyday food", stage));
        } else if (subCategory.equals("Box")) {
            root.getChildren().add(createItem("Office Lunch Box", "/assests/images/food/NI boxmeal.png", 179, "Balanced and packed food", stage));
            root.getChildren().add(createItem("Mini Combo Box", "/assests/images/food/SI boxmeal.jpg", 129, "Compact and tasty", stage));
            root.getChildren().add(createItem("Student Saver Box", "/assests/images/food/Noodles.jpg", 109, "Budget friendly", stage));
        }
    }

    private VBox createItem(String name, String imagePath, double price, String description, Stage stage) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        box.setMaxWidth(600);

        ImageView image = new ImageView(new Image(imagePath));
        image.setFitWidth(150);
        image.setFitHeight(100);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 16));

        Label descLabel = new Label(description);
        descLabel.setWrapText(true);

        Label priceLabel = new Label("Price: ₹" + price);
        priceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        priceLabel.setTextFill(Color.DARKGREEN);

        Button cartBtn = new Button("Add to Cart");
        cartBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        cartBtn.setOnAction(e -> {
            Cart.addItem(name, price);
            showAddedPopup(stage);
        });

        box.getChildren().addAll(image, nameLabel, descLabel, priceLabel, cartBtn);
        return box;
    }

    private void loadDynamicProducts(VBox root, Stage stage) {
        try {
            URL url = new URL("https://firestore.googleapis.com/v1/projects/shopease-database/databases/(default)/documents/businessProducts");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            String json = response.toString();
            List<ProductService> products = parseProductJson(json);

            for (ProductService product : products) {
                if (product.getCategory().equalsIgnoreCase("Meals") &&
                    product.getSubcategory().equalsIgnoreCase(subCategory)) {

                    String imagePath = "/assests/images/food/default.jpg";
                    if (subCategory.equals("Special")) {
                        imagePath = "/assests/images/food/1.jpg";
                    } else if (subCategory.equals("Regular")) {
                        imagePath = "/assests/images/food/Chicken-Curry.jpg";
                    } else if (subCategory.equals("Box")) {
                        imagePath = "/assests/images/food/NI boxmeal.png";
                    }

                    VBox itemBox = createItem(
                        product.getName(),
                        imagePath,
                        Double.parseDouble(product.getPrice()),
                        product.getDescription(),
                        stage
                    );

                    root.getChildren().add(itemBox);
                }
            }

        } catch (Exception e) {
            System.out.println("⚠ Failed to fetch dynamic products: " + e.getMessage());
        }
    }

    private List<ProductService> parseProductJson(String json) {
        List<ProductService> productList = new ArrayList<>();
        try {
            String[] docs = json.split("\\{\\s*\"name\"\\s*:\\s*\"projects/");
            for (String doc : docs) {
                if (!doc.contains("\"fields\"")) continue;
                String product = extractField(doc, "product");
                String name = extractField(doc, "name");
                String desc = extractField(doc, "description");
                String price = extractField(doc, "price");
                String category = extractField(doc, "category");
                String subcategory = extractField(doc, "subcategory");
                String location = extractField(doc, "location");

                if (!name.isEmpty() && !category.isEmpty() && !subcategory.isEmpty()) {
                    productList.add(new ProductService(category, subcategory, product, name, desc, price, location));
                }
            }
        } catch (Exception e) {
            System.out.println("⚠ Error parsing products: " + e.getMessage());
        }
        return productList;
    }

    private String extractField(String doc, String key) {
        try {
            String[] parts = doc.split("\"" + key + "\"\\s*:\\s*\\{\\s*\"stringValue\"\\s*:\\s*\"");
            if (parts.length > 1) {
                return parts[1].split("\"")[0];
            }
        } catch (Exception e) {
            System.out.println("⚠ Failed to extract: " + key);
        }
        return "";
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
