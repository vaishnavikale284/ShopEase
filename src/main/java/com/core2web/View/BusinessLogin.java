
package com.core2web.View;

import com.core2web.Controller.BusinessSignInController;
import com.core2web.Controller.BusinessSignUpController;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class BusinessLogin {
    private Scene scene;
    private Label errorLabel = new Label();
    private Label lb =new Label();
    BusinessSignInController businessController = new BusinessSignInController();
    BusinessSignUpController businessSignUpController= new BusinessSignUpController();

    public BusinessLogin(Stage stage) {
        // Load logo image
        ImageView imageView = new ImageView(new Image("assests\\images\\logo.jpg")); 
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setClip(new Circle(50, 50, 50)); 

        // Title
        Label title = new Label("Business Login");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);

        VBox logoAndTitle = new VBox(10, imageView, title);
        logoAndTitle.setAlignment(Pos.CENTER);

        // Username
        Text email1 = new Text("Email");
        email1.setStyle("-fx-font-size:20");
        email1.setFill(Color.BLACK);

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(300);

        VBox emailVBox = new VBox(10, email1,emailField);
        emailVBox.setStyle("-fx-max-width : 300");

        // Password
        Text passwordText = new Text("Password");
        passwordText.setStyle("-fx-font-size:20");
        passwordText.setFill(Color.BLACK);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(300);
        
        VBox passwordVBox = new VBox(10, passwordText,passwordField);
        passwordVBox.setStyle("-fx-max-width : 300");
        
        errorLabel.setStyle("-fx-text-fill: red;");

        // Buttons
        Button signInBtn = new Button("Sign In");
        signInBtn.setPrefWidth(150);
        signInBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1);; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        
        Button signUpBtn = new Button("Sign Up");
        signUpBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        signUpBtn.setPrefWidth(150);
        //Label lb1 = new Label();
        signUpBtn.setPrefWidth(150);

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");
        backBtn.setPrefWidth(150);

        

        signInBtn.setOnAction(e -> {
            try {
                String email = emailField.getText();
                String password = passwordField.getText();
                if(email.isEmpty() || password.isEmpty()) {
                    throw new InvalidCredentialsException("Email and Password cannot be empty.");
                }  
                errorLabel.setText("");

                ValidCredentials(email, password);
                boolean success=businessController.signInWithEmailAndPassword(email,password);
                lb.setText(success ?"Login successful!": "Login Failed");
                if (success== true) {
                    
                    BusinessDashboard dashboard = new BusinessDashboard(stage);
                    stage.setScene(dashboard.getScene());
                } else {
                    errorLabel.setText("Login Failed. Please check your credentials.");
                }  
                
               
            } catch (InvalidCredentialsException ex) {
                errorLabel.setText(ex.getMessage());
            }
        });

        signUpBtn.setOnAction(e -> {
            
                
                BusinessProfileSetup setup = new BusinessProfileSetup(stage);
                stage.setScene(setup.getScene());
        
              
            
        });
         backBtn.setOnAction(e -> {
           System.out.println("Back button clicked"); 
           HomePage homePage = new HomePage();
           homePage.start(stage);
           stage.setScene(homePage.getScene());
     });



        VBox layout = new VBox(20, logoAndTitle, emailVBox,passwordVBox, errorLabel, signInBtn, signUpBtn,backBtn, lb);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e3f2fd, #90caf9);");
        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }

    static class InvalidCredentialsException extends Exception {
        public InvalidCredentialsException(String message) {
            super(message);
        }
    }

    private void ValidCredentials(String username, String password) throws InvalidCredentialsException {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidCredentialsException("Username cannot be empty.");
        }
        if (password == null || password.length() < 6) {
            throw new InvalidCredentialsException("Password must be at least 6 characters.");
        }
    }
}
