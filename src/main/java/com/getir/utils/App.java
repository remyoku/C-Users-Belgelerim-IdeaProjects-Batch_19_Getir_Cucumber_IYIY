package com.getir.utils;

public enum App {

    Getir("com.getir.casestudy.dev","com.getir.casestudy.modules.splash.ui.SplashActivity");

    public final String appPackage;
    public final String appActivity;

    App(String appPackage, String appActivity) {
        this.appPackage = appPackage;
        this.appActivity = appActivity;
    }
}
