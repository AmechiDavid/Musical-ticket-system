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
 * Panel with gradient background.
 * Can be horizontal or vertical gradient.
 */
public class GradientPanel extends JPanel {
    private Color color1;
    private Color color2;
    private boolean vertical = false;

    /**
     * Creates a horizontal gradient panel
     * @param color1 Start colour
     * @param color2 End colour
     */
    public GradientPanel(Color color1, Color color2) {
        this.color1 = color1;
        this.color2 = color2;
    }

    /**
     * Creates a gradient panel
     * @param color1 Start colour
     * @param color2 End colour
     * @param vertical True for vertical gradient, false for horizontal
     */
    public GradientPanel(Color color1, Color color2, boolean vertical) {
        this.color1 = color1;
        this.color2 = color2;
        this.vertical = vertical;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int w = getWidth();
        int h = getHeight();
        
        GradientPaint gp;
        if (vertical) {
            gp = new GradientPaint(0, 0, color1, 0, h, color2);
        } else {
            gp = new GradientPaint(0, 0, color1, w, 0, color2);
        }
        
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
        g2d.dispose();
    }
}
