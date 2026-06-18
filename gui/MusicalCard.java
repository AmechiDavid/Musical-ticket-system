/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author amech
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Beautiful card component for displaying musical information.
 * Includes image, title, venue, runtime, price, and view button.
 */
public class MusicalCard extends RoundedPanel {
    private JLabel titleLabel;
    private JLabel venueLabel;
    private JLabel runtimeLabel;
    private JLabel priceLabel;
    private JLabel emojiLabel;
    private RoundedButton viewButton;
    private Color hoverColor = new Color(245, 245, 245);
    private Color normalColor = Color.WHITE;

    public MusicalCard(String title, String venue, String runtime, double price, String emoji, String imageFileName) {
        super(15);
        setLayout(new BorderLayout(10, 10));
        setPreferredSize(new Dimension(280, 340));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        
       JPanel imagePanel = ImageLoader.createImagePanel(imageFileName, 260, 140, emoji);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(new EmptyBorder(10, 5, 10, 5));

        // Title
        titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Rating stars
        JLabel ratingLabel = new JLabel("<html>&#9733; &#9733; &#9733; &#9733; &#9733;</html>");
        ratingLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        ratingLabel.setForeground(new Color(255, 215, 0));
        ratingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Venue
        venueLabel = new JLabel("📍 " + venue);
        venueLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        venueLabel.setForeground(new Color(100, 100, 100));
        venueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Runtime
        runtimeLabel = new JLabel("⏱️ " + runtime);
        runtimeLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        runtimeLabel.setForeground(new Color(100, 100, 100));
        runtimeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoPanel.add(titleLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(ratingLabel);
        infoPanel.add(Box.createVerticalStrut(8));
        infoPanel.add(venueLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(runtimeLabel);

        // Bottom panel with price and button
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(10, 5, 5, 5));

        priceLabel = new JLabel("From £" + String.format("%.2f", price));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        priceLabel.setForeground(new Color(139, 0, 0));

        viewButton = new RoundedButton("View Shows");
        viewButton.setPreferredSize(new Dimension(120, 35));

        bottomPanel.add(priceLabel, BorderLayout.WEST);
        bottomPanel.add(viewButton, BorderLayout.EAST);

        // Add all components
        add(imagePanel, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Hover effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackgroundColor(hoverColor);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackgroundColor(normalColor);
            }
        });
    }

    /**
     * Adds action listener to the view button
     * @param listener ActionListener to add
     */
    public void addViewButtonListener(java.awt.event.ActionListener listener) {
        viewButton.addActionListener(listener);
    }

    /**
     * Gets the view button component
     * @return The view button
     */
    public JButton getViewButton() {
        return viewButton;
    }
}