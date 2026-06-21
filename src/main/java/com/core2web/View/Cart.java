package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
//import com.core2web.Util.Session;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

// import com.core2web.util.Session;

public class Cart {

    private static List<CartItem> items = new ArrayList<>();

    public static void addItem(String name, double price) {
        for (CartItem item : items) {
            if (item.getName().equals(name)) {
                item.incrementQuantity();
                return;
            }
        }
        items.add(new CartItem(name, price));
    }

    public static List<CartItem> getItems() {
        return items;
    }

    public void start(Stage stage) {
        VBox box = new VBox(20);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(25));
        box.setStyle("-fx-background-color: linear-gradient(to bottom right, #f5e9f5, #da70d6); ");

        Label title = new Label("🛒 Your Cart");
        title.setStyle("-fx-font-size: 20px; -fx-text-fill: #333; -fx-font-weight: bold;");
        box.getChildren().add(title);

        VBox itemContainer = new VBox(10);
        itemContainer.setPadding(new Insets(10));
        refreshItemContainer(itemContainer);

        // Customization input
        TextField customization = new TextField();
        customization.setPromptText("Enter custom request");
        customization.setStyle("-fx-padding: 8; -fx-border-color: #ccc; -fx-border-radius: 5; -fx-background-radius: 5;");

        // Delivery date input
        TextField deliveryDate = new TextField();
        deliveryDate.setPromptText("Enter delivery date (e.g., 2025-07-25)");
        deliveryDate.setStyle("-fx-padding: 8; -fx-border-color: #ccc; -fx-border-radius: 5; -fx-background-radius: 5;");

        // Pay Now button
        Button payBtn = new Button("Pay Now");
        payBtn.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        payBtn.setPrefWidth(150);
        payBtn.setAlignment(Pos.CENTER);

        payBtn.setOnAction(e -> {
            double totalAmount = 0;
            for (CartItem item : items) {
                totalAmount += item.getTotalPrice();
            }

            saveOrderToFirestore(items, customization.getText(), deliveryDate.getText());

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Payment");
            alert.setHeaderText(null);
            alert.setContentText("✅ Order Placed!\nTotal Amount: ₹" + totalAmount);
            alert.show();

            items.clear(); // clear cart
            start(stage); // refresh
        });

        // Back button
        Button backBtn = new Button("Back to Explore");
        backBtn.setStyle("-fx-background-color:  #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setPrefWidth(150);
        backBtn.setAlignment(Pos.CENTER);

        backBtn.setOnAction(e -> new Explore().start(stage));

        box.getChildren().addAll(itemContainer, customization, deliveryDate, payBtn, backBtn);

        Scene scene = new Scene(box, 800, 620);
        stage.setTitle("Cart");
        stage.setScene(scene);
        stage.show();
    }

    private void refreshItemContainer(VBox container) {
        container.getChildren().clear();
        for (CartItem item : items) {
            HBox row = new HBox(10);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setStyle("-fx-background-color: #fff; -fx-padding: 10; -fx-background-radius: 5;");
            row.setPrefWidth(600);

            Label nameLabel = new Label(item.getName());
            nameLabel.setPrefWidth(150);

            Button minus = new Button("-");
            Button plus = new Button("+");
            Label quantityLabel = new Label(String.valueOf(item.getQuantity()));

            minus.setOnAction(e -> {
                item.decrementQuantity();
                if (item.getQuantity() == 0) {
                    items.remove(item);
                }
                refreshItemContainer(container);
            });

            plus.setOnAction(e -> {
                item.incrementQuantity();
                refreshItemContainer(container);
            });

            Label priceLabel = new Label("₹" + item.getTotalPrice());

            Button removeBtn = new Button("Remove");
            removeBtn.setStyle("-fx-text-fill: red;");
            removeBtn.setOnAction(e -> {
                items.remove(item);
                refreshItemContainer(container);
            });

            row.getChildren().addAll(nameLabel, minus, quantityLabel, plus, priceLabel, removeBtn);
            container.getChildren().add(row);
        }

        if (items.isEmpty()) {
            Label empty = new Label("Your cart is empty.");
            empty.setStyle("-fx-text-fill: gray; -fx-font-size: 14px;");
            container.getChildren().add(empty);
        }
    }

    //✅ Firestore Order Save Logic
    private void saveOrderToFirestore(List<CartItem> cartItems, String customizationText, String deliveryDate) {
        try {
            for (CartItem item : cartItems) {
                String orderJson = "{\n" +
                        "  \"fields\": {\n" +
                        "    \"name\": { \"stringValue\": \"" + item.getName() + "\" },\n" +
                        "    \"price\": { \"stringValue\": \"" + item.getPrice() + "\" },\n" +
                        "    \"quantity\": { \"stringValue\": \"" + item.getQuantity() + "\" },\n" +
                        "    \"customization\": { \"stringValue\": \"" + customizationText + "\" },\n" +
                        "    \"deliveryDate\": { \"stringValue\": \"" + deliveryDate + "\" }\n" +
                        "  }\n" +
                        "}";
                    

                URL url = new URL("https://firestore.googleapis.com/v1/projects/shopease-database\r\n" + //
                                        "/databases/(default)/documents/orders");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setDoOutput(true);

                try (OutputStream os = conn.getOutputStream()) {
                    byte[] input = orderJson.getBytes("utf-8");
                    os.write(input, 0, input.length);
                }

                int code = conn.getResponseCode();
                System.out.println("📤 Order upload response code: " + code);
            }
        } catch (Exception ex) {
            System.out.println("⚠ Failed to upload order: " + ex.getMessage());
        }
    }

    
             

    // Inner class
    public static class CartItem {
        private String name;
        private double price;
        private int quantity;

        public CartItem(String name, double price) {
            this.name = name;
            this.price = price;
            this.quantity = 1;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void incrementQuantity() {
            this.quantity++;
        }

        public void decrementQuantity() {
            this.quantity--;
        }

        public double getTotalPrice() {
            return price * quantity;
        }

        @Override
        public String toString() {
            return name + " x" + quantity + " - ₹" + getTotalPrice();
        }
    }
}
