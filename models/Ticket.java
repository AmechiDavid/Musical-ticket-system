/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// ============================================
//Ticket.java
// ============================================
package models;

/**
 * Represents a single ticket for a musical show.
 * Supports different ticket types with different pricing.
 */
public class Ticket {
    private int id;
    private TicketType type;
    private double price;
    private int seatNumber;
    
    /**
     * Enum for different ticket types with their price multipliers
     */
    public enum TicketType {
        ADULT("Adult", 1.0),
        SENIOR("Senior", 0.8),
        STUDENT("Student", 0.7);
        
        private String displayName;
        private double priceMultiplier;
        
        TicketType(String displayName, double priceMultiplier) {
            this.displayName = displayName;
            this.priceMultiplier = priceMultiplier;
        }
        
        public String getDisplayName() { 
            return displayName; 
        }
        
        public double getPriceMultiplier() { 
            return priceMultiplier; 
        }
    }
    
    /**
     * Constructor to create a new Ticket object
     * @param id Ticket ID
     * @param type Type of ticket (ADULT, SENIOR, STUDENT)
     * @param basePrice Base price before type multiplier is applied
     * @param seatNumber Assigned seat number
     */
    public Ticket(int id, TicketType type, double basePrice, int seatNumber) {
        this.id = id;
        this.type = type;
        this.price = basePrice * type.getPriceMultiplier();
        this.seatNumber = seatNumber;
    }
    
    // Getters and Setters
    public int getId() { 
        return id; 
    }
    
    public void setId(int id) { 
        this.id = id; 
    }
    
    public TicketType getType() { 
        return type; 
    }
    
    public void setType(TicketType type) { 
        this.type = type; 
    }
    
    public double getPrice() { 
        return price; 
    }
    
    public void setPrice(double price) { 
        this.price = price; 
    }
    
    public int getSeatNumber() { 
        return seatNumber; 
    }
    
    public void setSeatNumber(int seatNumber) { 
        this.seatNumber = seatNumber; 
    }
    
    @Override
    public String toString() {
        return type.getDisplayName() + " Ticket - Seat " + seatNumber + " - £" + 
               String.format("%.2f", price);
    }
}

