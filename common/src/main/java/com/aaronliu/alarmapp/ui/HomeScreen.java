
package com.aaronliu.alarmapp.ui;
import com.aaronliu.alarmapp.alarm.AlarmSound;
import com.codename1.ui.Button;
import com.codename1.ui.Component;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.spinner.TimeSpinner3D;
import com.codename1.ui.util.UITimer;
import com.aaronliu.alarmapp.alarm.AlarmManager;
import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.io.IOException;


public class HomeScreen extends Form {

    private Label currentTimeLabel;
    private Label selectedAlarmLabel;
    private Label statusLabel;
    private AlarmManager alarmManager;
    private AlarmSound alarmSound;

    private TimeSpinner3D alarmTimePicker;
    private Button toggleAlarmButton;

    private boolean alarmActive = false;

    public HomeScreen() {
        super("", BoxLayout.y());
        getContentPane().setUIID("AppContent");
        currentTimeLabel = new Label();
        selectedAlarmLabel = new Label();
        statusLabel = new Label("Alarm is currently off");
        alarmManager = new AlarmManager();
        alarmSound = new AlarmSound();
        //Used a TimeSpinner3D since the native picker is only incrementable by 5 minutes
        alarmTimePicker = new TimeSpinner3D(1);
        alarmTimePicker.setUIID("AlarmTimePicker");
        alarmTimePicker.setMinuteStep(1);
        alarmTimePicker.setShowMeridiem(true);

        Calendar now = Calendar.getInstance();

        int currentHour = now.get(Calendar.HOUR);
        if (currentHour == 0) {
            currentHour = 12;
        }

        alarmTimePicker.setCurrentHour(currentHour);
        alarmTimePicker.setCurrentMinute(
                now.get(Calendar.MINUTE));
        alarmTimePicker.setCurrentMeridiem(
                now.get(Calendar.AM_PM) == Calendar.PM);

        toggleAlarmButton = new Button("Activate Alarm");

        buildHomeScreen();
        updateCurrentTime();
        updateSelectedAlarmTime();

        toggleAlarmButton.addActionListener(event ->
                toggleAlarm());

        new UITimer(() -> {
            updateCurrentTime();
            updateSelectedAlarmTime();

            if (alarmManager.checkAlarm()) {

                statusLabel.setText("Alarm is ringing!");

                // Keeps alarm control in HomeScreen rather than making
                // the PuzzleScreen directly depend on the alarm classes.
                PuzzleScreen puzzleScreen = new PuzzleScreen(() -> {
                    alarmSound.stop();

                    alarmActive = false;
                    alarmTimePicker.setEnabled(true);
                    toggleAlarmButton.setText("Activate Alarm");
                    statusLabel.setText("Alarm stopped!");

                 HomeScreen.this.show();
                });

                try {
                    alarmSound.start(puzzleScreen);
                } catch (IOException e) {
                    statusLabel.setText("Could not play alarm sound");
                    e.printStackTrace();
                }

                puzzleScreen.show();
            }
        }).schedule(1000, true, this);
    }

    private void buildHomeScreen() {
        
        Label appTitle = new Label("Alarm App");
        appTitle.setUIID("AppHeading");
        appTitle.setAlignment(Component.CENTER);
        add(appTitle);

        Label currentHeading = new Label("Current Time");
        currentHeading.setUIID("SectionHeading");

        currentTimeLabel.setUIID("ClockText");

        Label alarmHeading = new Label("Set Your Alarm");
        alarmHeading.setUIID("SectionHeading");

        selectedAlarmLabel.setUIID("AlarmText");

        toggleAlarmButton.setUIID("AlarmButton");

        statusLabel.setUIID("AlarmStatus");

        add(currentHeading);
        add(currentTimeLabel);

        add(alarmHeading);
        add(alarmTimePicker);

        add(selectedAlarmLabel);
        add(toggleAlarmButton);
        add(statusLabel);
    }

    private void updateCurrentTime() {
        SimpleDateFormat timeFormat =
                new SimpleDateFormat("hh:mm:ss a");

        currentTimeLabel.setText(
                timeFormat.format(new Date()));
    }

    private void updateSelectedAlarmTime() {
        int selectedTime =
                (Integer) alarmTimePicker.getValue();

        Calendar selected = Calendar.getInstance();

        selected.set(Calendar.HOUR_OF_DAY, selectedTime / 60);
        selected.set(Calendar.MINUTE, selectedTime % 60);

        SimpleDateFormat timeFormat =
                new SimpleDateFormat("hh:mm a");

        selectedAlarmLabel.setText(
                "Selected Alarm: "
                + timeFormat.format(selected.getTime()));
    }

    private void toggleAlarm() {
        if (alarmActive) {
            alarmManager.disableAlarm();
            alarmSound.stop();

            alarmActive = false;
            alarmTimePicker.setEnabled(true);
            toggleAlarmButton.setText("Activate Alarm");
            statusLabel.setText("Alarm is currently off");

        } else {
            int selectedTime =
                    (Integer) alarmTimePicker.getValue();

            int hour = selectedTime / 60;
            int minute = selectedTime % 60;

            alarmManager.setAlarm(hour, minute);

            alarmActive = true;
            alarmTimePicker.setEnabled(false);

            toggleAlarmButton.setText("Deactivate Alarm");
            statusLabel.setText("Alarm is active");
        }
    }
}
