package android.support.v4.app;

import android.app.ActivityManager;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/app/ActivityManagerCompatKitKat.smali */
class ActivityManagerCompatKitKat {
    ActivityManagerCompatKitKat() {
    }

    public static boolean isLowRamDevice(ActivityManager am) {
        return am.isLowRamDevice();
    }
}
