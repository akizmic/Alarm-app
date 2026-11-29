
package com.aaronliu.alarmapp.alarm;

import java.util.Calendar;

public class AlarmManager {

    private int alarmHour;
    private int alarmMinute;

    private boolean alarmEnabled = false;

    private int lastTriggeredDay = -1;
    private int lastTriggeredYear = -1;

    public void setAlarm(int hour, int minute) {
        if (hour < 0 || hour > 23 ||
                minute < 0 || minute > 59) {
            throw new IllegalArgumentException(
                    "Invalid alarm time");
        }

        alarmHour = hour;
        alarmMinute = minute;
        alarmEnabled = true;
    }

    public void disableAlarm() {
        alarmEnabled = false;
    }

    public boolean isAlarmEnabled() {
        return alarmEnabled;
    }

    public boolean checkAlarm() {
        if (!alarmEnabled) {
            return false;
        }

        Calendar now = Calendar.getInstance();

        int currentHour = now.get(Calendar.HOUR_OF_DAY);
        int currentMinute = now.get(Calendar.MINUTE);

        int currentDay = now.get(Calendar.DAY_OF_YEAR);
        int currentYear = now.get(Calendar.YEAR);

        if (currentHour == alarmHour &&
                currentMinute == alarmMinute &&
                (currentDay != lastTriggeredDay ||
                currentYear != lastTriggeredYear)) {

            lastTriggeredDay = currentDay;
            lastTriggeredYear = currentYear;

            alarmEnabled = false;

            return true;
        }

        return false;
    }
}
