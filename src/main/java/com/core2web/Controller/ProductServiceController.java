package com.core2web.Controller;

import com.core2web.Model.ProductService;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ProductServiceController {

    private static final String PROJECT_ID = "shopease-database"; // ✅ your Firebase Project ID
    private static final String COLLECTION = "businessProducts";

    public boolean saveProduct(ProductService product) {
        try {
            URL url = new URL("https://firestore.googleapis.com/v1/projects/" + PROJECT_ID + "/databases/(default)/documents/" + COLLECTION);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonData =
                    // "{\n" +
                    // "  \"fields\": {\n" +
                    // "    \"name\": { \"stringValue\": \"" + product.getName() + "\" },\n" +
                    // "    \"description\": { \"stringValue\": \"" + product.getDescription() + "\" },\n" +
                    // "    \"price\": { \"stringValue\": \"" + product.getPrice() + "\" },\n" +
                    // "    \"location\": { \"stringValue\": \"" + product.getLocation() + "\" }\n" +
                    // "  }\n" +
                    // "}";
                    "{\n" +
                     "  \"fields\": {\n" +
                     "    \"category\": { \"stringValue\": \"" + product.getCategory() + "\" },\n" +
                     "    \"subcategory\": { \"stringValue\": \"" + product.getSubcategory() + "\" },\n" +
                     "    \"name\": { \"stringValue\": \"" + product.getName() + "\" },\n" +
                     "    \"description\": { \"stringValue\": \"" + product.getDescription() + "\" },\n" +
                     "    \"price\": { \"stringValue\": \"" + product.getPrice() + "\" },\n" +
                     "    \"location\": { \"stringValue\": \"" + product.getLocation() + "\" }\n" +
                     "  }\n" +
                     "}";
            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonData.getBytes());
                os.flush();
            }

            int responseCode = conn.getResponseCode();
            return responseCode == 200 || responseCode == 202;

        } catch (Exception e) {
            System.out.println("❌ Error saving product: " + e.getMessage());
            return false;
        }
    }
}
