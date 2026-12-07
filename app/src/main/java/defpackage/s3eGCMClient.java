package defpackage;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.v4.widget.ExploreByTouchHelper;
import android.util.Log;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;
import com.marmalade.studio.android.gcm.GcmRegistration;
import com.marmalade.studio.android.gcm.s3eGCMClientBroadcastReceiver;
import com.marmalade.studio.android.gcm.s3eGCMClientLocalReceiver;
import java.util.Calendar;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eGCMClient.smali */
public final class s3eGCMClient {
    private static Context context;
    private static final GcmRegistration registration = new GcmRegistration();
    private static final GcmRegistration.Clock clock = new GcmRegistration.Clock() { // from class: s3eGCMClient.1
        @Override // com.marmalade.studio.android.gcm.GcmRegistration.Clock
        public long now() {
            return System.currentTimeMillis();
        }
    };

    private static native void native_notificationCallback();

    private Context getContext() {
        if (context == null && LoaderAPI.getActivity() != null) {
            context = LoaderAPI.getActivity().getApplicationContext();
        }
        return context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int appVersion(Context context2) throws Exception {
        return context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
    }

    private static GcmRegistration.Cache cache(final Context context2) {
        final SharedPreferences sharedPreferences = context2.getSharedPreferences("s3eGCMClient", 0);
        return new GcmRegistration.Cache() { // from class: s3eGCMClient.2
            @Override // com.marmalade.studio.android.gcm.GcmRegistration.Cache
            public String token() {
                return sharedPreferences.getString("registration_id", "");
            }

            @Override // com.marmalade.studio.android.gcm.GcmRegistration.Cache
            public int version() {
                return sharedPreferences.getInt("app_version", ExploreByTouchHelper.INVALID_ID);
            }

            @Override // com.marmalade.studio.android.gcm.GcmRegistration.Cache
            public long expiration() {
                return sharedPreferences.getLong("on_server_expiration_time_ms", Long.MIN_VALUE);
            }

            @Override // com.marmalade.studio.android.gcm.GcmRegistration.Cache
            public void save(String str, int i, long j) throws Exception {
                sharedPreferences.edit().putString("registration_id", str).putInt("app_version", s3eGCMClient.appVersion(context2)).putLong("on_server_expiration_time_ms", j).commit();
            }
        };
    }

    public void s3eGCMClientSetAppData(String str, int i) {
        Context context2 = getContext();
        CharSequence applicationLabel = context2.getPackageManager().getApplicationLabel(context2.getApplicationInfo());
        context2.getSharedPreferences("game_notification_prefs", 0).edit().putString("game_title", applicationLabel == null ? "(unknown)" : applicationLabel.toString()).putInt("icon_id", context2.getApplicationInfo().icon).commit();
    }

    public String s3eGCMClientGetRegisterId(String str) {
        try {
            Context context2 = getContext();
            final GoogleCloudMessaging googleCloudMessaging = GoogleCloudMessaging.getInstance(context2);
            return registration.get(str, appVersion(context2), clock, cache(context2), new GcmRegistration.Provider() { // from class: s3eGCMClient.3
                @Override // com.marmalade.studio.android.gcm.GcmRegistration.Provider
                public String register(String str2) throws Exception {
                    return googleCloudMessaging.register(str2);
                }
            });
        } catch (Exception e) {
            Log.d("s3eGCMClient", "GCM registration unavailable", e);
            return registration.current();
        }
    }

    public void s3eGCMClientUnregisterId() {
        getContext();
    }

    public void s3eGCMClientLocalNotificationSchedule(int i, int i2, String str, String str2, String str3) {
        LoaderActivity activity = LoaderAPI.getActivity();
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, i);
        Intent intent = new Intent(activity, (Class<?>) s3eGCMClientLocalReceiver.class);
        intent.putExtra("alarm_message", str).putExtra("requestCode", i2);
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, i2, intent, 134217728 | immutableFlag());
        AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.set(0, calendar.getTimeInMillis(), broadcast);
        }
    }

    public void s3eGCMClientLocalNotificationUnschedule(int i) {
        LoaderActivity activity = LoaderAPI.getActivity();
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, i, new Intent(activity, (Class<?>) s3eGCMClientLocalReceiver.class), 134217728 | immutableFlag());
        AlarmManager alarmManager = (AlarmManager) activity.getSystemService("alarm");
        if (alarmManager != null) {
            alarmManager.cancel(broadcast);
        }
    }

    public void s3eGCMClientLocalNotificationEnable(boolean z) {
    }

    public void s3eGCMClientLocalNotificationClearAll() {
    }

    public void s3eGCMClientNotificationReceived() {
        if (LoaderAPI.getActivity() != null) {
            native_notificationCallback();
        }
    }

    public void s3eGCMClientRegistrationReceived(Context context2, String str) {
        if (context2 != null) {
            try {
                cache(context2).save(str, appVersion(context2), System.currentTimeMillis() + GcmRegistration.EXPIRY_MS);
            } catch (Exception e) {
                Log.d("s3eGCMClient", "Could not store GCM registration", e);
            }
        }
        if (LoaderAPI.getActivity() != null) {
            registration.received(str);
        }
    }

    public void onPause() {
    }

    public void onResume() {
        NotificationManager notificationManager = (NotificationManager) getContext().getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(s3eGCMClientBroadcastReceiver.m_NotificationId);
        }
    }

    private static int immutableFlag() {
        return Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
    }
}
