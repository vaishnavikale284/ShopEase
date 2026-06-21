/*package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BusinessDashboard {
    private Scene scene;

    public BusinessDashboard(Stage stage) {
        // Title label
        Label title = new Label("Business Dashboard");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);
        title.setPadding(new Insets(40, 0, 20, 0)); // Top, Right, Bottom, Left padding
        title.setAlignment(Pos.TOP_CENTER);

        // Buttons
        Button addProductBtn = new Button("Add Product/Service");
        addProductBtn.setPrefWidth(200);
        addProductBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1);  -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button viewOrdersBtn = new Button("View Orders");
        viewOrdersBtn.setPrefWidth(200);
        viewOrdersBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1);-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button paymentDetailsBtn = new Button("Payment Details");
        paymentDetailsBtn.setPrefWidth(200);
        paymentDetailsBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");


        Button logoutBtn = new Button("Logout");
        logoutBtn.setPrefWidth(200);
        logoutBtn.setAlignment(Pos.CENTER);
        logoutBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1);-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        // Button Styling (optional for uniform width)
        for (Button btn : new Button[]{addProductBtn, viewOrdersBtn, paymentDetailsBtn, logoutBtn}) {
            btn.setPrefWidth(200);
        }

        // Button Actions
        addProductBtn.setOnAction(e -> {
            AddProductService addProduct = new AddProductService(stage);
            stage.setScene(addProduct.getScene());
        });

        viewOrdersBtn.setOnAction(e -> {
            ViewOrders viewOrders = new ViewOrders(stage);
            stage.setScene(viewOrders.getScene());
        });

        paymentDetailsBtn.setOnAction(e -> {
            PaymentDetails paymentDetails = new PaymentDetails(stage);
            stage.setScene(paymentDetails.getScene());
        });

        logoutBtn.setOnAction(e -> {
            BusinessLogin loginScreen = new BusinessLogin(stage);
            stage.setScene(loginScreen.getScene());
        });

        // VBox to hold buttons
        VBox buttonBox = new VBox(30, addProductBtn, viewOrdersBtn, paymentDetailsBtn, logoutBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(50, 0, 20, 0));

        // Main VBox to hold title and buttons
        VBox layout = new VBox(30, title, buttonBox); // spacing between title and buttons
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(50));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f2fd, #90caf9);");

        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}

*/

/*package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BusinessDashboard {
    private Scene scene;

    public BusinessDashboard(Stage stage) {
        // Title label
        Label title = new Label("Business Dashboard");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);
        title.setPadding(new Insets(20, 0, 20, 0));
        title.setAlignment(Pos.CENTER);

        // Logout Button at Top Left
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        logoutBtn.setOnMouseEntered(e -> logoutBtn.setStyle("-fx-background-color: #5c6bc0; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        logoutBtn.setOnMouseExited(e -> logoutBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        logoutBtn.setOnAction(e -> {
            BusinessLogin loginScreen = new BusinessLogin(stage);
            stage.setScene(loginScreen.getScene());
        });

        HBox logoutBox = new HBox(logoutBtn);
        logoutBox.setAlignment(Pos.TOP_LEFT);
        logoutBox.setPadding(new Insets(20, 0, 0, 20));

        // Create Buttons
        Button addProductBtn = createStyledButton("Add Product/Service");
        Button viewOrdersBtn = createStyledButton("View Orders");
        Button paymentDetailsBtn = createStyledButton("Payment Details");

        // Load Icons
        ImageView addIcon = new ImageView(new Image("assests\\Dashboard_images\\addProduct.jpeg", 80, 80, true, true));
        ImageView ordersIcon = new ImageView(new Image("assests\\Dashboard_images\\viewOrders.png", 80, 80, true, true));
        ImageView paymentIcon = new ImageView(new Image("assests\\Dashboard_images\\payment.jpeg", 80, 80, true, true));

        // VBox with Icon + Button
        VBox addBox = new VBox(10, addIcon, addProductBtn);
        VBox ordersBox = new VBox(10, ordersIcon, viewOrdersBtn);
        VBox paymentBox = new VBox(10, paymentIcon, paymentDetailsBtn);
        for (VBox box : new VBox[]{addBox, ordersBox, paymentBox}) {
            box.setAlignment(Pos.CENTER);
        }

        // Navigation Logic
        addProductBtn.setOnAction(e -> {
            AddProductService addProduct = new AddProductService(stage);
            stage.setScene(addProduct.getScene());
        });

        viewOrdersBtn.setOnAction(e -> {
            ViewOrders viewOrders = new ViewOrders(stage);
            stage.setScene(viewOrders.getScene());
        });

        paymentDetailsBtn.setOnAction(e -> {
            PaymentDetails paymentDetails = new PaymentDetails(stage);
            stage.setScene(paymentDetails.getScene());
        });

        // Horizontal Button Row
        HBox buttonRow = new HBox(60, addBox, ordersBox, paymentBox);
        buttonRow.setAlignment(Pos.CENTER);
        buttonRow.setPadding(new Insets(30, 0, 40, 0));

        // Main Layout
        VBox layout = new VBox(20, logoutBox, title, buttonRow);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f2fd, #90caf9);");
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(10));

        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }

    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #5c6bc0; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        return btn;
    }
}
*/



package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class BusinessDashboard {
    private Scene scene;

    public BusinessDashboard(Stage stage) {
        // Title label
        Label title = new Label("Business Dashboard");
        title.setFont(Font.font("Arial", 40));
        title.setTextFill(Color.web("#0D47A1"));
        title.setPadding(new Insets(10, 0, 20, 0));
        title.setAlignment(Pos.CENTER);

        // Logout Button at Top Left
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle(getButtonStyle());
        setHoverEffect(logoutBtn);
        logoutBtn.setOnAction(e -> {
            BusinessLogin loginScreen = new BusinessLogin(stage);
            stage.setScene(loginScreen.getScene());
        });

        HBox logoutBox = new HBox(logoutBtn);
        logoutBox.setAlignment(Pos.TOP_LEFT);
        logoutBox.setPadding(new Insets(20, 0, 0, 20));

        // Buttons
        Button addProductBtn = createStyledButton("Add Product/Service");
        Button viewOrdersBtn = createStyledButton("View Orders");
        Button paymentDetailsBtn = createStyledButton("Payment Details");

        // Icons
        ImageView addIcon = new ImageView(new Image("assests\\Dashboard_images\\addProduct.jpeg", 90, 90, true, true));
        ImageView ordersIcon = new ImageView(new Image("assests\\Dashboard_images\\viewOrders.png", 90, 90, true, true));
        ImageView paymentIcon = new ImageView(new Image("assests\\Dashboard_images\\payment.jpeg", 90, 90, true, true));

        // Cards for icon + button
        VBox addCard = createCard(addIcon, addProductBtn);
        VBox ordersCard = createCard(ordersIcon, viewOrdersBtn);
        VBox paymentCard = createCard(paymentIcon, paymentDetailsBtn);

        // Navigation
        addProductBtn.setOnAction(e -> {
            AddProductService addProduct = new AddProductService(stage);
            stage.setScene(addProduct.getScene());
        });

        viewOrdersBtn.setOnAction(e -> {
            ViewOrders viewOrders = new ViewOrders(stage);
            stage.setScene(viewOrders.getScene());
        });

        paymentDetailsBtn.setOnAction(e -> {
            PaymentDetails paymentDetails = new PaymentDetails(stage);
            stage.setScene(paymentDetails.getScene());
        });

        // Button row
        HBox buttonRow = new HBox(40, addCard, ordersCard, paymentCard);
        buttonRow.setAlignment(Pos.CENTER);
        buttonRow.setPadding(new Insets(30, 0, 40, 0));

        // Layout
        VBox layout = new VBox(10, logoutBox, title, buttonRow);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #E3F2FD, #BBDEFB);");
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(10));

        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }

    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setPrefHeight(40);
        btn.setFont(Font.font("Arial", 15));
        btn.setStyle(getButtonStyle());
        setHoverEffect(btn);
        return btn;
    }

    private String getButtonStyle() {
        return "-fx-background-color: linear-gradient(to right, #1976D2, #0D47A1);"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 12;"
                + "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 3, 0.0, 0, 1);";
    }

    private void setHoverEffect(Button btn) {
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: linear-gradient(to right, #1565C0, #0D47A1);"
                        + "-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 12;"
                        + "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.25), 4, 0.0, 0, 2);"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(getButtonStyle()));
    }

    private VBox createCard(ImageView icon, Button button) {
        VBox card = new VBox(15, icon, button);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefWidth(200);
        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 16;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0.1, 0, 4);"
                        + "-fx-border-color: #B3E5FC;"
                        + "-fx-border-radius: 16;"
        );
        return card;
    }
}


