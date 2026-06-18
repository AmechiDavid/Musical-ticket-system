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
 * Custom panel with rounded corners and optional shadow effect.
 */
public class RoundedPanel extends JPanel {
    private Color backgroundColor;
    private int cornerRadius = 20;
    private boolean drawShadow = true;

    public RoundedPanel(int radius) {
        super();
        this.cornerRadius = radius;
        setOpaque(false);
        backgroundColor = Color.WHITE;
    }

    public RoundedPanel() {
        this(20);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw shadow
        if (drawShadow) {
            g2.setColor(new Color(0, 0, 0, 30));
            g2.fillRoundRect(4, 4, getWidth() - 4, getHeight() - 4, cornerRadius, cornerRadius);
        }

        // Draw background
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, cornerRadius, cornerRadius);

        g2.dispose();
        super.paintComponent(g);
    }

    /**
     * Sets the background color of the panel
     * @param color Background color
     */
    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        repaint();
    }

    /**
     * Sets whether to draw shadow
     * @param shadow True to draw shadow, false otherwise
     */
    public void setShadow(boolean shadow) {
        this.drawShadow = shadow;
        repaint();
    }
}
