/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author amech
 */
// Main.java - Application entry point
import javax.swing.*;
import data.CSVDataManager;
import gui.AudioPlayer; 

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        CSVDataManager dataManager = new CSVDataManager();
        dataManager.createSampleData();
        
        // === AUDIO INITIALIZATION ===
        System.out.println("\n========================================");
        System.out.println("STARTING AUDIO INITIALIZATION");
        System.out.println("========================================");

        AudioPlayer audioPlayer = AudioPlayer.getInstance();
        audioPlayer.initializeAudio();

        System.out.println("========================================");
        System.out.println("AUDIO INITIALIZATION COMPLETE");
        System.out.println("========================================\n");
        
        // Cleanup on exit
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            audioPlayer.cleanup();
        }));
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
