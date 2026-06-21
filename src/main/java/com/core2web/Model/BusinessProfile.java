package com.core2web.Model;

public class BusinessProfile {
    private String businessName;
    private String ownerName;
    private String email;
    private String phone;
    private String description;

    public BusinessProfile(String businessName, String ownerName, String email, String phone, String description) {
        this.businessName = businessName;
        this.ownerName = ownerName;
        this.email = email;
        this.phone = phone;
        this.description = description;
    }

    public String toJson() {
        return "{\n" +
               "  \"fields\": {\n" +
               "    \"businessName\": {\"stringValue\": \"" + businessName + "\"},\n" +
               "    \"ownerName\": {\"stringValue\": \"" + ownerName + "\"},\n" +
               "    \"email\": {\"stringValue\": \"" + email + "\"},\n" +
               "    \"phone\": {\"stringValue\": \"" + phone + "\"},\n" +
               "    \"description\": {\"stringValue\": \"" + description + "\"}\n" +
               "  }\n" +
               "}";
    }
}
