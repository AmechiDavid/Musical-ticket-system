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
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;

/**
 * Styled combo box with modern appearance.
 */
public class ModernComboBox<E> extends JComboBox<E> {
    
    public ModernComboBox(E[] items) {
        super(items);
        setFont(new Font("Arial", Font.PLAIN, 14));
        setPreferredSize(new Dimension(200, 40));
        setBackground(Color.RED);
        setForeground(Color.WHITE);
        
        // Custom UI for modern look
        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton("▼");
                button.setBackground(new Color(139, 0, 0));
                button.setForeground(Color.RED);
                button.setBorder(BorderFactory.createEmptyBorder());
                return button;
            }
        });
    }
}
