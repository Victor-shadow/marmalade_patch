package com.marmalade.studio.android.gcm;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/s3eGCMClientReceiverBase.smali */
public class s3eGCMClientReceiverBase extends BroadcastReceiver {
    private static final String CHANNEL = "s3eGCMClient";
    protected Context m_Context;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.m_Context = context;
    }

    protected String getGameTitle() {
        String string = this.m_Context.getSharedPreferences("game_notification_prefs", 0).getString("game_title", null);
        if (string != null) {
            return string;
        }
        CharSequence applicationLabel = this.m_Context.getPackageManager().getApplicationLabel(this.m_Context.getApplicationInfo());
        return applicationLabel == null ? "" : applicationLabel.toString();
    }

    protected int getIconId() {
        int i = this.m_Context.getSharedPreferences("game_notification_prefs", 0).getInt("icon_id", 0);
        return i != 0 ? i : this.m_Context.getApplicationInfo().icon;
    }

    protected void sendNotification(String str, int i, boolean z) {
        NotificationManager notificationManager = (NotificationManager) this.m_Context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, getGameTitle(), 3));
        }
        Notification.Builder builder = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this.m_Context, CHANNEL) : new Notification.Builder(this.m_Context);
        builder.setSmallIcon(getIconId()).setContentTitle(getGameTitle()).setContentText(str).setAutoCancel(true).setDefaults(-1);
        if (z) {
            builder.setStyle(new Notification.BigTextStyle().bigText(str));
        }
        if (!z) {
            builder.setOnlyAlertOnce(true);
        }
        Intent launchIntentForPackage = this.m_Context.getPackageManager().getLaunchIntentForPackage(this.m_Context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(z ? DriveFile.MODE_READ_ONLY : 1073741824);
            int i2 = z ? 0 : 1073741824;
            if (Build.VERSION.SDK_INT >= 23) {
                i2 |= 67108864;
            }
            builder.setContentIntent(PendingIntent.getActivity(this.m_Context, z ? 0 : i, launchIntentForPackage, i2));
        }
        notificationManager.notify(i, builder.build());
    }
}
