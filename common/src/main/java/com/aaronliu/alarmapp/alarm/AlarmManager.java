
package com.aaronliu.alarmapp.alarm;

import java.util.Calendar;

public class AlarmManager {

    private long  alarmTime;

    private boolean alarmEnabled = false;


    public void setAlarm(int hour, int minute) {
        if (hour < 0 || hour > 23 ||
                minute < 0 || minute > 59) {
            throw new IllegalArgumentException(
                    "Invalid alarm time");
        }

        Calendar now = Calendar.getInstance();
        Calendar selected = Calendar.getInstance();

        selected.set(Calendar.HOUR_OF_DAY, hour);
        selected.set(Calendar.MINUTE, minute);
        selected.set(Calendar.SECOND, 0);
        selected.set(Calendar.MILLISECOND, 0);
        // Schedules the alarm for the next day if the selected
        // time has already passed, rather than triggering it immediately.
        if(!selected.after(now)) {
            selected.add(Calendar.DAY_OF_YEAR, 1);

        }
        alarmTime = selected.getTimeInMillis();
        alarmEnabled = true;
    }

    public void disableAlarm() {
        alarmEnabled = false;
    }

    public boolean isAlarmEnabled() {
        return alarmEnabled;
    }
    // Disable the alarm after triggering so the timer
    // does not trigger it repeatedly on subsequent checks.
    public boolean checkAlarm() {
        if (!alarmEnabled) {
            return false;
        }

        long currentTime = System.currentTimeMillis();


        if (currentTime >= alarmTime) {

            alarmEnabled = false;

            return true;
        }

        return false;
    }
}
