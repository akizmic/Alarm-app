
package com.aaronliu.alarmapp.alarm;

import com.codename1.media.Media;
import com.codename1.media.MediaManager;
import com.codename1.ui.Display;
import com.codename1.ui.Form;
import com.codename1.ui.util.UITimer;
import java.io.IOException;
import java.io.InputStream;

public class AlarmSound {

    private Media alarmMedia;
    private InputStream soundStream;
    private boolean looping = false;

    private UITimer volumeTimer;
    private int currentVolume = 50;

    public void start(Form parent) throws IOException {
        if (alarmMedia == null) {
            soundStream =
                    Display.getInstance().getResourceAsStream(
                            AlarmSound.class, "/alarm_1.mp3");
            if (soundStream == null) {
                throw new IOException(
                        "Could not find alarm_1.mp3");
            }
            // Keeps the alarm playing until the user solves the puzzle,
            // rather than allowing the sound to stop after one playback.
            alarmMedia = MediaManager.createMedia(
                    soundStream,
                    "audio/mpeg",
                    () -> {
                        if (looping && alarmMedia != null) {
                            alarmMedia.setTime(0);
                            alarmMedia.play();
                        }
                    }
            );
        }

        looping = true;

        // Start at a low volume.
        // currentVolume = 100;
        alarmMedia.setTime(0);
        alarmMedia.play();

        // Start at 50% volume.
        currentVolume = 50;
        alarmMedia.setVolume(currentVolume);

        // Increase volume every second.
        volumeTimer = new UITimer(() -> increaseVolume());

        volumeTimer.schedule(1000, true, parent);
    }

    private void increaseVolume() {
        if (!looping || alarmMedia == null) {
            return;
        }

        currentVolume += 10;

        if (currentVolume >= 100) {
            currentVolume = 100;
            volumeTimer.cancel();
        }

        alarmMedia.setVolume(currentVolume);
    }

    public void stop() {
        looping = false;

        if (volumeTimer != null) {
            volumeTimer.cancel();
            volumeTimer = null;
        }

        if (alarmMedia != null) {
            alarmMedia.pause();
            alarmMedia.setTime(0);
        }
        currentVolume = 50;
    }

    public void cleanup() {
        stop();

        if (alarmMedia != null) {
            alarmMedia.cleanup();
            alarmMedia = null;
        }

        if (soundStream != null) {
            try {
                soundStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            soundStream = null;
        }
    }
}
