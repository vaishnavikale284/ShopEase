package com.core2web.View;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PaymentDetails {
    private Scene scene;

    public PaymentDetails(Stage stage) {
        Label title = new Label("Payment Details");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);

        Label totalEarnings = new Label("Total Earnings: ₹0");
        totalEarnings.setStyle("fx-max-width:150");
        totalEarnings.setStyle("-fx-font-size:20");
        Label pendingPayment = new Label("Pending Payments: ₹0");
        pendingPayment.setStyle("-fx-max-width:150");
        pendingPayment.setStyle("-fx-font-size:20");
        Label completedPayment = new Label("Completed Payments: ₹0");
        completedPayment.setStyle("-fx-max-width:150");
        completedPayment.setStyle("-fx-font-size:20");

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setPrefWidth(150);
        backBtn.setOnAction(e -> {
            BusinessDashboard dashboard = new BusinessDashboard(stage);
            stage.setScene(dashboard.getScene());
        });

        VBox layout = new VBox(15, title, totalEarnings, pendingPayment, completedPayment, backBtn);
        layout.setStyle("-fx-alignment : center; -fx-background-color : linear-gradient(to bottom right, #e3f2fd, #90caf9); ");
        layout.setStyle("-fx-spacing:10");
        layout.setAlignment(Pos.CENTER);
        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}

 

