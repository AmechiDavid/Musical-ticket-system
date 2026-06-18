/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// ============================================
// Booking.java
// ============================================
package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a complete booking/transaction for musical tickets.
 * Contains multiple tickets, customer information, and calculates total price.
 */
public class Booking {
    private int bookingId;
    private Musical musical;
    private Showtime showtime;
    private List<Ticket> tickets;
    private double totalPrice;
    private String bookingDate;
    private String customerName;
    private String customerEmail;
    
    /**
     * Constructor to create a new Booking object
     * @param bookingId Unique booking identifier
     * @param musical The musical being booked
     * @param showtime The specific showtime being booked
     */
    public Booking(int bookingId, Musical musical, Showtime showtime) {
        this.bookingId = bookingId;
        this.musical = musical;
        this.showtime = showtime;
        this.tickets = new ArrayList<>();
        this.bookingDate = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        this.totalPrice = 0.0;
    }
    
    /**
     * Adds a ticket to this booking and recalculates total price
     * @param ticket The ticket to add
     */
    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
        calculateTotalPrice();
    }
    
    /**
     * Calculates the total price of all tickets in this booking
     */
    private void calculateTotalPrice() {
        totalPrice = 0.0;
        for (Ticket ticket : tickets) {
            totalPrice += ticket.getPrice();
        }
    }
    
    /**
     * Generates a unique booking reference code
     * @return Booking reference string
     */
    public String generateBookingReference() {
        return "LMT" + bookingId + musical.getId() + showtime.getId();
    }
    
    // Getters and Setters
    public int getBookingId() { 
        return bookingId; 
    }
    
    public void setBookingId(int bookingId) { 
        this.bookingId = bookingId; 
    }
    
    public Musical getMusical() { 
        return musical; 
    }
    
    public void setMusical(Musical musical) { 
        this.musical = musical; 
    }
    
    public Showtime getShowtime() { 
        return showtime; 
    }
    
    public void setShowtime(Showtime showtime) { 
        this.showtime = showtime; 
    }
    
    public List<Ticket> getTickets() { 
        return tickets; 
    }
    
    public void setTickets(List<Ticket> tickets) { 
        this.tickets = tickets;
        calculateTotalPrice();
    }
    
    public double getTotalPrice() { 
        return totalPrice; 
    }
    
    public String getBookingDate() { 
        return bookingDate; 
    }
    
    public void setBookingDate(String bookingDate) { 
        this.bookingDate = bookingDate; 
    }
    
    public String getCustomerName() { 
        return customerName; 
    }
    
    public void setCustomerName(String name) { 
        this.customerName = name; 
    }
    
    public String getCustomerEmail() { 
        return customerEmail; 
    }
    
    public void setCustomerEmail(String email) { 
        this.customerEmail = email; 
    }
    
    /**
     * Gets the total number of tickets in this booking
     * @return Total ticket count
     */
    public int getTotalTickets() {
        return tickets.size();
    }
    
    /**
     * Gets the count of tickets of a specific type
     * @param type The ticket type to count
     * @return Number of tickets of the specified type
     */
    public int getTicketCountByType(Ticket.TicketType type) {
        int count = 0;
        for (Ticket ticket : tickets) {
            if (ticket.getType() == type) {
                count++;
            }
        }
        return count;
    }
    
    @Override
    public String toString() {
        return "Booking " + generateBookingReference() + " - " + 
               musical.getName() + " (" + tickets.size() + " tickets)";
    }
}

