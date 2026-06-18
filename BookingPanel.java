/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// ============================================
// BOOKING PANEL - Complete ticket booking interface
// ============================================

import models.*;
import data.*;
import gui.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import gui.AudioPlayer;

public class BookingPanel extends JPanel {
    private MainFrame mainFrame;
    private CSVDataManager dataManager;
    private Musical currentMusical;
    private Showtime currentShowtime;
    
    // Ticket counters
    private int adultCount = 0;
    private int seniorCount = 0;
    private int studentCount = 0;
    
    // UI Components
    private JLabel adultCountLabel;
    private JLabel seniorCountLabel;
    private JLabel studentCountLabel;
    private JLabel totalPriceLabel;
    private JPanel orderSummaryPanel;
    private Set<Integer> selectedSeats;
    private JPanel seatsGridPanel;
    private List<JButton> seatButtons;
    
    // Customer info
    private StyledTextField nameField;
    private StyledTextField emailField;
    
    public BookingPanel(MainFrame mainFrame, CSVDataManager dataManager) {
        this.mainFrame = mainFrame;
        this.dataManager = dataManager;
        this.selectedSeats = new HashSet<>();
        this.seatButtons = new ArrayList<>();
        
        setLayout(new BorderLayout());
        setBackground(ThemeColors.BG_LIGHT_GRAY);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        createBackButton();
        createMainContent();
    }
    
    private void createBackButton() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        RoundedButton backBtn = new RoundedButton("← Back to Schedule");
        backBtn.setPreferredSize(new Dimension(180, 40));
        backBtn.setButtonColors(
            new Color(224, 224, 224),
            new Color(189, 189, 189),
            new Color(158, 158, 158)
        );
        backBtn.setForeground(ThemeColors.TEXT_PRIMARY);
        backBtn.addActionListener(e -> mainFrame.returnToSchedule());
        
        topPanel.add(backBtn);
        add(topPanel, BorderLayout.NORTH);
    }
    
    private void createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(30, 0));
        mainPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        // Left panel - Ticket selection
        JPanel leftPanel = createLeftPanel();
        
        // Right panel - Order summary
        JPanel rightPanel = createRightPanel();
        
        mainPanel.add(leftPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
     private JPanel createLeftPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        // Title
        JLabel titleLabel = new JLabel("Select Your Tickets");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        
        // Ticket type cards
        panel.add(createTicketCard("Adult", "Ages 16+", "👤", 1.0));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createTicketCard("Senior", "Ages 65+", "👥", 0.8));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createTicketCard("Student", "Valid Student ID Required", "🎓", 0.7));
        panel.add(Box.createVerticalStrut(30));
        
        // Seat selection
        JLabel seatTitleLabel = new JLabel("Select Your Seats");
        seatTitleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        seatTitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(seatTitleLabel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(createSeatSelection());
        panel.add(Box.createVerticalStrut(30));
        
        // Customer information
        JLabel customerLabel = new JLabel("Customer Information");
        customerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        customerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(customerLabel);
        panel.add(Box.createVerticalStrut(10));
        
        nameField = new StyledTextField("Full Name", 30);
        nameField.setMaximumSize(new Dimension(500, 45));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        emailField = new StyledTextField("Email Address", 30);
        emailField.setMaximumSize(new Dimension(500, 45));
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(emailField);
        
        //Wrap in JScrollPane but return the scroll pane properly
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setPreferredSize(new Dimension(750, 600));
        
        //Create wrapper panel and return that
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        wrapperPanel.add(scrollPane, BorderLayout.CENTER);
        
        return wrapperPanel;  // Now returns JPanel, not JScrollPane
    }
    
    private RoundedPanel createTicketCard(String type, String description, 
                                         String icon, double multiplier) {
        RoundedPanel card = new RoundedPanel(10);
        card.setMaximumSize(new Dimension(700, 100));
        card.setLayout(new BorderLayout(15, 0));
        card.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // Left - Icon and info
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        
        JLabel typeLabel = new JLabel(type + " Ticket");
        typeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        descLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        
        infoPanel.add(typeLabel);
        infoPanel.add(descLabel);
        
        leftPanel.add(iconLabel);
        leftPanel.add(infoPanel);
        
        // Right - Price and counter
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);
        
        double price = currentMusical != null ? 
                      currentMusical.getBasePrice() * multiplier : 0;
        
        JLabel priceLabel = new JLabel(String.format("£%.2f", price));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        priceLabel.setForeground(ThemeColors.PRIMARY);
        
        // Counter panel
        JPanel counterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        counterPanel.setOpaque(false);
        
        RoundedButton minusBtn = new RoundedButton("<html>&#8722;</html>"); // HTML minus
        minusBtn.setPreferredSize(new Dimension(35, 35));
        minusBtn.setFont(new Font("Arial", Font.BOLD, 20)); // Bigger font
        minusBtn.setButtonColors(
            new Color(224, 224, 224),
            new Color(189, 189, 189),
            new Color(158, 158, 158)
        );
        minusBtn.setForeground(ThemeColors.TEXT_PRIMARY);
        
        JLabel countLabel = new JLabel("0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 18));
        countLabel.setPreferredSize(new Dimension(30, 35));
        countLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        RoundedButton plusBtn = new RoundedButton("<html>&#43;</html>"); // HTML plus
        plusBtn.setPreferredSize(new Dimension(35, 35));
        plusBtn.setFont(new Font("Arial", Font.BOLD, 20)); // Bigger font
        
        // Store count label reference
        if (type.equals("Adult")) {
            adultCountLabel = countLabel;
            minusBtn.addActionListener(e -> {
                if (adultCount > 0) {
                    adultCount--;
                    updateCount(countLabel, adultCount);
                }
            });
            plusBtn.addActionListener(e -> {
                adultCount++;
                updateCount(countLabel, adultCount);
            });
        } else if (type.equals("Senior")) {
            seniorCountLabel = countLabel;
            minusBtn.addActionListener(e -> {
                if (seniorCount > 0) {
                    seniorCount--;
                    updateCount(countLabel, seniorCount);
                }
            });
            plusBtn.addActionListener(e -> {
                seniorCount++;
                updateCount(countLabel, seniorCount);
            });
        } else {
            studentCountLabel = countLabel;
            minusBtn.addActionListener(e -> {
                if (studentCount > 0) {
                    studentCount--;
                    updateCount(countLabel, studentCount);
                }
            });
            plusBtn.addActionListener(e -> {
                studentCount++;
                updateCount(countLabel, studentCount);
            });
        }
        
        counterPanel.add(minusBtn);
        counterPanel.add(countLabel);
        counterPanel.add(plusBtn);
        
        rightPanel.add(priceLabel);
        rightPanel.add(counterPanel);
        
        card.add(leftPanel, BorderLayout.WEST);
        card.add(rightPanel, BorderLayout.EAST);
        
        return card;
    }
    
    private void updateCount(JLabel label, int count) {
        label.setText(String.valueOf(count));
        updateOrderSummary();
    }
    
    private RoundedPanel createSeatSelection() {
        RoundedPanel panel = new RoundedPanel(10);
        panel.setMaximumSize(new Dimension(700, 350));
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setShadow(false);
        
        // Stage label
        JLabel stageLabel = new JLabel("STAGE", SwingConstants.CENTER);
        stageLabel.setFont(new Font("Arial", Font.BOLD, 12));
        stageLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        stageLabel.setPreferredSize(new Dimension(0, 30));
        
        // Seats grid
        seatsGridPanel = new JPanel(new GridLayout(5, 10, 8, 8));
        seatsGridPanel.setOpaque(false);
        
        // Create seat buttons
        for (int i = 1; i <= 50; i++) {
            JButton seatBtn = createSeatButton(i);
            seatsGridPanel.add(seatBtn);
            seatButtons.add(seatBtn);
        }
        
        // Legend
        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        legendPanel.setOpaque(false);
        
        legendPanel.add(createLegendItem("Available", ThemeColors.STATUS_SUCCESS));
        legendPanel.add(createLegendItem("Selected", ThemeColors.PRIMARY));
        legendPanel.add(createLegendItem("Taken", new Color(189, 189, 189)));
        
        panel.add(stageLabel, BorderLayout.NORTH);
        panel.add(seatsGridPanel, BorderLayout.CENTER);
        panel.add(legendPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JButton createSeatButton(int seatNumber) {
        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(35, 35));
        btn.setFont(new Font("Arial", Font.BOLD, 10));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        
        // Random taken seats for demo
        boolean isTaken = (seatNumber % 7 == 0);
        
        if (isTaken) {
            btn.setBackground(new Color(189, 189, 189));
            btn.setText("X");
            btn.setForeground(Color.WHITE);
            btn.setEnabled(false);
        } else {
            btn.setBackground(ThemeColors.STATUS_SUCCESS);
            btn.setText(String.valueOf(seatNumber));
            btn.setForeground(Color.WHITE);
            
            btn.addActionListener(e -> {
                if (selectedSeats.contains(seatNumber)) {
                    selectedSeats.remove(seatNumber);
                    btn.setBackground(ThemeColors.STATUS_SUCCESS);
                } else {
                    int totalTickets = adultCount + seniorCount + studentCount;
                    if (selectedSeats.size() < totalTickets) {
                        selectedSeats.add(seatNumber);
                        btn.setBackground(ThemeColors.PRIMARY);
                    } else {
                        JOptionPane.showMessageDialog(this,
                            "Please select tickets first or increase ticket count.",
                            "Seat Selection",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                updateOrderSummary();
            });
        }
        
        return btn;
    }
    
    private JPanel createLegendItem(String text, Color color) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.setOpaque(false);
        
        JPanel colorBox = new JPanel();
        colorBox.setPreferredSize(new Dimension(20, 20));
        colorBox.setBackground(color);
        
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        
        panel.add(colorBox);
        panel.add(label);
        
        return panel;
    }
    
    private JPanel createRightPanel() {
        RoundedPanel panel = new RoundedPanel(15);
        panel.setPreferredSize(new Dimension(380, 500));
        panel.setLayout(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Content panel
        orderSummaryPanel = new JPanel();
        orderSummaryPanel.setLayout(new BoxLayout(orderSummaryPanel, BoxLayout.Y_AXIS));
        orderSummaryPanel.setOpaque(false);
        
        // Title with icon
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setOpaque(false);
        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel cartIcon = new JLabel("🛒");
        cartIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        JLabel titleLabel = new JLabel("Order Summary");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        titlePanel.add(cartIcon);
        titlePanel.add(titleLabel);
        
        orderSummaryPanel.add(titlePanel);
        orderSummaryPanel.add(Box.createVerticalStrut(20));
        
        // Divider
        JSeparator separator1 = new JSeparator();
        separator1.setMaximumSize(new Dimension(340, 1));
        separator1.setAlignmentX(Component.LEFT_ALIGNMENT);
        orderSummaryPanel.add(separator1);
        orderSummaryPanel.add(Box.createVerticalStrut(15));
        
        // Empty message initially
        JLabel emptyLabel = new JLabel("No tickets selected yet");
        emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        emptyLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        orderSummaryPanel.add(emptyLabel);
        
        panel.add(orderSummaryPanel, BorderLayout.CENTER);
        
        // Confirm button at bottom
        RoundedButton confirmBtn = new RoundedButton("Confirm Booking");
        confirmBtn.setPreferredSize(new Dimension(340, 50));
        confirmBtn.setFont(new Font("Arial", Font.BOLD, 16));
        confirmBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmBtn.addActionListener(e -> confirmBooking());
        
        panel.add(confirmBtn, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void updateOrderSummary() {
        orderSummaryPanel.removeAll();
        
        // Title
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setOpaque(false);
        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel cartIcon = new JLabel("🛒");
        cartIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        JLabel titleLabel = new JLabel("Order Summary");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        titlePanel.add(cartIcon);
        titlePanel.add(titleLabel);
        
        orderSummaryPanel.add(titlePanel);
        orderSummaryPanel.add(Box.createVerticalStrut(20));
        
        // Show details
        if (currentMusical != null && currentShowtime != null) {
            JLabel musicalLabel = new JLabel(currentMusical.getName());
            musicalLabel.setFont(new Font("Arial", Font.BOLD, 16));
            musicalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            JLabel dateLabel = new JLabel(currentShowtime.getDate() + " - " + 
                                          currentShowtime.getTime());
            dateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            dateLabel.setForeground(ThemeColors.TEXT_SECONDARY);
            dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            JLabel venueLabel = new JLabel(currentMusical.getVenue());
            venueLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            venueLabel.setForeground(ThemeColors.TEXT_SECONDARY);
            venueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            orderSummaryPanel.add(musicalLabel);
            orderSummaryPanel.add(Box.createVerticalStrut(5));
            orderSummaryPanel.add(dateLabel);
            orderSummaryPanel.add(Box.createVerticalStrut(3));
            orderSummaryPanel.add(venueLabel);
        }
        
        orderSummaryPanel.add(Box.createVerticalStrut(15));
        
        JSeparator separator1 = new JSeparator();
        separator1.setMaximumSize(new Dimension(340, 1));
        separator1.setAlignmentX(Component.LEFT_ALIGNMENT);
        orderSummaryPanel.add(separator1);
        orderSummaryPanel.add(Box.createVerticalStrut(15));
        
        double total = 0;
        
        // Ticket breakdown
        if (adultCount > 0) {
            double price = currentMusical.getBasePrice() * adultCount;
            total += price;
            orderSummaryPanel.add(createSummaryLine(
                adultCount + "x Adult", String.format("£%.2f", price)));
        }
        
        if (seniorCount > 0) {
            double price = currentMusical.getBasePrice() * 0.8 * seniorCount;
            total += price;
            orderSummaryPanel.add(createSummaryLine(
                seniorCount + "x Senior", String.format("£%.2f", price)));
        }
        
        if (studentCount > 0) {
            double price = currentMusical.getBasePrice() * 0.7 * studentCount;
            total += price;
            orderSummaryPanel.add(createSummaryLine(
                studentCount + "x Student", String.format("£%.2f", price)));
        }
        
        if (adultCount + seniorCount + studentCount == 0) {
            JLabel emptyLabel = new JLabel("No tickets selected yet");
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 14));
            emptyLabel.setForeground(ThemeColors.TEXT_SECONDARY);
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            orderSummaryPanel.add(emptyLabel);
        }
        
        // Seats
        if (!selectedSeats.isEmpty()) {
            orderSummaryPanel.add(Box.createVerticalStrut(15));
            
            JLabel seatsTitle = new JLabel("Selected Seats:");
            seatsTitle.setFont(new Font("Arial", Font.BOLD, 12));
            seatsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
            orderSummaryPanel.add(seatsTitle);
            
            orderSummaryPanel.add(Box.createVerticalStrut(5));
            
            StringBuilder seatsText = new StringBuilder();
            for (Integer seat : selectedSeats) {
                seatsText.append(seat).append(", ");
            }
            if (seatsText.length() > 0) {
                seatsText.setLength(seatsText.length() - 2);
            }
            
            JLabel seatsLabel = new JLabel(seatsText.toString());
            seatsLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            seatsLabel.setForeground(ThemeColors.TEXT_SECONDARY);
            seatsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            orderSummaryPanel.add(seatsLabel);
        }
        
        orderSummaryPanel.add(Box.createVerticalStrut(15));
        
        JSeparator separator2 = new JSeparator();
        separator2.setMaximumSize(new Dimension(340, 1));
        separator2.setAlignmentX(Component.LEFT_ALIGNMENT);
        orderSummaryPanel.add(separator2);
        orderSummaryPanel.add(Box.createVerticalStrut(15));
        
        // Total
        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setOpaque(false);
        totalPanel.setMaximumSize(new Dimension(340, 40));
        totalPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel totalLabel = new JLabel("Total");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        totalPriceLabel = new JLabel(String.format("£%.2f", total));
        totalPriceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        totalPriceLabel.setForeground(ThemeColors.PRIMARY);
        
        totalPanel.add(totalLabel, BorderLayout.WEST);
        totalPanel.add(totalPriceLabel, BorderLayout.EAST);
        
        orderSummaryPanel.add(totalPanel);
        
        orderSummaryPanel.revalidate();
        orderSummaryPanel.repaint();
    }
    
    private JPanel createSummaryLine(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setMaximumSize(new Dimension(340, 25));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Arial", Font.PLAIN, 14));
        
        panel.add(labelComp, BorderLayout.WEST);
        panel.add(valueComp, BorderLayout.EAST);
        
        return panel;
    }
    
    private void confirmBooking() {
        // Validation
        int totalTickets = adultCount + seniorCount + studentCount;
        
        if (totalTickets == 0) {
            JOptionPane.showMessageDialog(this,
                "Please select at least one ticket.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (selectedSeats.size() != totalTickets) {
            JOptionPane.showMessageDialog(this,
                "Please select " + totalTickets + " seat(s).",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        
        if (name.isEmpty() || name.equals("Full Name")) {
            JOptionPane.showMessageDialog(this,
                "Please enter your name.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!ValidationHelper.isValidName(name)) {
            JOptionPane.showMessageDialog(this,
                ValidationHelper.getValidationMessage("name", name),
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (email.isEmpty() || email.equals("Email Address")) {
            JOptionPane.showMessageDialog(this,
                "Please enter your email address.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!ValidationHelper.isValidEmail(email)) {
            JOptionPane.showMessageDialog(this,
                ValidationHelper.getValidationMessage("email", email),
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create booking
        try {
            int bookingId = (int) (System.currentTimeMillis() % 10000);
            Booking booking = new Booking(bookingId, currentMusical, currentShowtime);
            booking.setCustomerName(name);
            booking.setCustomerEmail(email);
            
            // Add tickets
            List<Integer> seatList = new ArrayList<>(selectedSeats);
            int seatIndex = 0;
            
            for (int i = 0; i < adultCount; i++) {
                Ticket ticket = new Ticket(
                    seatIndex + 1,
                    Ticket.TicketType.ADULT,
                    currentMusical.getBasePrice(),
                    seatList.get(seatIndex++)
                );
                booking.addTicket(ticket);
            }
            
            for (int i = 0; i < seniorCount; i++) {
                Ticket ticket = new Ticket(
                    seatIndex + 1,
                    Ticket.TicketType.SENIOR,
                    currentMusical.getBasePrice(),
                    seatList.get(seatIndex++)
                );
                booking.addTicket(ticket);
            }
            
            for (int i = 0; i < studentCount; i++) {
                Ticket ticket = new Ticket(
                    seatIndex + 1,
                    Ticket.TicketType.STUDENT,
                    currentMusical.getBasePrice(),
                    seatList.get(seatIndex++)
                );
                booking.addTicket(ticket);
            }
            
            // Update showtime seats
            currentShowtime.reserveSeats(totalTickets);
            
            // Save data
            dataManager.saveReceipt(booking);
            List<Showtime> allShowtimes = dataManager.loadShowtimes();
            for (int i = 0; i < allShowtimes.size(); i++) {
                if (allShowtimes.get(i).getId() == currentShowtime.getId()) {
                    allShowtimes.set(i, currentShowtime);
                    break;
                }
            }
            dataManager.saveShowtimes(allShowtimes);
            
            AudioPlayer.getInstance().playSound("booking");
            
            // Success message
            JOptionPane.showMessageDialog(this,
                "Booking confirmed!\n\n" +
                "Booking Reference: " + booking.generateBookingReference() + "\n" +
                "Total: £" + String.format("%.2f", booking.getTotalPrice()) + "\n\n" +
                "Receipt saved to: data/receipts/\n" +
                "A confirmation email has been sent to: " + email,
                "Booking Successful",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Reset and return to browse
            resetBooking();
            mainFrame.returnToBrowse();
            
        } catch (Exception e) {
            AudioPlayer.getInstance().playSound("error");
            JOptionPane.showMessageDialog(this,
                "An error occurred while processing your booking.\n" + e.getMessage(),
                "Booking Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    public void loadBooking(Musical musical, Showtime showtime) {
        this.currentMusical = musical;
        this.currentShowtime = showtime;
        resetBooking();
        updateOrderSummary();
    }
    
    private void resetBooking() {
        adultCount = 0;
        seniorCount = 0;
        studentCount = 0;
        
        if (adultCountLabel != null) adultCountLabel.setText("0");
        if (seniorCountLabel != null) seniorCountLabel.setText("0");
        if (studentCountLabel != null) studentCountLabel.setText("0");
        
        selectedSeats.clear();
        
        // Reset seat buttons
        for (int i = 0; i < seatButtons.size(); i++) {
            JButton btn = seatButtons.get(i);
            if (btn.isEnabled()) {
                btn.setBackground(ThemeColors.STATUS_SUCCESS);
            }
        }
        
        if (nameField != null) nameField.setText("Full Name");
        if (emailField != null) emailField.setText("Email Address");
        
        updateOrderSummary();
    }
}