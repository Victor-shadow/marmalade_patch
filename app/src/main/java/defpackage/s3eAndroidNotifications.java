package defpackage;

import com.nikka.shadowfight.LocalNotifications;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eAndroidNotifications.smali */
public final class s3eAndroidNotifications {
    public void createScheduledNotification(String str, String str2, int i) {
        LocalNotifications.schedule(str, str2, i);
    }

    public void removeAllNotifications() {
        LocalNotifications.cancelAll();
    }

    public void removeNotification(String str) {
        LocalNotifications.cancel(str);
    }

    public void onPause() {
    }

    public void onResume() {
    }
}
