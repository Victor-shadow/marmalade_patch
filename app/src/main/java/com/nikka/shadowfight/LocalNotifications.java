package com.nikka.shadowfight;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/shadowfight/LocalNotifications.smali */
public final class LocalNotifications extends BroadcastReceiver {
    private static final String CHANNEL = "shadowpvp_local";
    private static final String MESSAGE = "message";
    private static final String PREF = "scheduled_notifications";

    public static void schedule(String str, String str2, int i) {
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null || str == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LocalNotifications.class);
        intent.putExtra(MESSAGE, str2);
        intent.setAction(String.valueOf(actionPrefix(activity)) + str);
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, 0, intent, 134217728 | immutableFlag());
        AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + (((long) Math.max(0, i)) * 1000);
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(2, jElapsedRealtime, broadcast);
        } else {
            alarmManager.set(2, jElapsedRealtime, broadcast);
        }
        HashSet hashSet = new HashSet(activity.getSharedPreferences(PREF, 0).getStringSet("keys", new HashSet()));
        hashSet.add(str);
        activity.getSharedPreferences(PREF, 0).edit().putStringSet("keys", hashSet).apply();
    }

    public static void cancel(String str) {
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null || str == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LocalNotifications.class);
        intent.setAction(String.valueOf(actionPrefix(activity)) + str);
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, 0, intent, 536870912 | immutableFlag());
        if (broadcast != null) {
            AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.cancel(broadcast);
            }
            broadcast.cancel();
        }
        HashSet hashSet = new HashSet(activity.getSharedPreferences(PREF, 0).getStringSet("keys", new HashSet()));
        hashSet.remove(str);
        activity.getSharedPreferences(PREF, 0).edit().putStringSet("keys", hashSet).apply();
    }

    public static void cancelAll() {
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null) {
            return;
        }
        Iterator it = new HashSet(activity.getSharedPreferences(PREF, 0).getStringSet("keys", new HashSet())).iterator();
        while (it.hasNext()) {
            cancel((String) it.next());
        }
    }

    private static String actionPrefix(Context context) {
        return String.valueOf(context.getPackageName()) + ".notify.";
    }

    private static int immutableFlag() {
        return Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, "Game notifications", 3));
        }
        CharSequence charSequenceLoadLabel = context.getApplicationInfo().loadLabel(context.getPackageManager());
        String stringExtra = intent.getStringExtra(MESSAGE);
        Notification.Builder builder = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(context, CHANNEL) : new Notification.Builder(context);
        Notification.Builder contentTitle = builder.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(charSequenceLoadLabel);
        if (stringExtra == null) {
            stringExtra = "";
        }
        contentTitle.setContentText(stringExtra).setAutoCancel(true);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(335544320);
            builder.setContentIntent(PendingIntent.getActivity(context, 0, launchIntentForPackage, 134217728 | immutableFlag()));
        }
        String action = intent.getAction();
        notificationManager.notify(action == null ? 0 : action.hashCode(), builder.build());
        String strActionPrefix = actionPrefix(context);
        if (action != null && action.startsWith(strActionPrefix)) {
            String strSubstring = action.substring(strActionPrefix.length());
            HashSet hashSet = new HashSet(context.getSharedPreferences(PREF, 0).getStringSet("keys", new HashSet()));
            if (hashSet.remove(strSubstring)) {
                context.getSharedPreferences(PREF, 0).edit().putStringSet("keys", hashSet).apply();
            }
        }
    }
}
