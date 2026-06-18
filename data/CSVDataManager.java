/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author amech
 */
import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all CSV file operations for the application.
 * Handles loading and saving of musicals, showtimes, and booking receipts.
 */
public class CSVDataManager {
    private static final String MUSICALS_FILE = "data/musicals.csv";
    private static final String SHOWTIMES_FILE = "data/showtimes.csv";
    private static final String BOOKINGS_FOLDER = "data/receipts/";
    
    /**
     * Loads all musicals from the CSV file
     * @return List of Musical objects
     */
    public List<Musical> loadMusicals() {
        List<Musical> musicals = new ArrayList<>();
        
        File file = new File(MUSICALS_FILE);
        System.out.println("Looking for musicals file at: " + file.getAbsolutePath());
        
        if (!file.exists()) {
            System.err.println("ERROR: Musicals file not found! Creating it now...");
            createSampleData();
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(MUSICALS_FILE))) {
            String line;
            boolean firstLine = true;
            int lineNumber = 0;
            
            while ((line = br.readLine()) != null) {
                lineNumber++;
                
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
                String[] data = line.split(",");
                System.out.println("Line " + lineNumber + " has " + data.length + " fields");
                
                if (data.length >= 7) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        String venue = data[2].trim();
                        String runtime = data[3].trim();
                        double price = Double.parseDouble(data[4].trim());
                        String emoji = data[5].trim();
                        String[] categories = data[6].split(";");
                        String ageRestriction = data.length > 7 ? data[7].trim() : "No restriction";
                        
                        // CRITICAL: Read imageFileName from column 9 (index 8)
                        String imageFileName = data.length > 8 ? data[8].trim() : "";
                        
                        System.out.println("  - Name: " + name);
                        System.out.println("  - Image: " + imageFileName);
                        
                        Musical musical = new Musical(id, name, venue, runtime, price, 
                                                     emoji, categories, ageRestriction, imageFileName);
                        musicals.add(musical);
                        
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing line " + lineNumber + ": " + e.getMessage());
                    }
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading musicals: " + e.getMessage());
        }
        
        return musicals;
    }
    
    /**
     * Loads all showtimes from the CSV file
     * @return List of Showtime objects
     */
    public List<Showtime> loadShowtimes() {
        List<Showtime> showtimes = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(SHOWTIMES_FILE))) {
            String line;
            boolean firstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                
                String[] data = line.split(",");
                if (data.length >= 6) {
                    int id = Integer.parseInt(data[0].trim());
                    int musicalId = Integer.parseInt(data[1].trim());
                    String date = data[2].trim();
                    String time = data[3].trim();
                    int totalSeats = Integer.parseInt(data[4].trim());
                    int availableSeats = Integer.parseInt(data[5].trim());
                    
                    Showtime showtime = new Showtime(id, musicalId, date, time, 
                                                     totalSeats, availableSeats);
                    showtimes.add(showtime);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading showtimes: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing showtime data: " + e.getMessage());
        }
        
        return showtimes;
    }
    
    /**
     * Saves showtimes back to CSV file (updates after booking)
     * @param showtimes List of Showtime objects to save
     */
    public void saveShowtimes(List<Showtime> showtimes) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(SHOWTIMES_FILE))) {
            pw.println("id,musical_id,date,time,total_seats,available_seats");
            
            for (Showtime showtime : showtimes) {
                pw.printf("%d,%d,%s,%s,%d,%d%n",
                    showtime.getId(),
                    showtime.getMusicalId(),
                    showtime.getDate(),
                    showtime.getTime(),
                    showtime.getTotalSeats(),
                    showtime.getAvailableSeats()
                );
            }
        } catch (IOException e) {
            System.err.println("Error saving showtimes: " + e.getMessage());
        }
    }
    
    /**
     * Saves a booking receipt as a text file
     * @param booking The Booking object to save
     */
    public void saveReceipt(Booking booking) {
        String filename = BOOKINGS_FOLDER + "receipt_" + 
                         booking.generateBookingReference() + ".txt";
        
        try {
            // Create directory if it doesn't exist
            File directory = new File(BOOKINGS_FOLDER);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            
            // Receipt header
            pw.println("╔════════════════════════════════════════════════════════╗");
            pw.println("║         LONDON MUSICAL TICKETS - RECEIPT              ║");
            pw.println("╚════════════════════════════════════════════════════════╝");
            pw.println();
            
            // Booking details
            pw.println("Booking Reference: " + booking.generateBookingReference());
            pw.println("Booking Date: " + booking.getBookingDate());
            pw.println("Customer Name: " + booking.getCustomerName());
            pw.println("Customer Email: " + booking.getCustomerEmail());
            pw.println();
            
            // Musical details
            pw.println("─────────────────────────────────────────────────────────");
            pw.println("SHOW DETAILS");
            pw.println("─────────────────────────────────────────────────────────");
            pw.println("Musical: " + booking.getMusical().getName());
            pw.println("Venue: " + booking.getMusical().getVenue());
            pw.println("Date: " + booking.getShowtime().getDate());
            pw.println("Time: " + booking.getShowtime().getTime());
            pw.println("Runtime: " + booking.getMusical().getRuntime());
            pw.println();
            
            // Ticket details
            pw.println("─────────────────────────────────────────────────────────");
            pw.println("TICKETS");
            pw.println("─────────────────────────────────────────────────────────");
            
            int adultCount = booking.getTicketCountByType(Ticket.TicketType.ADULT);
            int seniorCount = booking.getTicketCountByType(Ticket.TicketType.SENIOR);
            int studentCount = booking.getTicketCountByType(Ticket.TicketType.STUDENT);
            
            if (adultCount > 0) {
                pw.printf("%d x Adult Ticket(s)%n", adultCount);
            }
            if (seniorCount > 0) {
                pw.printf("%d x Senior Ticket(s)%n", seniorCount);
            }
            if (studentCount > 0) {
                pw.printf("%d x Student Ticket(s)%n", studentCount);
            }
            
            pw.println();
            pw.println("Seats: ");
            for (Ticket ticket : booking.getTickets()) {
                pw.println("  - Seat " + ticket.getSeatNumber() + 
                          " (" + ticket.getType().getDisplayName() + ")");
            }
            pw.println();
            
            // Price breakdown
            pw.println("─────────────────────────────────────────────────────────");
            pw.println("PAYMENT SUMMARY");
            pw.println("─────────────────────────────────────────────────────────");
            
            for (Ticket ticket : booking.getTickets()) {
                pw.printf("%s Ticket (Seat %d): £%.2f%n",
                    ticket.getType().getDisplayName(),
                    ticket.getSeatNumber(),
                    ticket.getPrice()
                );
            }
            
            pw.println();
            pw.printf("TOTAL: £%.2f%n", booking.getTotalPrice());
            pw.println();
            
            // Footer
            pw.println("═════════════════════════════════════════════════════════");
            pw.println("Thank you for choosing London Musical Tickets!");
            pw.println("Please arrive 15 minutes before the show starts.");
            pw.println("═════════════════════════════════════════════════════════");
            
            pw.close();
            
            System.out.println("Receipt saved: " + filename);
            
        } catch (IOException e) {
            System.err.println("Error saving receipt: " + e.getMessage());
        }
    }
    
    /**
     * Creates sample CSV files with demo data if they don't exist
     */
    public void createSampleData() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }
        
        File receiptsDir = new File(BOOKINGS_FOLDER);
        if (!receiptsDir.exists()) {
            receiptsDir.mkdirs();
        }
        
        // Create musicals.csv if it doesn't exist
        File musicalsFile = new File(MUSICALS_FILE);
        if (!musicalsFile.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(MUSICALS_FILE))) {
                pw.println("id,name,venue,runtime,base_price,emoji,categories,age_restriction,image_file");
                pw.println("1,The Lion King,Lyceum Theatre,2h 30m,45.00,🦁,Disney;Family;Award-Winning,Children under 3 not permitted,lion_king.png");
                pw.println("2,Frozen,Theatre Royal Drury Lane,2h 15m,52.00,❄️,Disney;Family;Musicals,Suitable for ages 6+,frozen.png");
                pw.println("3,Les Misérables,Sondheim Theatre,2h 50m,38.00,🎭,Classic;Drama;Award-Winning,No restriction,les_miserables.png");
                pw.println("4,The Phantom of the Opera,His Majesty's Theatre,2h 30m,42.00,👻,Classic;Romance;Musicals,No restriction,phantom.png");
                pw.println("5,Hamilton,Victoria Palace Theatre,2h 45m,68.00,🎵,Modern;Hip-Hop;Award-Winning,No restriction,hamilton.png");
                pw.println("6,Wicked,Apollo Victoria Theatre,2h 45m,55.00,🧙,Fantasy;Musical;Family,No restriction,wicked.png");
                pw.println("7,Mamma Mia!,Novello Theatre,2h 30m,35.00,🎤,Modern;ABBA;Feel-Good,No restriction,mamma_mia.png");
                pw.println("8,The Book of Mormon,Prince of Wales Theatre,2h 30m,48.00,📖,Comedy;Modern;Satire,Ages 16+,book_of_mormon.png");
                System.out.println("Created sample musicals.csv file");
            } catch (IOException e) {
                System.err.println("Error creating musicals.csv: " + e.getMessage());
            }
        }
        
        // Create showtimes.csv if it doesn't exist
        File showtimesFile = new File(SHOWTIMES_FILE);
        if (!showtimesFile.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(SHOWTIMES_FILE))) {
                pw.println("id,musical_id,date,time,total_seats,available_seats");
                pw.println("1,1,2025-11-15,19:30,150,45");
                pw.println("2,1,2025-11-16,14:00,150,82");
                pw.println("3,1,2025-11-16,19:30,150,18");
                pw.println("4,1,2025-11-17,14:00,150,95");
                pw.println("5,2,2025-11-15,19:30,180,92");
                pw.println("6,2,2025-11-16,14:00,180,125");
                pw.println("7,2,2025-11-17,19:30,180,64");
                pw.println("8,3,2025-11-15,19:30,200,156");
                pw.println("9,3,2025-11-16,14:00,200,178");
                pw.println("10,3,2025-11-17,19:30,200,89");
                pw.println("11,4,2025-11-16,19:30,170,88");
                pw.println("12,4,2025-11-17,14:00,170,132");
                pw.println("13,5,2025-11-18,19:30,160,42");
                pw.println("14,5,2025-11-19,14:00,160,78");
                pw.println("15,6,2025-11-15,19:30,190,102");
                pw.println("16,6,2025-11-16,14:00,190,145");
                pw.println("17,7,2025-11-17,19:30,140,67");
                pw.println("18,8,2025-11-18,19:30,130,38");
                System.out.println("Created sample showtimes.csv file");
            } catch (IOException e) {
                System.err.println("Error creating showtimes.csv: " + e.getMessage());
            }
        }
    }
}
