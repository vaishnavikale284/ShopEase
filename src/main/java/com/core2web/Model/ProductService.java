package com.core2web.Model;

public class ProductService {
    private String category;
    private String subcategory;
    private String name;
    private String description;
    private String price;
    private String location;

    public ProductService() {
        // No-arg constructor for manual setting via setters
    }

    public ProductService(String category, String subcategory,String product ,String name, String description, String price, String location) {
        this.category = category;
        this.subcategory = subcategory;
        this.name = product;
        this.name = name;
        this.description = description;
        this.price = price;
        this.location = location;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSubcategory() { return subcategory; }
    public void setSubcategory(String subcategory) { this.subcategory = subcategory; }

    public String getProduct() { return name; }
    public void setProduct(String product) { this.name = product; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
