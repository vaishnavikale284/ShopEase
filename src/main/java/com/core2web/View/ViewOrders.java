package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;        
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;         

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
                                       
public class ViewOrders {
    private Scene scene;

    public ViewOrders(Stage stage) {
        Label title = new Label("View Orders");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);

        GridPane ordersGrid = new GridPane();
        ordersGrid.setVgap(10);
        ordersGrid.setHgap(20);
        ordersGrid.setPadding(new Insets(20));
        ordersGrid.setAlignment(Pos.CENTER);

        // Table headers
        Label nameHeader = createHeaderLabel("Product");
        Label priceHeader = createHeaderLabel("Price");
        Label customHeader = createHeaderLabel("Customization");
        Label dateHeader = createHeaderLabel("Delivery Date");

        ordersGrid.add(nameHeader, 0, 0);
        ordersGrid.add(priceHeader, 1, 0);
        ordersGrid.add(customHeader, 2, 0);
        ordersGrid.add(dateHeader, 3, 0);

        // Load orders from Firestore
        List<OrderData> orders = fetchOrdersFromFirestore();
        if (orders.isEmpty()) {
            Label noOrders = new Label("No orders found.");
            noOrders.setTextFill(Color.BLACK);
            noOrders.setFont(Font.font(16));
            ordersGrid.add(noOrders, 0, 1, 4, 1);
        } else {
            int row = 1;
            for (OrderData order : orders) {
                ordersGrid.add(createCellLabel(order.name), 0, row);
                ordersGrid.add(createCellLabel("₹" + order.price), 1, row);
                ordersGrid.add(createCellLabel(order.customization), 2, row);
                ordersGrid.add(createCellLabel(order.deliveryDate), 3, row);
                row++;
            }
        }

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        backBtn.setOnAction(e -> {
            BusinessDashboard dashboard = new BusinessDashboard(stage);
            stage.setScene(dashboard.getScene());
        });

        VBox layout = new VBox(20, title, ordersGrid, backBtn);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f2fd, #90caf9);");

        scene = new Scene(layout, 800, 620);
    }

    private Label createHeaderLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 18));
        label.setTextFill(Color.DARKBLUE);
        return label;
    }

    private Label createCellLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 14));
        label.setTextFill(Color.BLACK);
        return label;
    }

    private List<OrderData> fetchOrdersFromFirestore() {
        List<OrderData> orders = new ArrayList<>();
        try {
            String projectId = "shopease-database";      //shopease-84d9a
            URL url = new URL("https://firestore.googleapis.com/v1/projects/" + projectId + "/databases/(default)/documents/orders");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
            reader.close();

            String response = json.toString();

            String[] docs = response.split("\"documents\":");
            if (docs.length > 1) {
                String[] entries = docs[1].split("\\{\\s*\"name\"");
                for (String entry : entries) {
                    if (entry.contains("fields")) {
                        String name = extractValue(entry, "name");
                        String price = extractValue(entry, "price");
                        String customization = extractValue(entry, "customization");
                        String deliveryDate = extractValue(entry, "deliveryDate");
                        orders.add(new OrderData(name, price, customization, deliveryDate));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }

    private String extractValue(String json, String key) {
        String keyPattern = "\"" + key + "\":\\s*\\{[^}]*\"stringValue\":\\s*\"([^\"]*)\"";
        return json.matches(".*" + keyPattern + ".*")
                ? json.replaceAll(".*" + keyPattern + ".*", "$1")
                : "N/A";
    }

    public Scene getScene() {
        return scene;
    }

    // Inner class for cleaner data handling
    private static class OrderData {
        String name, price, customization, deliveryDate;

        public OrderData(String name, String price, String customization, String deliveryDate) {
            this.name = name;
            this.price = price;
            this.customization = customization;
            this.deliveryDate = deliveryDate;
        }
    }
}

