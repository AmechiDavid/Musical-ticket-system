/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// ============================================
// BROWSE MUSICAL PANEL
// ============================================

import models.*;
import data.*;
import gui.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Panel for browsing and searching musicals.
 * Displays musical cards in a grid with search and filter functionality.
 */
public class BrowseMusicalPanel extends JPanel {
    private MainFrame mainFrame;
    private CSVDataManager dataManager;
    private List<Musical> musicals;
    private JPanel cardsPanel;
    private StyledTextField searchField;
    private ModernComboBox<String> categoryFilter;
    
    public BrowseMusicalPanel(MainFrame mainFrame, CSVDataManager dataManager) {
        this.mainFrame = mainFrame;
        this.dataManager = dataManager;
        this.musicals = new ArrayList<>();
        
        setLayout(new BorderLayout());
        setBackground(ThemeColors.BG_LIGHT_GRAY);
        setBorder(new EmptyBorder(20, 20, 20, 20));
        
        createHeroSection();
        createMainContent();
        
        loadMusicals();
    }
    
    private void createHeroSection() {
        GradientPanel heroPanel = new GradientPanel(
            ThemeColors.PRIMARY_DARK,
            ThemeColors.PRIMARY,
            false
        );
        heroPanel.setPreferredSize(new Dimension(1160, 140));
        heroPanel.setLayout(new GridBagLayout());
        heroPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ThemeColors.PRIMARY_DARK, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Welcome to West End Theatre");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Book your magical musical experience today");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(255, 200, 200));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(10));
        textPanel.add(subtitleLabel);
        
        heroPanel.add(textPanel);
        
        add(heroPanel, BorderLayout.NORTH);
    }
    
    private void createMainContent() {
        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        searchPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        searchField = new StyledTextField("Search for musicals...", 40);
        searchField.addActionListener(e -> filterMusicals());
        
        RoundedButton searchBtn = new RoundedButton("Search");
        searchBtn.setPreferredSize(new Dimension(100, 45));
        searchBtn.addActionListener(e -> filterMusicals());
        
        JLabel filterLabel = new JLabel("Category:");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        String[] categories = {"All Musicals", "Disney", "Classic", "Modern", "Family"};
        categoryFilter = new ModernComboBox<>(categories);
        categoryFilter.addActionListener(e -> filterMusicals());
        
        searchPanel.add(searchIcon);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(Box.createHorizontalStrut(20));
        searchPanel.add(filterLabel);
        searchPanel.add(categoryFilter);
        
        // Cards grid
        cardsPanel = new JPanel(new GridLayout(0, 3, 20, 30));
        cardsPanel.setBackground(ThemeColors.BG_LIGHT_GRAY);
        cardsPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        JScrollPane scrollPane = new JScrollPane(cardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(ThemeColors.BG_LIGHT_GRAY);
        
        centerWrapper.add(searchPanel, BorderLayout.NORTH);
        centerWrapper.add(scrollPane, BorderLayout.CENTER);
        
        add(centerWrapper, BorderLayout.CENTER);
    }
    
    private void loadMusicals() {
        musicals = dataManager.loadMusicals();
        displayMusicals(musicals);
    }
    
    private void displayMusicals(List<Musical> musicalsToDisplay) {
        cardsPanel.removeAll();
        
        System.out.println("=== Displaying " + musicalsToDisplay.size() + " musicals ===");
        
        for (Musical musical : musicalsToDisplay) {
            System.out.println("Creating card for: " + musical.getName());
            System.out.println("  - Image filename: " + musical.getImageFileName());
            System.out.println("  - Emoji: " + musical.getEmoji());
            
            
            MusicalCard card = new MusicalCard(
                musical.getName(),
                musical.getVenue(),
                musical.getRuntime(),
                musical.getBasePrice(),
                musical.getEmoji(),
                musical.getImageFileName()  
            );
            
            card.addViewButtonListener(e -> {
                mainFrame.showScheduleForMusical(musical);
            });
            
            cardsPanel.add(card);
        }
        
        cardsPanel.revalidate();
        cardsPanel.repaint();
    }
    
    private void filterMusicals() {
        String searchText = searchField.getText().toLowerCase();
        String category = (String) categoryFilter.getSelectedItem();
        
        List<Musical> filtered = new ArrayList<>();
        
        for (Musical musical : musicals) {
            boolean matchesSearch = searchText.isEmpty() || 
                                  searchText.equals("search for musicals...") ||
                                  musical.getName().toLowerCase().contains(searchText) ||
                                  musical.getVenue().toLowerCase().contains(searchText);
            
            boolean matchesCategory = category.equals("All Musicals") ||
                                     containsCategory(musical.getCategories(), category);
            
            if (matchesSearch && matchesCategory) {
                filtered.add(musical);
            }
        }
        
        displayMusicals(filtered);
    }
    
    private boolean containsCategory(String[] categories, String category) {
        for (String cat : categories) {
            if (cat.equalsIgnoreCase(category)) {
                return true;
            }
        }
        return false;
    }
    
    public void refresh() {
        loadMusicals();
        searchField.setText("Search for musicals...");
        categoryFilter.setSelectedIndex(0);
    }
}
