
package com.core2web.View;

import com.core2web.Model.ProductService;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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
import java.util.ArrayList;
import java.util.List;

public class BakeryCategoryView {

    private String subCategory;

    public BakeryCategoryView(String subCategory) {
        this.subCategory = subCategory;
    }

    public void start(Stage stage) {
        stage.setTitle("Bakery Category View - " + subCategory);

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f5e9f5, #da70d6); ");

        Label title = new Label(subCategory);
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 30));
        title.setTextFill(Color.DARKSALMON);
        title.setAlignment(Pos.CENTER);
        root.getChildren().add(title);

        // Load static hardcoded images
        loadStaticImages(root, stage);

        // Load dynamic Firestore items
        loadDynamicProducts(root, stage);

        Button back = new Button("← Back");
        back.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-size: 14;");
        back.setOnAction(e -> {
            Categories categoryPage = new Categories("Bakery");
            categoryPage.start(stage);
        });
        root.getChildren().add(back);

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        Scene scene = new Scene(scrollPane, 800, 620);
        stage.setScene(scene);
        stage.show();
    }

    private void loadStaticImages(VBox root, Stage stage) {
        if (subCategory.equals("Cakes")) {
            root.getChildren().add(createItem("Chocolate Truffle", "/assests/images/bakery/choc cake.webp", 399, "Rich and moist chocolate cake", stage));
            root.getChildren().add(createItem("Red Velvet", "/assests/images/bakery/redvelvet.webp", 449, "Cream cheese frosted beauty", stage));
            root.getChildren().add(createItem("Fruit Cake", "/assests/images/bakery/vanila.jpg", 299, "Topped with fresh seasonal fruits", stage));
        } else if (subCategory.equals("Pastries")) {
            root.getChildren().add(createItem("Black Forest", "/assests/images/bakery/blackpastry.jpeg", 99, "Cherry & cream layered pastry", stage));
            root.getChildren().add(createItem("Blueberry Mousse", "/assests/images/bakery/strawpastry.webp", 119, "Smooth and tangy mousse", stage));
            root.getChildren().add(createItem("Butterscotch", "/assests/images/bakery/mango.jpg", 89, "Crunchy caramel delight", stage));
        } else if (subCategory.equals("Cookies")) {
            root.getChildren().add(createItem("Chocolate Chip", "/assests/images/bakery/chocochip.jpg", 59, "Classic soft baked cookies", stage));
            root.getChildren().add(createItem("Oatmeal Raisin", "/assests/images/bakery/ooatmeal.jpg", 49, "Healthy and chewy snack", stage));
            root.getChildren().add(createItem("Peanut Butter", "/assests/images/bakery/butter.jpeg", 69, "Nutty and rich", stage));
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
        priceLabel.setTextFill(Color.GREEN);

        Button cartBtn = new Button("Add to Cart");
        cartBtn.setStyle("-fx-background-color: #ff7f50; -fx-text-fill: white;");
        cartBtn.setOnAction(e -> {
            Cart.addItem(name, price);
            showAddedPopup(stage);
        });

        box.getChildren().addAll(image, nameLabel, descLabel, priceLabel, cartBtn);
        return box;
    }

    private void showAddedPopup(Stage stage) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Item Added");
        alert.setHeaderText(null);
        alert.setContentText("Item successfully added to cart.");

        javafx.scene.control.ButtonType goToCart = new javafx.scene.control.ButtonType("Go to Cart");
        javafx.scene.control.ButtonType ok = new javafx.scene.control.ButtonType("OK", javafx.scene.control.ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(goToCart, ok);

        java.util.Optional<javafx.scene.control.ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == goToCart) {
            new Cart().start(stage);
        }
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

        // Label separator = new Label("Business Uploaded Products ↓");
        // separator.setFont(Font.font("Verdana", FontWeight.BOLD, 18));
        // separator.setTextFill(Color.SADDLEBROWN);
        // separator.setPadding(new Insets(20, 0, 10, 0));
        // root.getChildren().add(separator);

      
        for (ProductService product : products) {
    if (product.getCategory().equalsIgnoreCase("Bakery") &&
        product.getSubcategory().equalsIgnoreCase(subCategory)) {

        // Use your static image for visual consistency
        // String imagePath = switch (subCategory) {
        //     case "Cakes" -> "/assests/images/bakery/choc cake.webp";
        //     case "Pastries" -> "/assests/images/bakery/blackpastry.jpeg";
        //     case "Cookies" -> "/assests/images/bakery/chocochip.jpg";
        //     default -> "/assests/images/bakery/velvet.webp"; // Fallback image
        // }; 

        String imagePath;
switch (subCategory) {
    case "Cakes":
        imagePath = "/assests/images/bakery/choc cake.webp";
        break;
    case "Pastries":
        imagePath = "/assests/images/bakery/blackpastry.jpeg";
        break;
    case "Cookies":
        imagePath = "/assests/images/bakery/chocochip.jpg";
        break;
    default:
        imagePath = "/assests/images/bakery/velvet.webp";
        break;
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
            String product = extract(doc, "product");
            String name = extractField(doc, "name");
            String desc = extractField(doc, "description");
            String price = extractField(doc, "price");
            String category = extractField(doc, "category");
            String subcategory = extractField(doc, "subcategory");
            String location = extractField(doc, "location");

            if (!name.isEmpty() && !category.isEmpty() && !subcategory.isEmpty()) {
                System.out.println("✔ Parsed → " + name + " | " + price + " | " + subcategory);
                productList.add(new ProductService(category, subcategory,product, name, desc, price, location));
            }
        }
    } catch (Exception e) {
        System.out.println("⚠ Error parsing products: " + e.getMessage());
    }

    System.out.println("📦 Total fetched products: " + productList.size());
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


    private String extract(String doc, String key) {
        try {
            String[] split = doc.split("\"" + key + "\":\\\"stringValue\\\":\\\"");
            if (split.length > 1) {
                return split[1].split("\\\"")[0];
            }
        } catch (Exception e) {
            System.out.println("⚠ Failed to extract key: " + key);
        }
        return "";
    }
}
