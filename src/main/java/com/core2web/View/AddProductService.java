/*package com.core2web.View;

import com.core2web.Controller.ProductServiceController;
//import com.core2web.DAO.ProductServiceDAO;
import com.core2web.Model.ProductService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AddProductService {
    private Scene scene;

    public AddProductService(Stage stage) {

        Label title = new Label("Add Product/Service");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);
        
        Text categoryName = new Text("Category");
        categoryName.setStyle("-fx-font-size:20");
        categoryName.setFill(Color.BLACK);

        TextField categoryNameField = new TextField();
        categoryNameField.setPromptText("Category, e.g., Bakery");
        categoryNameField.setMaxWidth(300);
    
        VBox categoryBox = new VBox(10, categoryName, categoryNameField);
        categoryBox.setStyle("-fx-max-width:300");

        Text subcategoryName = new Text("Sub-Category");
        subcategoryName.setStyle("-fx-font-size:20");
        subcategoryName.setFill(Color.BLACK);

        TextField subcategoryNameField = new TextField();
        subcategoryNameField.setPromptText("Sub Category, e.g., Cakes");
        subcategoryNameField.setMaxWidth(300);
    
        VBox subcategoryBox = new VBox(10, subcategoryName, subcategoryNameField);
        subcategoryBox.setStyle("-fx-max-width:300");
         
       
        Text productName = new Text("Product Name");
        productName.setStyle("-fx-font-size:20");
        productName.setFill(Color.BLACK);

        TextField productNameField = new TextField();
        productNameField.setPromptText("Product Name, e.g., Chocolate cake");
        productNameField.setMaxWidth(300);
    
        VBox productBox = new VBox(10, productName, productNameField);
        productBox.setStyle("-fx-max-width:300");




        Text businesstName = new Text("Business Name");
        businesstName.setStyle("-fx-font-size:20");
        businesstName.setFill(Color.BLACK);

        TextField businesstNameField = new TextField();
        businesstNameField.setPromptText("Business Name");
        businesstNameField.setMaxWidth(300);
    
        VBox businessBox = new VBox(10, businesstName, businesstNameField);
        businessBox.setStyle("-fx-max-width:300");


        Text description = new Text("Description");
        description.setStyle("-fx-font-size:20");
        description.setFill(Color.BLACK);

        TextArea descriptionField = new TextArea();
        descriptionField.setPromptText("Description");
        descriptionField.setMaxWidth(300);

        VBox descriptionBox = new VBox(10, description, descriptionField);
        descriptionBox.setStyle("-fx-max-width:300");

        Text priceText = new Text("Price");
        priceText.setStyle("-fx-font-size:20");
        priceText.setFill(Color.BLACK);

        TextField priceField = new TextField();
        priceField.setPromptText("Price");
        priceField.setMaxWidth(300);

        VBox priceBox = new VBox(10, priceText, priceField);
        priceBox.setStyle("-fx-max-width:300");

        Text locationText = new Text("Location");
        locationText.setStyle("-fx-font-size:20");  
        locationText.setFill(Color.BLACK);

        TextField locationField = new TextField();
        locationField.setPromptText("Location");
        locationField.setMaxWidth(300);

        VBox locationBox = new VBox(10, locationText, locationField);
        locationBox.setStyle("-fx-max-width:300");

        Button uploadBtn = new Button("Upload Photo");
        uploadBtn.setPrefHeight(50);
        uploadBtn.setPrefWidth(200);
        uploadBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");


        Button saveBtn = new Button("Save");
        saveBtn.setPrefHeight(50);
        saveBtn.setPrefWidth(200);
        saveBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button backBtn = new Button("Back");
        backBtn.setPrefHeight(50);
        backBtn.setPrefWidth(200);
        backBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        backBtn.setOnAction(e -> {
            BusinessDashboard dashboard = new BusinessDashboard(stage);
            stage.setScene(dashboard.getScene());
        });

        // Save button functionality
        saveBtn.setOnAction(e -> {
            
           // String name = productnameField.getText();
            String category = categoryNameField.getText();
            String subcategory = subcategoryNameField.getText();
            String productNameValue = productNameField.getText();
            String businessName = businesstNameField.getText();

            String desc = descriptionField.getText();
            String price = priceField.getText();
            String location = locationField.getText();

            ProductService product = new ProductService(category, subcategory, productNameValue, businessName, desc, price, location);
            ProductServiceController controller = new ProductServiceController();
            boolean success = controller.saveProduct(product);

            Alert alert = new Alert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR);
            alert.setContentText(success ? "✅ Product saved!" : "❌ Failed to save product.");
            alert.show();
        });                   

        VBox layout = new VBox(10, title,categoryBox,subcategoryBox,productBox,businessBox, descriptionBox, priceBox,locationBox, uploadBtn, saveBtn, backBtn);
        layout.setStyle("-fx-alignment : center; -fx-background-color : linear-gradient(to bottom right, #e3f2fd, #90caf9);");
        layout.setAlignment(Pos.CENTER);
        scene = new Scene(layout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}
*/

package com.core2web.View;

import com.core2web.Controller.ProductServiceController;
import com.core2web.Model.ProductService;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AddProductService {
    private Scene scene;

    public AddProductService(Stage stage) {

        Label title = new Label("Add Product/Service");
        title.setFont(Font.font("Arial", 36));
        title.setTextFill(Color.BLACK);

        Text categoryName = new Text("Category");
        categoryName.setStyle("-fx-font-size:20");
        categoryName.setFill(Color.BLACK);

        TextField categoryNameField = new TextField();
        categoryNameField.setPromptText("Category, e.g., Bakery");
        categoryNameField.setMaxWidth(300);

        VBox categoryBox = new VBox(10, categoryName, categoryNameField);
        categoryBox.setStyle("-fx-max-width:300");

        Text subcategoryName = new Text("Sub-Category");
        subcategoryName.setStyle("-fx-font-size:20");
        subcategoryName.setFill(Color.BLACK);

        TextField subcategoryNameField = new TextField();
        subcategoryNameField.setPromptText("Sub Category, e.g., Cakes");
        subcategoryNameField.setMaxWidth(300);

        VBox subcategoryBox = new VBox(10, subcategoryName, subcategoryNameField);
        subcategoryBox.setStyle("-fx-max-width:300");

        Text productName = new Text("Product Name");
        productName.setStyle("-fx-font-size:20");
        productName.setFill(Color.BLACK);

        TextField productNameField = new TextField();
        productNameField.setPromptText("Product Name, e.g., Chocolate cake");
        productNameField.setMaxWidth(300);

        VBox productBox = new VBox(10, productName, productNameField);
        productBox.setStyle("-fx-max-width:300");

        Text businesstName = new Text("Business Name");
        businesstName.setStyle("-fx-font-size:20");
        businesstName.setFill(Color.BLACK);

        TextField businesstNameField = new TextField();
        businesstNameField.setPromptText("Business Name");
        businesstNameField.setMaxWidth(300);

        VBox businessBox = new VBox(10, businesstName, businesstNameField);
        businessBox.setStyle("-fx-max-width:300");

        Text description = new Text("Description");
        description.setStyle("-fx-font-size:20");
        description.setFill(Color.BLACK);

        TextArea descriptionField = new TextArea();
        descriptionField.setPromptText("Description");
        descriptionField.setMaxWidth(300);

        VBox descriptionBox = new VBox(10, description, descriptionField);
        descriptionBox.setStyle("-fx-max-width:300");

        Text priceText = new Text("Price");
        priceText.setStyle("-fx-font-size:20");
        priceText.setFill(Color.BLACK);

        TextField priceField = new TextField();
        priceField.setPromptText("Price");
        priceField.setMaxWidth(300);

        VBox priceBox = new VBox(10, priceText, priceField);
        priceBox.setStyle("-fx-max-width:300");

        Text locationText = new Text("Location");
        locationText.setStyle("-fx-font-size:20");
        locationText.setFill(Color.BLACK);

        TextField locationField = new TextField();
        locationField.setPromptText("Location");
        locationField.setMaxWidth(300);

        VBox locationBox = new VBox(10, locationText, locationField);
        locationBox.setStyle("-fx-max-width:300");

        Button uploadBtn = new Button("Upload Photo");
        uploadBtn.setPrefHeight(50);
        uploadBtn.setPrefWidth(200);
        uploadBtn.setStyle("-fx-background-color: rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button saveBtn = new Button("Save");
        saveBtn.setPrefHeight(50);
        saveBtn.setPrefWidth(200);
        saveBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        Button backBtn = new Button("Back");
        backBtn.setPrefHeight(50);
        backBtn.setPrefWidth(200);
        backBtn.setStyle("-fx-background-color:  rgba(79, 135, 194, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20;");

        backBtn.setOnAction(e -> {
            BusinessDashboard dashboard = new BusinessDashboard(stage);
            stage.setScene(dashboard.getScene());
        });

        saveBtn.setOnAction(e -> {
            String category = categoryNameField.getText();
            String subcategory = subcategoryNameField.getText();
            String productNameValue = productNameField.getText();
            String businessName = businesstNameField.getText();
            String desc = descriptionField.getText();
            String price = priceField.getText();
            String location = locationField.getText();

            ProductService product = new ProductService(category, subcategory, productNameValue, businessName, desc, price, location);
            ProductServiceController controller = new ProductServiceController();
            boolean success = controller.saveProduct(product);

            Alert alert = new Alert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR);
            alert.setContentText(success ? "✅ Product saved!" : "❌ Failed to save product.");
            alert.show();
        });

        VBox contentBox = new VBox(10, title, categoryBox, subcategoryBox, productBox, businessBox, descriptionBox, priceBox, locationBox, uploadBtn, saveBtn, backBtn);
        contentBox.setAlignment(Pos.CENTER);

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        VBox mainLayout = new VBox(scrollPane);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setStyle("-fx-alignment: center; -fx-background-color: linear-gradient(to bottom right, #e3f2fd, #90caf9);");

        scene = new Scene(mainLayout, 800, 620);
    }

    public Scene getScene() {
        return scene;
    }
}
