
package com.core2web.View;

import com.core2web.Controller.BusinessSignUpController;
import com.core2web.Model.BusinessProfile;
import com.core2web.View.BusinessLogin.InvalidCredentialsException;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class BusinessProfileSetup {
    private Scene scene;
    private Label errorLabel = new Label();
    BusinessSignUpController businessSignUpController = new BusinessSignUpController();

    public BusinessProfileSetup(Stage stage) {
        Label title = new Label("Business Profile Setup");
        title.setStyle("-fx-font-size:35");
        title.setTextFill(Color.BLACK);
         
        Text businessName = new Text("Business Name");
        businessName.setStyle("-fx-font-size:20");  
        businessName.setFill(Color.BLACK);

        TextField businessNameField = new TextField();
        businessNameField.setPromptText("Business Name");
        businessNameField.setMaxWidth(300);

        VBox businessNameBox = new VBox(10, businessName, businessNameField);
        businessNameBox.setStyle("-fx-max-width:300");


        Text ownerName = new Text("Owner Name");
        ownerName.setStyle("-fx-font-size:20"); 
        ownerName.setFill(Color.BLACK);

        TextField ownerNameField = new TextField();
        ownerNameField.setPromptText("Owner Name");
        ownerNameField.setMaxWidth(300);

        VBox ownerNameBox = new VBox(10, ownerName, ownerNameField);
        ownerNameBox.setStyle("-fx-max-width:300");

        Text emaill = new Text("Email");
        emaill.setStyle("-fx-font-size:20");
        emaill.setFill(Color.BLACK);

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");
        emailField.setMaxWidth(300);

        VBox emailBox = new VBox(10, emaill, emailField);
        emailBox.setStyle("-fx-max-width:300");

        Text pass = new Text("Password");
        pass.setStyle("-fx-font-size:20");
        pass.setFill(Color.BLACK);

         
        TextField passField = new TextField();
        passField.setPromptText("Enter Password");
        passField.setMaxWidth(300);

        VBox passBox = new VBox(10, pass, passField);
        passBox.setStyle("-fx-max-width:300");

        Text phoneNumber = new Text("Phone Number");
        phoneNumber.setStyle("-fx-font-size:20");
        phoneNumber.setFill(Color.BLACK);


        TextField phoneNumberField = new TextField();
        phoneNumberField.setPromptText("Phone Number");
        phoneNumberField.setMaxWidth(300);

        VBox phoneNumberBox = new VBox(10, phoneNumber, phoneNumberField);
        phoneNumberBox.setStyle("-fx-max-width:300");

        Text description = new Text("Business Description");
        description.setStyle("-fx-font-size:20");
        description.setFill(Color.BLACK);

        TextArea descriptionField = new TextArea();
        descriptionField.setPromptText("Business Description");
        descriptionField.setMaxWidth(300);

        VBox descriptionBox = new VBox(10, description, descriptionField);
        descriptionBox.setStyle("-fx-max-width:300");

        errorLabel.setStyle("-fx-text-fill: red;");
        Label statusLabel = new Label();

        Button continueBtn = new Button("Continue");
        continueBtn.setStyle("-fx-background-color:   rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        continueBtn.setPrefWidth(150);

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setPrefWidth(150);

        backBtn.setOnAction(e -> {
            BusinessLogin businessLogin = new BusinessLogin(stage);
            stage.setScene(businessLogin.getScene());
        });

        continueBtn.setOnAction(e -> {
            try {
                String email = emailField.getText();
                String password = passField.getText();

                if (email.isEmpty() || password.isEmpty()) {
                    throw new InvalidCredentialsException("Email and Password cannot be empty.");
                }

                boolean success = businessSignUpController.signUp(email, password);
                statusLabel.setText(success ? "SignUp successful!" : "SignUp Failed");

                if (success) {
                    BusinessProfile profile = new BusinessProfile(
                        businessNameField.getText(),
                        ownerNameField.getText(),
                        email,
                        phoneNumberField.getText(),
                        descriptionField.getText()
                    );

                    boolean stored = businessSignUpController.storeBusinessProfile(profile);
                    if (stored) {
                        BusinessDashboard dashboard = new BusinessDashboard(stage);
                        stage.setScene(dashboard.getScene());
                    } else {
                        errorLabel.setText("Failed to store business profile.");
                    }
                } else {
                    errorLabel.setText("SignUp failed. Check credentials.");
                }

            } catch (InvalidCredentialsException ex) {
                errorLabel.setText(ex.getMessage());
            }
        });

        VBox layout = new VBox(10, title,businessNameBox,ownerNameBox,emailBox,passBox,phoneNumberBox,descriptionBox, errorLabel, statusLabel, continueBtn, backBtn);
        layout.setStyle("-fx-alignment : center; -fx-background-color :  linear-gradient(to bottom right, #e3f2fd, #90caf9);");
        layout.setAlignment(Pos.CENTER);
        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}
