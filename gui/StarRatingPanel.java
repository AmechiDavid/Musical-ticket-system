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
import java.awt.*;

/**
 * Custom component for displaying star ratings
 */
public class StarRatingPanel extends JPanel {
    private int rating; // 1-5
    private Color starColor;
    private int starSize;
    
    public StarRatingPanel(int rating, Color starColor, int starSize) {
        this.rating = Math.min(5, Math.max(1, rating)); // Ensure 1-5
        this.starColor = starColor;
        this.starSize = starSize;
        
        setOpaque(false);
        setLayout(new FlowLayout(FlowLayout.LEFT, 2, 0));
        
        createStars();
    }
    
    public StarRatingPanel(int rating) {
        this(rating, new Color(255, 215, 0), 18); // Default: 5 stars, gold, 18px
    }
    
    private void createStars() {
        for (int i = 0; i < 5; i++) {
            JLabel star = new JLabel("★");
            star.setFont(new Font("Dialog", Font.PLAIN, starSize));
            star.setForeground(i < rating ? starColor : new Color(200, 200, 200));
            add(star);
        }
    }
    
    public void setRating(int rating) {
        this.rating = Math.min(5, Math.max(1, rating));
        removeAll();
        createStars();
        revalidate();
        repaint();
    }
}

