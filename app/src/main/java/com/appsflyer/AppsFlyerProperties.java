package com.appsflyer;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/AppsFlyerProperties.smali */
public final class AppsFlyerProperties {
    public static final String AF_KEY = "AppsFlyerKey";
    public static final String APP_ID = "appid";
    public static final String APP_USER_ID = "AppUserId";
    public static final String COLLECT_ANDROID_ID = "collectAndroidId";
    public static final String COLLECT_IMEI = "collectIMEI";
    public static final String COLLECT_MAC = "collectMAC";
    public static final String CURRENCY_CODE = "currencyCode";
    public static final String DEVICE_TRACKING_DISABLED = "deviceTrackingDisabled";
    private static final AppsFlyerProperties INSTANCE = new AppsFlyerProperties();
    public static final String IS_UPDATE = "IS_UPDATE";
    public static final String USE_HTTP_FALLBACK = "useHttpFallback";
    private final Map<String, String> properties = new HashMap();

    private AppsFlyerProperties() {
    }

    public static AppsFlyerProperties getInstance() {
        return INSTANCE;
    }

    public synchronized void set(String str, String str2) {
        this.properties.put(str, str2);
    }

    public void set(String str, boolean z) {
        set(str, Boolean.toString(z));
    }

    public synchronized String get(String str) {
        return this.properties.get(str);
    }

    public boolean getBoolean(String str, boolean z) {
        String str2 = get(str);
        return str2 == null ? z : Boolean.parseBoolean(str2);
    }
}
