package com.pluralsight;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

    public class SoundPlayer {

        public static void playSound(String filePath) {
            try {
                File soundFile = new File(filePath);
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();

                // Wait for the sound to finish before continuing.
                Thread.sleep(clip.getMicrosecondLength() / 1000);

            } catch (UnsupportedAudioFileException e) {
                System.out.println("Unsupported audio file format: " + filePath);
            } catch (IOException e) {
                System.out.println("Could not read the audio file: " + filePath);
            } catch (LineUnavailableException e) {
                System.out.println("Audio line is unavailable.");
            } catch (InterruptedException e) {
                System.out.println("Sound was interrupted.");
            }
        }
    }


