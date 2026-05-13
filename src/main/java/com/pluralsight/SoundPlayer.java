package com.pluralsight;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundPlayer {
public static void playSound(String fileName) {
    try {
        // Your exact sounds folder path
        File soundFile = new File("C:\\pluralsight\\Workbook -5\\Week 6 Fighter App DEMO\\src\\sounds\\" + fileName);

        // Prints the full path so you can confirm it is looking in the right place
        System.out.println("Looking for sound at: " + soundFile.getAbsolutePath());

        AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();

        // Wait for the sound to finish before continuing
        Thread.sleep(clip.getMicrosecondLength() / 1000);

    } catch (UnsupportedAudioFileException e) {
        System.out.println("Unsupported audio file format: " + fileName);
    } catch (IOException e) {
        System.out.println("Could not read the audio file: " + fileName);
    } catch (LineUnavailableException e) {
        System.out.println("Audio line is unavailable.");
    } catch (InterruptedException e) {
        System.out.println("Sound was interrupted.");
    }
}
}

