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
 * Card component for displaying showtime information.
 * Shows date, time, day, available seats, and book button.
 */
public class ShowtimeCard extends RoundedPanel {
    private JLabel dateLabel;
    private JLabel monthLabel;
    private JLabel timeLabel;
    private JLabel dayLabel;
    private JLabel seatsLabel;
    private RoundedButton bookButton;

    public ShowtimeCard(String date, String month, String time, String day, int availableSeats) {
        super(10);
        setLayout(new BorderLayout(15, 0));
        setPreferredSize(new Dimension(700, 90));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Date box
        RoundedPanel dateBox = new RoundedPanel(10);
        dateBox.setBackgroundColor(new Color(255, 240, 240));
        dateBox.setPreferredSize(new Dimension(80, 60));
        dateBox.setLayout(new BorderLayout());
        dateBox.setShadow(false);

        JPanel dateContent = new JPanel();
        dateContent.setOpaque(false);
        dateContent.setLayout(new BoxLayout(dateContent, BoxLayout.Y_AXIS));

        dateLabel = new JLabel(date);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 28));
        dateLabel.setForeground(new Color(139, 0, 0));
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        monthLabel = new JLabel(month);
        monthLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        monthLabel.setForeground(new Color(178, 34, 34));
        monthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dateContent.add(dateLabel);
        dateContent.add(monthLabel);
        dateBox.add(dateContent, BorderLayout.CENTER);

        // Time info
        JPanel timePanel = new JPanel();
        timePanel.setOpaque(false);
        timePanel.setLayout(new BoxLayout(timePanel, BoxLayout.Y_AXIS));

        timeLabel = new JLabel(time);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 18));

        dayLabel = new JLabel(day);
        dayLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        dayLabel.setForeground(new Color(100, 100, 100));

        timePanel.add(timeLabel);
        timePanel.add(Box.createVerticalStrut(5));
        timePanel.add(dayLabel);

        // Seats and button panel
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        JPanel seatsPanel = new JPanel();
        seatsPanel.setOpaque(false);
        seatsPanel.setLayout(new BoxLayout(seatsPanel, BoxLayout.Y_AXIS));

        JLabel seatsTitle = new JLabel("Available Seats");
        seatsTitle.setFont(new Font("Arial", Font.PLAIN, 11));
        seatsTitle.setForeground(new Color(100, 100, 100));
        seatsTitle.setAlignmentX(Component.RIGHT_ALIGNMENT);

        seatsLabel = new JLabel(availableSeats + " seats");
        seatsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        seatsLabel.setForeground(availableSeats < 20 ? new Color(255, 140, 0) : new Color(34, 139, 34));
        seatsLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        seatsPanel.add(seatsTitle);
        seatsPanel.add(seatsLabel);

        bookButton = new RoundedButton("Book Now");
        bookButton.setPreferredSize(new Dimension(130, 45));

        rightPanel.add(seatsPanel);
        rightPanel.add(bookButton);

        // Add all components
        add(dateBox, BorderLayout.WEST);
        add(timePanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    /**
     * Adds action listener to the book button
     * @param listener ActionListener to add
     */
    public void addBookButtonListener(java.awt.event.ActionListener listener) {
        bookButton.addActionListener(listener);
    }
}
