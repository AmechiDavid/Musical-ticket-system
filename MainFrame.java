/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// MAIN FRAME - APPLICATION WINDOW
// ============================================

import models.*;
import data.*;
import gui.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import gui.AudioPlayer;


public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private CSVDataManager dataManager;
    
    // Panels
    private BrowseMusicalPanel browsePanel;
    private SchedulePanel schedulePanel;
    private BookingPanel bookingPanel;
    
    // Current selections
    private Musical selectedMusical;
    private Showtime selectedShowtime;
    
    public MainFrame() {
        dataManager = new CSVDataManager();
        initializeFrame();
        createHeader();
        createContent();
    }
    
    private void initializeFrame() {
        setTitle("London Musical Tickets - West End's Premier Booking Platform");
        setSize(1200, 800);
        setMinimumSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Set background
        getContentPane().setBackground(ThemeColors.BG_LIGHT_GRAY);
        setLayout(new BorderLayout());
    }
    
    private void createHeader() {
        // Create gradient header panel
        GradientPanel headerPanel = new GradientPanel(
            ThemeColors.PRIMARY_DARK,
            ThemeColors.PRIMARY,
            false
        );
        headerPanel.setPreferredSize(new Dimension(1200, 80));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(new EmptyBorder(15, 30, 15, 30));
        
        // Left side - Logo and title
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel("🎭");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("London Musical Tickets");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("West End's Premier Booking Platform");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(255, 200, 200));
        
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);
        
        leftPanel.add(iconLabel);
        leftPanel.add(titlePanel);
        
        // Right side - Navigation buttons
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        navPanel.setOpaque(false);
        
        RoundedButton browseBtn = createNavButton("Browse Musicals");
        RoundedButton bookingsBtn = createNavButton("My Bookings");
        RoundedButton helpBtn = createNavButton("Help");
        
        // === ADD AUDIO BUTTON ===
        RoundedButton audioBtn = createAudioButton();
        
        // BROWSE BUTTON
        browseBtn.addActionListener(e -> {
            System.out.println("Browse Musicals clicked");
            showPanel("browse");
            browsePanel.refresh();
        });
        
        // MY BOOKINGS BUTTON - Advanced Visual Version
        bookingsBtn.addActionListener(e -> {
            System.out.println("My Bookings clicked");
            showMyBookingsAdvanced();
        });
        
        // HELP BUTTON
        helpBtn.addActionListener(e -> {
            System.out.println("Help clicked");
            showHelp();
        });
        
        navPanel.add(browseBtn);
        navPanel.add(bookingsBtn);
        navPanel.add(helpBtn);
        navPanel.add(audioBtn);
        
        headerPanel.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(navPanel, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
    }
    
    /**
     * Shows an advanced visual dialog with all bookings
     */
    private void showMyBookingsAdvanced() {
        File receiptsFolder = new File("data/receipts/");
        
        // Ensure folder exists
        if (!receiptsFolder.exists()) {
            receiptsFolder.mkdirs();
        }
        
        File[] receiptFiles = receiptsFolder.listFiles((dir, name) -> 
            name.startsWith("receipt_") && name.endsWith(".txt"));
        
        if (receiptFiles == null || receiptFiles.length == 0) {
            // No bookings yet - show friendly message
            showNoBookingsMessage();
            return;
        }
        
        // Create custom dialog
        JDialog bookingsDialog = new JDialog(this, "My Bookings", true);
        bookingsDialog.setSize(700, 500);
        bookingsDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("🎫 Your Bookings");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        JLabel countLabel = new JLabel(receiptFiles.length + " total booking(s)");
        countLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        countLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);
        titlePanel.add(countLabel);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Bookings List Panel
        JPanel bookingsListPanel = new JPanel();
        bookingsListPanel.setLayout(new BoxLayout(bookingsListPanel, BoxLayout.Y_AXIS));
        bookingsListPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        // Sort files by date (newest first)
        java.util.Arrays.sort(receiptFiles, (f1, f2) -> 
            Long.compare(f2.lastModified(), f1.lastModified()));
        
        for (File receiptFile : receiptFiles) {
            RoundedPanel bookingCard = createBookingCard(receiptFile);
            bookingsListPanel.add(bookingCard);
            bookingsListPanel.add(Box.createVerticalStrut(10));
        }
        
        JScrollPane scrollPane = new JScrollPane(bookingsListPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom Panel with buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        bottomPanel.setOpaque(false);
        
        RoundedButton openFolderBtn = new RoundedButton("Open Receipts Folder");
        openFolderBtn.setPreferredSize(new Dimension(180, 40));
        openFolderBtn.addActionListener(e -> openReceiptsFolder());
        
        RoundedButton closeBtn = new RoundedButton("Close");
        closeBtn.setPreferredSize(new Dimension(100, 40));
        closeBtn.setButtonColors(
            new Color(224, 224, 224),
            new Color(189, 189, 189),
            new Color(158, 158, 158)
        );
        closeBtn.setForeground(ThemeColors.TEXT_PRIMARY);
        closeBtn.addActionListener(e -> bookingsDialog.dispose());
        
        bottomPanel.add(openFolderBtn);
        bottomPanel.add(closeBtn);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        bookingsDialog.add(mainPanel);
        bookingsDialog.setVisible(true);
    }
    
    /**
     * Creates a visual card for each booking
     */
    private RoundedPanel createBookingCard(File receiptFile) {
        RoundedPanel card = new RoundedPanel(10);
        card.setMaximumSize(new Dimension(640, 120));
        card.setBorder(new EmptyBorder(15, 20, 15, 20));
        card.setLayout(new BorderLayout(15, 0));
        
        // Left side - Booking icon and info
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setOpaque(false);
        
        // Icon
        JLabel iconLabel = new JLabel("🎭");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        
        // Booking info
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        
        // Parse booking reference
        String fileName = receiptFile.getName();
        String bookingRef = fileName.replace("receipt_", "").replace(".txt", "");
        
        // Try to extract musical name from receipt
        String musicalName = extractMusicalName(receiptFile);
        String bookingDate = formatDate(receiptFile.lastModified());
        
        JLabel refLabel = new JLabel("Booking: " + bookingRef);
        refLabel.setFont(new Font("Arial", Font.BOLD, 16));
        refLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel musicalLabel = new JLabel(musicalName);
        musicalLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        musicalLabel.setForeground(ThemeColors.PRIMARY);
        musicalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel dateLabel = new JLabel("📅 Booked: " + bookingDate);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        dateLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        infoPanel.add(refLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(musicalLabel);
        infoPanel.add(Box.createVerticalStrut(3));
        infoPanel.add(dateLabel);
        
        leftPanel.add(iconLabel);
        leftPanel.add(infoPanel);
        
        // Right side - Action buttons
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        
        RoundedButton viewBtn = new RoundedButton("View Receipt");
        viewBtn.setPreferredSize(new Dimension(140, 35));
        viewBtn.setMaximumSize(new Dimension(140, 35));
        viewBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewBtn.addActionListener(e -> openReceipt(receiptFile));
        
        RoundedButton deleteBtn = new RoundedButton("Delete");
        deleteBtn.setPreferredSize(new Dimension(140, 35));
        deleteBtn.setMaximumSize(new Dimension(140, 35));
        deleteBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        deleteBtn.setButtonColors(
            new Color(220, 20, 60),
            new Color(255, 69, 96),
            new Color(178, 34, 34)
        );
        deleteBtn.addActionListener(e -> deleteBooking(receiptFile));
        
        rightPanel.add(viewBtn);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(deleteBtn);
        
        card.add(leftPanel, BorderLayout.CENTER);
        card.add(rightPanel, BorderLayout.EAST);
        
        return card;
    }
    
    /**
     * Shows message when there are no bookings
     */
    private void showNoBookingsMessage() {
        JDialog dialog = new JDialog(this, "My Bookings", true);
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(40, 40, 40, 40));
        panel.setBackground(Color.WHITE);
        
        JLabel iconLabel = new JLabel("🎫");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("No Bookings Yet");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel messageLabel = new JLabel("<html><center>You haven't made any bookings yet.<br>" +
                                        "Browse musicals and book your first show!</center></html>");
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        messageLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        RoundedButton browseBtn = new RoundedButton("Browse Musicals");
        browseBtn.setPreferredSize(new Dimension(160, 40));
        browseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        browseBtn.addActionListener(e -> {
            dialog.dispose();
            showPanel("browse");
            browsePanel.refresh();
        });
        
        panel.add(iconLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(messageLabel);
        panel.add(Box.createVerticalStrut(30));
        panel.add(browseBtn);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    /**
     * Opens a receipt file in the default text editor
     */
    private void openReceipt(File receiptFile) {
        try {
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
                if (desktop.isSupported(java.awt.Desktop.Action.OPEN)) {
                    desktop.open(receiptFile);
                } else {
                    showReceiptLocation(receiptFile);
                }
            } else {
                showReceiptLocation(receiptFile);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Could not open receipt file.\n\n" +
                "Location:\n" + receiptFile.getAbsolutePath(),
                "Error Opening File",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Shows receipt file location
     */
    private void showReceiptLocation(File receiptFile) {
        JOptionPane.showMessageDialog(this,
            "Receipt file location:\n\n" + receiptFile.getAbsolutePath() +
            "\n\nYou can open this file with any text editor.",
            "Receipt Location",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Opens the receipts folder in file explorer
     */
    private void openReceiptsFolder() {
        try {
            File folder = new File("data/receipts/");
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(folder);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Receipts folder location:\n" + folder.getAbsolutePath(),
                    "Receipts Folder",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Could not open receipts folder.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Deletes a booking receipt
     */
    private void deleteBooking(File receiptFile) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this booking?\n\n" +
            "This action cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (receiptFile.delete()) {
                JOptionPane.showMessageDialog(this,
                    "Booking deleted successfully!",
                    "Deleted",
                    JOptionPane.INFORMATION_MESSAGE);
                // Refresh the dialog
                showMyBookingsAdvanced();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Could not delete booking.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Extracts the musical name from a receipt file
     */
    private String extractMusicalName(File receiptFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(receiptFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Musical: ")) {
                    return line.substring(9).trim();
                }
            }
        } catch (Exception e) {
            // Ignore errors
        }
        return "Musical Show";
    }
    
    /**
     * Formats a timestamp into a readable date
     */
    private String formatDate(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, HH:mm");
        return sdf.format(new Date(timestamp));
    }
    
    /**
     * Shows help dialog
     */
    private void showHelp() {
        String helpText = "London Musical Tickets - Help Guide\n\n" +
                         "HOW TO BOOK TICKETS:\n" +
                         "1. Browse Musicals: View all available West End shows\n" +
                         "2. Click 'View Shows' to see available dates and times\n" +
                         "3. Click 'Book Now' on your preferred showtime\n" +
                         "4. Select ticket types (Adult, Senior, Student)\n" +
                         "5. Choose your seats from the seating grid\n" +
                         "6. Enter your name and email address\n" +
                         "7. Click 'Confirm Booking' to complete\n\n" +
                         "TICKET TYPES:\n" +
                         "• Adult (16+): Full price\n" +
                         "• Senior (65+): 20% discount\n" +
                         "• Student: 30% discount (ID required)\n\n" +
                         "MY BOOKINGS:\n" +
                         "View all your bookings and receipts\n" +
                         "Click 'View Receipt' to see booking details\n\n" +
                         "SEARCH & FILTER:\n" +
                         "Use the search box to find specific musicals\n" +
                         "Use the category filter to browse by genre";
        
        JOptionPane.showMessageDialog(this,
            helpText,
            "Help - London Musical Tickets",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private RoundedButton createNavButton(String text) {
        RoundedButton btn = new RoundedButton(text);
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setButtonColors(
            new Color(178, 34, 34),
            new Color(200, 50, 50),
            new Color(139, 0, 0)
        );
        return btn;
    }
    
    private void createContent() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        // Create panels
        browsePanel = new BrowseMusicalPanel(this, dataManager);
        schedulePanel = new SchedulePanel(this, dataManager);
        bookingPanel = new BookingPanel(this, dataManager);
        
        // Add panels to card layout
        contentPanel.add(browsePanel, "browse");
        contentPanel.add(schedulePanel, "schedule");
        contentPanel.add(bookingPanel, "booking");
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Show browse panel by default
        showPanel("browse");
    }
    
    public void showPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
    }
    
    public void showScheduleForMusical(Musical musical) {
        this.selectedMusical = musical;
        schedulePanel.loadSchedule(musical);
        showPanel("schedule");
    }
    
    public void showBookingForShowtime(Musical musical, Showtime showtime) {
        this.selectedMusical = musical;
        this.selectedShowtime = showtime;
        bookingPanel.loadBooking(musical, showtime);
        showPanel("booking");
    }
    
    public void returnToBrowse() {
        showPanel("browse");
        browsePanel.refresh();
    }
    
    public void returnToSchedule() {
        showPanel("schedule");
    }
    
    public Musical getSelectedMusical() {
        return selectedMusical;
    }
    
    public Showtime getSelectedShowtime() {
        return selectedShowtime;
    }
    
    /**
 * Creates the audio control button
 */
    private RoundedButton createAudioButton() {
    AudioPlayer audioPlayer = AudioPlayer.getInstance();
    
    RoundedButton audioBtn = new RoundedButton("♪ ON");
    audioBtn.setFont(new Font("Arial", Font.BOLD, 12));
    audioBtn.setPreferredSize(new Dimension(70, 40));
    
    // LEFT CLICK: Toggle mute
    audioBtn.addActionListener(e -> {
        audioPlayer.toggleMusicMute();
        
        if (audioPlayer.isMusicMuted()) {
            audioBtn.setText("♪ OFF");
        } else {
            audioBtn.setText("♪ ON");
        }
    });
    
       
    // RIGHT CLICK: Show volume controls
    audioBtn.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mousePressed(java.awt.event.MouseEvent e) {
            if (e.isPopupTrigger() || e.getButton() == java.awt.event.MouseEvent.BUTTON3) {
                showVolumeControl();
            }
        }
    });
    
    audioBtn.setToolTipText("Toggle Music");
    
    return audioBtn;
}
    
    /**
 * Shows volume control dialog
 */
    private void showVolumeControl() {
        JDialog dialog = new JDialog(this, "Volume Control", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        AudioPlayer audioPlayer = AudioPlayer.getInstance();

        // Music Volume
        JLabel musicLabel = new JLabel("Music Volume");
        musicLabel.setFont(new Font("Arial", Font.BOLD, 14));
        musicLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSlider musicSlider = new JSlider(0, 100, (int)(audioPlayer.getMusicVolume() * 100));
        musicSlider.setMajorTickSpacing(25);
        musicSlider.setPaintTicks(true);
        musicSlider.setPaintLabels(true);
        musicSlider.setAlignmentX(Component.LEFT_ALIGNMENT);
        musicSlider.addChangeListener(e -> {
            float volume = musicSlider.getValue() / 100.0f;
            audioPlayer.setMusicVolume(volume);
        });

        // Effects Volume
        JLabel effectsLabel = new JLabel("Sound Effects Volume");
        effectsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        effectsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSlider effectsSlider = new JSlider(0, 100, (int)(audioPlayer.getEffectsVolume() * 100));
        effectsSlider.setMajorTickSpacing(25);
        effectsSlider.setPaintTicks(true);
        effectsSlider.setPaintLabels(true);
        effectsSlider.setAlignmentX(Component.LEFT_ALIGNMENT);
        effectsSlider.addChangeListener(e -> {
            float volume = effectsSlider.getValue() / 100.0f;
            audioPlayer.setEffectsVolume(volume);
            // Play test sound
            audioPlayer.playSound("click");
        });

        // Close Button
        RoundedButton closeBtn = new RoundedButton("Close");
        closeBtn.setPreferredSize(new Dimension(100, 40));
        closeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeBtn.addActionListener(e -> dialog.dispose());

        panel.add(musicLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(musicSlider);
        panel.add(Box.createVerticalStrut(20));
        panel.add(effectsLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(effectsSlider);
        panel.add(Box.createVerticalStrut(30));
        panel.add(closeBtn);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}


