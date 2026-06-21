package com.core2web.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ClientLogin {
    
    private Scene scene;
    private Label errorLabel = new Label();

    public ClientLogin(Stage primaryStage) {

        ImageView logo = new ImageView(new Image("assests\\images\\logo.jpg"));
        logo.setFitHeight(100);
        logo.setPreserveRatio(true);

        Text emailText = new Text("Email:");
        emailText.setFill(Color.BLACK);
        emailText.setStyle("-fx-fontsize : 30");

        TextField emailField = new TextField();
        emailField.setStyle("-fx-max-width : 300;");
        emailField.setPromptText("Email");
        
        VBox emailVBox = new VBox(10, emailText,emailField);
        emailVBox.setStyle("-fx-max-width : 300");


        Text passwordText = new Text("Password:");
        passwordText.setFill(Color.BLACK);
        passwordText.setStyle("-fx-fontsize : 30");

        PasswordField passwordField = new PasswordField();
        passwordField.setStyle("-fx-max-width : 300;");
        passwordField.setPromptText("Password");
        
        VBox passwordVBox = new VBox(10, passwordText,passwordField);
        passwordVBox.setStyle("-fx-max-width : 300");

        errorLabel.setStyle("-fx-text-fill: red;");

        Button loginBtn = new Button("Login");
        loginBtn.setPrefWidth(150);
        loginBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button signupBtn = new Button("Sign Up");
        signupBtn.setPrefWidth(150);
        signupBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        Button backBtn = new Button("Back to Home");
        backBtn.setPrefWidth(150);
        backBtn.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button exploeButton = new Button("Explore");
        exploeButton.setPrefWidth(150);
        exploeButton.setStyle("-fx-background-color: #ba68c8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        exploeButton.setOnAction(e -> {
            new Explore().start(primaryStage); // Navigate to Explore view
        });

        loginBtn.setOnAction(e -> {
            String email = emailField.getText();
            String password = passwordField.getText();
            errorLabel.setText(""); 
            try {
                validateLogin(email, password);
                new Explore().start(primaryStage); 
            } catch (InvalidCredentialsException ex) {
                errorLabel.setText(ex.getMessage()); 
            }
        });

        signupBtn.setOnAction(e -> {
            //new Explore().start(primaryStage);
            ClientProfileSetup profileSetup = new ClientProfileSetup(primaryStage);
            primaryStage.setScene(profileSetup.getScene());
        });

        backBtn.setOnAction(e -> {
            HomePage homePage = new HomePage();
            homePage.start(primaryStage);
            primaryStage.setScene(homePage.getScene());
        }); 

        VBox root = new VBox(10);
        root.setStyle("-fx-alignment : center; -fx-background-color : linear-gradient(to bottom right, #f5e9f5, #da70d6); ");
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        

        if (logo != null) root.getChildren().add(logo);
        root.getChildren().addAll(
                emailVBox,
                passwordVBox,
                loginBtn, signupBtn,backBtn,exploeButton,
                errorLabel
        );

        scene = new Scene(root, 800, 620);
        // primaryStage.setTitle("Login or Signup");
        // primaryStage.setScene(scene);
        // primaryStage.show();
    }

    static class InvalidCredentialsException extends Exception {
        public InvalidCredentialsException(String message) {
            super(message);
        }
    }

    private void validateLogin(String email, String password) throws InvalidCredentialsException {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidCredentialsException("Email cannot be empty.");
        }
        if (password == null || password.length() < 6) {
            throw new InvalidCredentialsException("Password must be at least 6 characters.");
        }
        
    }

    public Scene getScene() {
        return scene;
    }

    // public static void main(String[] args) {
    //     launch(args);
    // }

}

