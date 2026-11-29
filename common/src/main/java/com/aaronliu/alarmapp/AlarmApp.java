
package com.aaronliu.alarmapp;

import com.codename1.system.Lifecycle;
import com.aaronliu.alarmapp.ui.HomeScreen;

public class AlarmApp extends Lifecycle {

    @Override
    public void runApp() {
        HomeScreen homeScreen = new HomeScreen();
        homeScreen.show();
    }
}
