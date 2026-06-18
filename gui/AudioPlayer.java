package gui;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.sound.sampled.LineEvent;

/**
 * Manages audio playback for the application.
 * Supports background music, sound effects, and volume control.
 */
public class AudioPlayer {
    
    // Singleton instance
    private static AudioPlayer instance;
    
    // Audio clips storage
    private Map<String, Clip> clips;
    private Clip backgroundMusic;
    
    // Volume control (0.0 to 1.0)
    private float masterVolume = 1.0f;
    private float musicVolume = 0.8f;
    private float effectsVolume = 1.0f;
    
    // Mute states
    private boolean musicMuted = false;
    private boolean effectsMuted = false;
    
    private AudioPlayer() {
        clips = new HashMap<>();
    }
    
    /**
     * Gets the singleton instance
     */
    public static AudioPlayer getInstance() {
        if (instance == null) {
            instance = new AudioPlayer();
        }
        return instance;
    }
    
    /**
     * Loads an audio file into memory
     * @param name Identifier for this audio clip
     * @param filePath Path to audio file (e.g., "audio/click.wav")
     * @return true if loaded successfully
     */
    public boolean loadSound(String name, String filePath) {
        try {
            File audioFile = new File(filePath);
            if (!audioFile.exists()) {
                System.err.println("Audio file not found: " + filePath);
                return false;
            }
            
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            clips.put(name, clip);
            System.out.println("✓ Loaded audio: " + name);
            return true;
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("✗ Failed to load audio: " + name);
            
            return false;
        }
    }
    
    /**
     * Plays a sound effect once
     * @param name Name of the sound to play
     */
    public void playSound(String name) {
        if (effectsMuted) return;
        
        Clip clip = clips.get(name);
        if (clip != null) {
            // Stop if already playing
            if (clip.isRunning()) {
                clip.stop();
            }
            
            // Rewind to beginning
            clip.setFramePosition(0);
            
            // Set volume
            setClipVolume(clip, effectsVolume * masterVolume);
            
            // Play
            clip.start();
        }
    }
    
    /**
     * Starts playing background music on loop
     * @param filePath Path to music file
     */
    public void playBackgroundMusic(String filePath) {
        if (musicMuted) return;

        try {
            // Stop existing music
            stopBackgroundMusic();

            File audioFile = new File(filePath);
            if (!audioFile.exists()) {
                System.err.println("Music file not found: " + filePath);
                return;
            }

            System.out.println("Loading music file: " + filePath);

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioStream);

            // Set volume
            setClipVolume(backgroundMusic, musicVolume * masterVolume);

            // Add listener to verify looping
            backgroundMusic.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    System.out.println("Music clip stopped");
                }
                if (event.getType() == LineEvent.Type.START) {
                    System.out.println("Music clip started");
                }
            });

            // Loop continuously
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);

            System.out.println("✓ Background music playing (looping continuously)");
            System.out.println("  Duration: " + (backgroundMusic.getMicrosecondLength() / 1000000.0) + " seconds");

        } catch (Exception e) {
            System.err.println("✗ Failed to play background music: " + e.getMessage());
            e.printStackTrace();
        }
}
    
    /**
     * Stops background music
     */
    public void stopBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isRunning()) {
            backgroundMusic.stop();
            backgroundMusic.close();
        }
    }
    
    /**
     * Pauses background music
     */
    public void pauseBackgroundMusic() {
        if (backgroundMusic != null && backgroundMusic.isRunning()) {
            backgroundMusic.stop();
        }
    }
    
    /**
     * Resumes background music
     */
    public void resumeBackgroundMusic() {
        if (backgroundMusic != null && !musicMuted) {
            backgroundMusic.start();
        }
    }
    
    /**
     * Sets the volume for a specific clip
     * @param clip The clip to adjust
     * @param volume Volume level (0.0 to 1.0)
     */
    private void setClipVolume(Clip clip, float volume) {
        if (clip != null) {
            try {
                FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                float min = volumeControl.getMinimum();
                float max = volumeControl.getMaximum();
                
                // Convert linear volume (0-1) to decibels
                float gain = min + (max - min) * volume;
                volumeControl.setValue(gain);
                
            } catch (IllegalArgumentException e) {
                // Volume control not supported
            }
        }
    }
    
    /**
     * Sets master volume (affects all audio)
     * @param volume Volume level (0.0 to 1.0)
     */
    public void setMasterVolume(float volume) {
        this.masterVolume = Math.max(0.0f, Math.min(1.0f, volume));
        
        // Update background music volume
        if (backgroundMusic != null) {
            setClipVolume(backgroundMusic, musicVolume * masterVolume);
        }
    }
    
    /**
     * Sets music volume
     * @param volume Volume level (0.0 to 1.0)
     */
    public void setMusicVolume(float volume) {
        this.musicVolume = Math.max(0.0f, Math.min(1.0f, volume));
        
        if (backgroundMusic != null) {
            setClipVolume(backgroundMusic, musicVolume * masterVolume);
        }
    }
    
    /**
     * Sets sound effects volume
     * @param volume Volume level (0.0 to 1.0)
     */
    public void setEffectsVolume(float volume) {
        this.effectsVolume = Math.max(0.0f, Math.min(1.0f, volume));
    }
    
    /**
     * Toggles music mute
     */
    public void toggleMusicMute() {
        musicMuted = !musicMuted;
        
        if (musicMuted) {
            pauseBackgroundMusic();
        } else {
            resumeBackgroundMusic();
        }
    }
    
    /**
     * Toggles effects mute
     */
    public void toggleEffectsMute() {
        effectsMuted = !effectsMuted;
    }
    
    /**
     * Checks if music is muted
     */
    public boolean isMusicMuted() {
        return musicMuted;
    }
    
    /**
     * Checks if effects are muted
     */
    public boolean isEffectsMuted() {
        return effectsMuted;
    }
    
    /**
     * Gets current music volume
     */
    public float getMusicVolume() {
        return musicVolume;
    }
    
    /**
     * Gets current effects volume
     */
    public float getEffectsVolume() {
        return effectsVolume;
    }
    
    /**
     * Cleans up all audio resources
     */
    public void cleanup() {
        stopBackgroundMusic();
        
        for (Clip clip : clips.values()) {
            if (clip != null) {
                clip.close();
            }
        }
        
        clips.clear();
    }
    
    /**
     * Initializes all audio files for the application
     */
    public void initializeAudio() {
        System.out.println("\n=== Initializing Audio System ===");
        
        // Load sound effects
        loadSound("click", "audio/click.wav");
        loadSound("success", "audio/success.wav");
        loadSound("error", "audio/error.wav");
        loadSound("booking", "audio/booking_confirmed.wav");
        
        // Start background music
        playBackgroundMusic("audio/theatre_ambience.wav");
        
        System.out.println("=== Audio System Ready ===\n");
    }
}