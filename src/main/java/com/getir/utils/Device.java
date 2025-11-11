package com.getir.utils;

public enum Device {

    Redmi_Note_8_Pro("fy8tp7twqcq8vowc",
            "11",
            "Redmi_Note_8_Pro",
            "Android",
            "uiautomator2"),
    Samsung_S23_Ultra("R58N32XXXXXX",
            "13",
            "Samsung_S23_Ultra",
            "Android",
            "uiautomator2");

    public final String udid;
    public final String version;
    public final String deviceName;
    public final String platformName;
    public final String automationName;

    Device(String udid, String version, String deviceName, String platformName, String automationName) {
        this.udid = udid;
        this.version = version;
        this.deviceName = deviceName;
        this.platformName = platformName;
        this.automationName = automationName;
    }
}
