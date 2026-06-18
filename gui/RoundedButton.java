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
import java.awt.event.*;

/**
 * Custom button with rounded corners and hover effects.
 * Theatre-themed red colour scheme.
 */
public class RoundedButton extends JButton {
    private Color hoverBackgroundColor;
    private Color pressedBackgroundColor;
    private Color backgroundColor;
    private int cornerRadius = 15;

    public RoundedButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setFont(new Font("Arial", Font.BOLD, 14));
        
        // Theatre red theme
        backgroundColor = new Color(139, 0, 0); // Dark red
        hoverBackgroundColor = new Color(178, 34, 34); // Lighter red
        pressedBackgroundColor = new Color(100, 0, 0); // Darker red
        setForeground(Color.WHITE);
        setBackground(backgroundColor);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverBackgroundColor);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(backgroundColor);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(pressedBackgroundColor);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(hoverBackgroundColor);
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw rounded background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        g2.dispose();
        super.paintComponent(g);
    }

    /**
     * Sets the corner radius for rounded corners
     * @param radius Corner radius in pixels
     */
    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
    }

    /**
     * Sets custom colors for the button states
     * @param bg Normal background color
     * @param hover Hover background color
     * @param pressed Pressed background color
     */
    public void setButtonColors(Color bg, Color hover, Color pressed) {
        this.backgroundColor = bg;
        this.hoverBackgroundColor = hover;
        this.pressedBackgroundColor = pressed;
        setBackground(bg);
    }
}
