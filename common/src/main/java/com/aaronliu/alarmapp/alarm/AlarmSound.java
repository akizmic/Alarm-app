package com.aaronliu.alarmapp.alarm;

import com.codename1.media.Media;
import com.codename1.media.MediaManager;
import com.codename1.ui.Display;

import java.io.IOException;
import java.io.InputStream;

public class AlarmSound {

    private Media alarmMedia;
    private InputStream soundStream;
    private boolean looping = false;

    public void start() throws IOException {
        if (alarmMedia == null) {
             soundStream =
                    Display.getInstance().getResourceAsStream(
                            AlarmSound.class, "/alarm_1.mp3");

            if (soundStream == null) {
                throw new IOException(
                        "Could not find alarm_1.mp3");
            }

            
                alarmMedia = MediaManager.createMedia(
                        soundStream, 
                        "audio/mpeg",

                        () -> {
                            if (looping && alarmMedia != null) {
                                alarmMedia.setTime((0));
                                alarmMedia.play();

    
                        }
                    }
            );
        }

        looping = true;
        alarmMedia.setTime(0);
        alarmMedia.play();
    }

    public void stop() {
        looping = false;

        if (alarmMedia != null) {
            alarmMedia.pause();
        }
    }

    public void cleanup() {
        looping = false;

        if (alarmMedia != null) {
            alarmMedia.cleanup();
            alarmMedia = null;
        }
        if (soundStream != null){
            try {
                soundStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            soundStream = null;
        }
    }
}