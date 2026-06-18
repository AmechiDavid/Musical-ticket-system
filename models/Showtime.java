/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// ============================================
// Showtime.java
// ============================================
package models;

/**
 * Represents a specific show time for a musical.
 * Tracks date, time, and seat availability.
 */
public class Showtime {
    private int id;
    private int musicalId;
    private String date;  // Format: "2025-12-01"
    private String time;  // Format: "19:30"
    private int totalSeats;
    private int availableSeats;
    
    /**
     * Constructor to create a new Showtime object
     */
    public Showtime(int id, int musicalId, String date, String time, 
                    int totalSeats, int availableSeats) {
        this.id = id;
        this.musicalId = musicalId;
        this.date = date;
        this.time = time;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }
    
    // Getters and Setters
    public int getId() { 
        return id; 
    }
    
    public void setId(int id) { 
        this.id = id; 
    }
    
    public int getMusicalId() { 
        return musicalId; 
    }
    
    public void setMusicalId(int musicalId) { 
        this.musicalId = musicalId; 
    }
    
    public String getDate() { 
        return date; 
    }
    
    public void setDate(String date) { 
        this.date = date; 
    }
    
    public String getTime() { 
        return time; 
    }
    
    public void setTime(String time) { 
        this.time = time; 
    }
    
    public int getTotalSeats() { 
        return totalSeats; 
    }
    
    public void setTotalSeats(int totalSeats) { 
        this.totalSeats = totalSeats; 
    }
    
    public int getAvailableSeats() { 
        return availableSeats; 
    }
    
    public void setAvailableSeats(int availableSeats) { 
        this.availableSeats = availableSeats; 
    }
    
    /**
     * Checks if seats are available for this showtime
     * @return true if seats are available, false otherwise
     */
    public boolean isAvailable() {
        return availableSeats > 0;
    }
    
    /**
     * Reserves a specified number of seats
     * @param count Number of seats to reserve
     */
    public void reserveSeats(int count) {
        if (count <= availableSeats) {
            availableSeats -= count;
        }
    }
    
    @Override
    public String toString() {
        return date + " at " + time + " (" + availableSeats + " seats available)";
    }
}
