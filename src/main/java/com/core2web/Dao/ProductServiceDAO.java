package com.core2web.Dao;

import com.core2web.Model.ProductService;        

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceDAO {

    private static final String PROJECT_ID = "shopease-database";
    private static final String COLLECTION = "businessProducts";

    public List<ProductService> fetchAllProducts() {
        List<ProductService> productList = new ArrayList<>();

        try {
            URL url = new URL("https://firestore.googleapis.com/v1/projects/" + PROJECT_ID +
                    "/databases/(default)/documents/" + COLLECTION);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder json = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                json.append(inputLine);
            }
            in.close();

            String jsonString = json.toString();
            System.out.println("🔥 Raw JSON fetched from Firestore:\n" + jsonString);

            // Split individual document entries
            String[] entries = jsonString.split("\\{\\s*\"name\":");

            for (String entry : entries) {
                if (!entry.contains("fields")) continue;

                ProductService product = new ProductService();

                product.setCategory(getValue(entry, "category"));
                product.setSubcategory(getValue(entry, "subcategory"));
                product.setProduct(getValue(entry, "product"));
                product.setName(getValue(entry, "name"));
                product.setDescription(getValue(entry, "description"));
                product.setPrice(getValue(entry, "price"));
                product.setLocation(getValue(entry, "location"));

                System.out.println("✅ Product Parsed: " + product.getName() + " | " + product.getCategory() + " | " + product.getSubcategory());

                productList.add(product);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching products: " + e.getMessage());
        }

        return productList;
    }

    private String getValue(String entry, String fieldName) {
        int fieldIndex = entry.indexOf("\"" + fieldName + "\":");
        if (fieldIndex == -1) return "";

        int stringValueIndex = entry.indexOf("\"stringValue\":", fieldIndex);
        if (stringValueIndex == -1) return "";

        int valueStart = entry.indexOf("\"", stringValueIndex + 14) + 1;
        int valueEnd = entry.indexOf("\"", valueStart);
        if (valueStart == -1 || valueEnd == -1) return "";

        return entry.substring(valueStart, valueEnd);
    }
}
