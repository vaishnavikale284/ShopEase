
package com.core2web.View;

import com.core2web.Controller.ClientSignUpController;
import com.core2web.Model.ClientProfile;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ClientProfileSetup {
    private Scene scene;
    private Label errorLabel = new Label();
    ClientSignUpController clientSignUpController = new ClientSignUpController();

    public ClientProfileSetup(Stage stage) {
        Label title = new Label("Account Settings");
        title.setStyle("-fx-font-size:35");
        title.setTextFill(Color.BLACK);

        Text clientName = new Text("Name");
        clientName.setStyle("-fx-font-size:15");
        clientName.setFill(Color.BLACK);

        TextField clientNameField = new TextField();
        clientNameField.setPromptText("Client Name");
        clientNameField.setStyle("-fx-max-width:300");

        VBox clientNameVBox = new VBox(10, clientName, clientNameField);
        clientNameVBox.setStyle("-fx-max-width : 300");

        Text emailLabel = new Text("Email");
        emailLabel.setStyle("-fx-font-size:15");
        emailLabel.setFill(Color.BLACK);

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email");
        emailField.setStyle("-fx-max-width:300");
        VBox emailVBox = new VBox(10, emailLabel, emailField);
        emailVBox.setStyle("-fx-max-width : 300");

        Text passLabel = new Text("Password");
        passLabel.setStyle("-fx-font-size:15");
        passLabel.setFill(Color.BLACK);

        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter Password");
        passField.setStyle("-fx-max-width:300");
        VBox passVBox = new VBox(10, passLabel, passField);
        passVBox.setStyle("-fx-max-width : 300");

        Text phoneLabel = new Text("Phone Number");
        phoneLabel.setStyle("-fx-font-size:15");
        phoneLabel.setFill(Color.BLACK);

        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter Phone Number");
        phoneField.setStyle("-fx-max-width:300");
        VBox phoneVBox = new VBox(10, phoneLabel, phoneField);
        phoneVBox.setStyle("-fx-max-width : 300");
            

        Button continueBtn = new Button("Continue");
        continueBtn.setPrefWidth(150);
        continueBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button backBtn = new Button("Back");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");


        continueBtn.setStyle("-fx-font-size:15");
        backBtn.setStyle("-fx-max-width:100");
        continueBtn.setOnAction(e ->{
            Explore explore = new Explore();
            explore.start(stage);
        });

        backBtn.setOnAction(e -> {
            ClientLogin clientLogin = new ClientLogin(stage);
            stage.setScene(clientLogin.getScene());
        });

        continueBtn.setOnAction(e -> {
            String name = clientNameField.getText();
            String email = emailField.getText();
            String password = passField.getText();
            String phone = phoneField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Email and Password cannot be empty.");
                return;
            }

            boolean success = clientSignUpController.signUp(email, password);

            if (success) {
                ClientProfile profile = new ClientProfile(name, email, phone, password);
                boolean stored = clientSignUpController.storeClientProfile(profile);

                if (stored) {
                    Explore explore = new Explore();
                    explore.start(stage);
                } else {
                    errorLabel.setText("Error storing client data.");
                }
            } else {
                errorLabel.setText("Signup failed.");
            }
        });

        VBox layout = new VBox(10, title, clientNameVBox,emailVBox,passVBox,phoneVBox, errorLabel, continueBtn, backBtn);
        layout.setStyle("-fx-alignment:center; -fx-background-color:  linear-gradient(to bottom right, #f5e9f5, #da70d6);");
        layout.setAlignment(Pos.CENTER);

        errorLabel.setStyle("-fx-text-fill:red;");
        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}
