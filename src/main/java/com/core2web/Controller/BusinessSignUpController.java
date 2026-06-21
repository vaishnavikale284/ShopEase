/*package com.core2web.Controller;

import com.core2web.Model.BusinessProfile;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;


public class BusinessSignUpController {

    public boolean signUp(String email, String password) {
        // Dummy sign-up success (replace with actual Firebase Auth REST if needed)
        return true;
    }

    public boolean storeBusinessProfile(BusinessProfile profile) {
        try {
            String projectId = "shopease-database";  // Replace with your project ID
            String urlStr = "https://firestore.googleapis.com/v1/projects/" + projectId + "/databases/(default)/documents/businessProfiles";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            String json = profile.toJson();
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            return conn.getResponseCode() == 200 || conn.getResponseCode() == 202;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
*/


package com.core2web.Controller;

import com.core2web.Model.BusinessProfile;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class BusinessSignUpController {

    private final String API_KEY = "AIzaSyD5rNpgGClIOgRGOAcBv0cPbWKSJzpBZIQ";  // 🔁 Replace with your actual Firebase Web API Key

    // Sign up user with email & password using Firebase Auth REST API
    public boolean signUp(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                "{ \"email\": \"%s\", \"password\": \"%s\", \"returnSecureToken\": true }",
                email, password
            );

            OutputStream os = conn.getOutputStream();
            os.write(payload.getBytes());
            os.flush();

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                // ✅ Sign-up successful
                return true;
            } else {
                // 🔍 Debug response
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
                System.out.println("Sign-up error: " + response.toString());
                return false;
            }

        } catch (Exception e) {
            System.out.println("⚠ Sign-up failed: " + e.getMessage());
            return false;
        }
    }

    // Store profile in Firestore
    public boolean storeBusinessProfile(BusinessProfile profile) {
        try {
            String projectId = "shopease-database";  // Replace with your actual Firebase project ID
            String urlStr = "https://firestore.googleapis.com/v1/projects/" + projectId + "/databases/(default)/documents/businessProfiles";
            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            String json = profile.toJson();
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            return conn.getResponseCode() == 200 || conn.getResponseCode() == 202;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
