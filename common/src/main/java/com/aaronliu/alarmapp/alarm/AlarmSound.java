package com.aaronliu.alarmapp.alarm;

import com.codename1.media.Media;
import com.codename1.media.MediaManager;
import com.codename1.ui.Display;

import java.io.IOException;
import java.io.InputStream;

public class AlarmSound {

    private Media alarmMedia;
    private boolean looping = false;

    public void start() throws IOException {
        if (alarmMedia == null) {
            InputStream soundStream =
                    Display.getInstance().getResourceAsStream(
                            AlarmSound.class, "/alarm_1.mp3");

            if (soundStream == null) {
                throw new IOException(
                        "Could not find alarm.mp3");
            }

            try (InputStream stream = soundStream) {
                alarmMedia = MediaManager.createMedia(
                        stream, "audio/mpeg");
            }

            MediaManager.addCompletionHandler(
                    alarmMedia,
                    () -> {
                        if (looping) {
                            alarmMedia.play();
                        }
                    }
            );
        }

        looping = true;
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
    }
}