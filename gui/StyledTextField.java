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

/**
 * Modern text field with rounded corners and focus effects.
 */
public class StyledTextField extends JTextField {
    
    public StyledTextField(String placeholder) {
        super(placeholder);
        setFont(new Font("Arial", Font.PLAIN, 14));
        setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 2, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        setPreferredSize(new Dimension(300, 45));
    }

    public StyledTextField(String placeholder, int columns) {
        super(placeholder, columns);
        setFont(new Font("Arial", Font.PLAIN, 14));
        setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 2, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (hasFocus()) {
            g2.setColor(new Color(139, 0, 0));
        } else {
            g2.setColor(new Color(200, 200, 200));
        }
        
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 10, 10);
        g2.dispose();
    }
}
