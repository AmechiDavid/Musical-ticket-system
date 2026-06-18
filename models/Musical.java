/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author amech
 */
// ============================================
// Musical.java
// ============================================

/**
 * Represents a musical show in the West End.
 * Contains information about the show including name, venue, runtime, and pricing.
 */

public class Musical {
    private int id;
    private String name;
    private String venue;
    private String runtime;
    private double basePrice;
    private String emoji;
    private String[] categories;
    private String ageRestriction;
    private String imageFileName;
    
    //CONSTRUCTOR with 9 parameters
    public Musical(int id, String name, String venue, String runtime, 
                   double basePrice, String emoji, String[] categories, 
                   String ageRestriction, String imageFileName) {
        this.id = id;
        this.name = name;
        this.venue = venue;
        this.runtime = runtime;
        this.basePrice = basePrice;
        this.emoji = emoji;
        this.categories = categories;
        this.ageRestriction = ageRestriction;
        this.imageFileName = imageFileName;
    }
    
    //getters and setters 
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    
    public String getRuntime() { return runtime; }
    public void setRuntime(String runtime) { this.runtime = runtime; }
    
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    
    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }
    
    public String[] getCategories() { return categories; }
    public void setCategories(String[] categories) { this.categories = categories; }
    
    public String getAgeRestriction() { return ageRestriction; }
    public void setAgeRestriction(String ageRestriction) { 
        this.ageRestriction = ageRestriction; 
    }
    
    public String getImageFileName() { 
        return imageFileName; 
    }
    
    public void setImageFileName(String imageFileName) { 
        this.imageFileName = imageFileName; 
    }
    
    @Override
    public String toString() {
        return name + " - " + venue;
    }
}
