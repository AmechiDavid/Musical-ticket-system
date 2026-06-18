/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class ImageLoader {
    
    public static ImageIcon loadImage(String imageFileName, int width, int height) {
        System.out.println("=== loadImage() called ===");
        System.out.println("Filename: " + imageFileName);
        System.out.println("Size: " + width + "x" + height);
        
        if (imageFileName == null || imageFileName.isEmpty()) {
            System.out.println("✗ Filename is null/empty");
            return null;
        }
        
        try {
            File imageFile = new File("images/" + imageFileName);
            System.out.println("Full path: " + imageFile.getAbsolutePath());
            System.out.println("Exists: " + imageFile.exists());
            
            if (!imageFile.exists()) {
                System.err.println("✗ File not found!");
                return null;
            }
            
            BufferedImage originalImage = ImageIO.read(imageFile);
            if (originalImage == null) {
                System.err.println("✗ Could not read image (corrupt?)");
                return null;
            }
            
            System.out.println("Original: " + originalImage.getWidth() + "x" + originalImage.getHeight());
            
            Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            System.out.println("✓ Image loaded and scaled!");
            
            return new ImageIcon(scaledImage);
            
        } catch (Exception e) {
            System.err.println("✗ Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    public static JPanel createImagePanel(String imageFileName, int width, int height, String fallbackEmoji) {
        System.out.println("\n=== createImagePanel() ===");
        System.out.println("Requested: " + width + "x" + height);
        System.out.println("Filename: " + imageFileName);
        
        ImageIcon imageIcon = loadImage(imageFileName, width, height);
        
        if (imageIcon != null) {
            System.out.println("✓ Creating JPanel with image");
            
            // Create panel with image
            JPanel panel = new JPanel(new BorderLayout());
            panel.setPreferredSize(new Dimension(width, height));
            panel.setOpaque(true);
            panel.setBackground(Color.BLACK); // Black background for any gaps
            
            JLabel imageLabel = new JLabel(imageIcon);
            imageLabel.setHorizontalAlignment(JLabel.CENTER);
            imageLabel.setVerticalAlignment(JLabel.CENTER);
            
            panel.add(imageLabel, BorderLayout.CENTER);
            
            System.out.println("✓ Image panel created successfully\n");
            return panel;
            
        } else {
            System.out.println("✗ Using gradient fallback");
            
            // Fallback to gradient
            GradientPanel panel = new GradientPanel(
                ThemeColors.PRIMARY_DARK,
                ThemeColors.PRIMARY
            );
            panel.setPreferredSize(new Dimension(width, height));
            panel.setLayout(new GridBagLayout());
            
            if (fallbackEmoji != null && !fallbackEmoji.isEmpty()) {
                JLabel emojiLabel = new JLabel(fallbackEmoji);
                emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 72));
                panel.add(emojiLabel);
            }
            
            System.out.println("✓ Gradient panel created\n");
            return panel;
        }
    }
}