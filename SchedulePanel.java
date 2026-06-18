
import models.*;
import data.*;
import gui.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Panel for displaying available showtimes for a selected musical.
 * Shows musical information with background image and list of available showtimes.
 */
public class SchedulePanel extends JPanel {
    private MainFrame mainFrame;
    private CSVDataManager dataManager;
    private Musical currentMusical;
    private JPanel showtimesPanel;
    private List<Showtime> showtimes;
    
    public SchedulePanel(MainFrame mainFrame, CSVDataManager dataManager) {
        this.mainFrame = mainFrame;
        this.dataManager = dataManager;
        this.showtimes = new ArrayList<>();
        
        setLayout(new BorderLayout());
        setBackground(ThemeColors.BG_LIGHT_GRAY);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        createBackButton();
        createShowtimesPanel();
    }
    
    private void createBackButton() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        RoundedButton backBtn = new RoundedButton("← Back to Musicals");
        backBtn.setPreferredSize(new Dimension(180, 40));
        backBtn.setButtonColors(
            new Color(224, 224, 224),
            new Color(189, 189, 189),
            new Color(158, 158, 158)
        );
        backBtn.setForeground(ThemeColors.TEXT_PRIMARY);
        backBtn.addActionListener(e -> mainFrame.returnToBrowse());
        
        topPanel.add(backBtn);
        add(topPanel, BorderLayout.NORTH);
    }
    
    private void createShowtimesPanel() {
        showtimesPanel = new JPanel();
        showtimesPanel.setLayout(new BoxLayout(showtimesPanel, BoxLayout.Y_AXIS));
        showtimesPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        JScrollPane scrollPane = new JScrollPane(showtimesPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        add(scrollPane, BorderLayout.CENTER);
    }
    
    public void loadSchedule(Musical musical) {
        this.currentMusical = musical;
        showtimesPanel.removeAll();
        
        // Add musical info card at top with background image
        RoundedPanel infoCard = createMusicalInfoCardSimple(musical);
        showtimesPanel.add(infoCard);
        showtimesPanel.add(Box.createVerticalStrut(30));
        
        // Add title
        JLabel titleLabel = new JLabel("Available Showtimes");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        showtimesPanel.add(titleLabel);
        showtimesPanel.add(Box.createVerticalStrut(15));
        
        // Load and display showtimes
        showtimes = dataManager.loadShowtimes();
        List<Showtime> musicalShowtimes = new ArrayList<>();
        
        for (Showtime showtime : showtimes) {
            if (showtime.getMusicalId() == musical.getId() && showtime.isAvailable()) {
                musicalShowtimes.add(showtime);
            }
        }
        
        if (musicalShowtimes.isEmpty()) {
            JLabel noShowsLabel = new JLabel("No available showtimes at the moment.");
            noShowsLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            noShowsLabel.setForeground(ThemeColors.TEXT_SECONDARY);
            showtimesPanel.add(noShowsLabel);
        } else {
            for (Showtime showtime : musicalShowtimes) {
                ShowtimeCard card = createShowtimeCard(showtime);
                showtimesPanel.add(card);
                showtimesPanel.add(Box.createVerticalStrut(15));
            }
        }
        
        showtimesPanel.revalidate();
        showtimesPanel.repaint();
    }
    
    /**
     * Creates a cinematic musical info card with background image
     */
    private RoundedPanel createMusicalInfoCardSimple(Musical musical) {
        RoundedPanel card = new RoundedPanel(15);
        card.setPreferredSize(new Dimension(1120, 240));
        card.setMaximumSize(new Dimension(1120, 240));
        card.setLayout(new BorderLayout(20, 0));
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Load and display image
        ImageIcon imageIcon = ImageLoader.loadImage(
            musical.getImageFileName(), 
            300,
            200
        );
        
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setPreferredSize(new Dimension(300, 200));
        
        if (imageIcon != null) {
            JLabel imageLabel = new JLabel(imageIcon);
            imagePanel.add(imageLabel, BorderLayout.CENTER);
        } else {
            GradientPanel gradientPanel = new GradientPanel(
                ThemeColors.PRIMARY_DARK,
                ThemeColors.PRIMARY
            );
            gradientPanel.setLayout(new GridBagLayout());
            JLabel emojiLabel = new JLabel(musical.getEmoji());
            emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));
            gradientPanel.add(emojiLabel);
            imagePanel.add(gradientPanel, BorderLayout.CENTER);
        }
        
        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        
        JLabel nameLabel = new JLabel(musical.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        //Star rating using HTML entities
        JLabel ratingLabel = new JLabel("<html>&#9733; &#9733; &#9733; &#9733; &#9733;</html>");
        ratingLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        ratingLabel.setForeground(ThemeColors.GOLD);
        ratingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
              
        JLabel venueLabel = new JLabel("📍 " + musical.getVenue());
        venueLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        venueLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        venueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel runtimeLabel = new JLabel("⏱️ " + musical.getRuntime());
        runtimeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        runtimeLabel.setForeground(ThemeColors.TEXT_SECONDARY);
        runtimeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Categories
        JPanel categoriesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        categoriesPanel.setOpaque(false);
        categoriesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        for (String category : musical.getCategories()) {
            JLabel catLabel = new JLabel(category);
            catLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            catLabel.setForeground(ThemeColors.PRIMARY);
            catLabel.setOpaque(true);
            catLabel.setBackground(new Color(255, 240, 240));
            catLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
            categoriesPanel.add(catLabel);
        }
        
        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(ratingLabel); 
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(venueLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(runtimeLabel);
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(categoriesPanel);
        
        card.add(imagePanel, BorderLayout.WEST);
        card.add(infoPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    /**
     * Creates a showtime card for displaying show date/time and booking button
     */
    private ShowtimeCard createShowtimeCard(Showtime showtime) {
        // Parse date
        LocalDate date = LocalDate.parse(showtime.getDate());
        String dayNum = String.valueOf(date.getDayOfMonth());
        String month = date.format(DateTimeFormatter.ofPattern("MMM"));
        String dayName = date.format(DateTimeFormatter.ofPattern("EEEE"));
        
        ShowtimeCard card = new ShowtimeCard(
            dayNum,
            month,
            showtime.getTime(),
            dayName,
            showtime.getAvailableSeats()
        );
        
        card.setMaximumSize(new Dimension(1120, 90));
        
        card.addBookButtonListener(e -> {
            mainFrame.showBookingForShowtime(currentMusical, showtime);
        });
        
        return card;
    }
}