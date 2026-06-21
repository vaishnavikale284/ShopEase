package com.core2web.Model;

public class ClientProfile {
    private String name;
    private String email;
    private String phone;
    private String password;

    public ClientProfile(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public String toJson() {
        return "{ \"fields\": { " +
                "\"name\": {\"stringValue\": \"" + name + "\"}," +
                "\"email\": {\"stringValue\": \"" + email + "\"}," +
                "\"phone\": {\"stringValue\": \"" + phone + "\"}," +
                "\"password\": {\"stringValue\": \"" + password + "\"}" +
                "} }";
    }
}
