package com.fsrd.dealer;

import android.app.Application;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class DealerApplication extends Application {
    
    @Override
    public void onCreate() {
        super.onCreate();
    }
}
