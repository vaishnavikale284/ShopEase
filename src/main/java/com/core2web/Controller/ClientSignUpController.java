package com.core2web.Controller;

import com.core2web.Model.ClientProfile;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ClientSignUpController {

    public boolean signUp(String email, String password) {
        // Dummy sign-up logic (replace with Firebase Auth REST if needed)
        return true;
    }

    public boolean storeClientProfile(ClientProfile profile) {
        try {
            String projectId = "shopease-database";  
            String urlStr = "https://firestore.googleapis.com/v1/projects/" 
                          + projectId + "/databases/(default)/documents/clientProfiles";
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


