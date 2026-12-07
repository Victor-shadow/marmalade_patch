package com.marmalade.studio.android.gcm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/s3eGCMClientBroadcastReceiver.smali */
public final class s3eGCMClientBroadcastReceiver extends s3eGCMClientReceiverBase {
    public static int m_NotificationId = 1;

    @Override // com.marmalade.studio.android.gcm.s3eGCMClientReceiverBase, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        try {
            Class<?> cls = Class.forName("s3eGCMClient");
            if ("com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("registration_id");
                if (stringExtra != null) {
                    cls.getMethod("s3eGCMClientRegistrationReceived", Context.class, String.class).invoke(cls.newInstance(), context, stringExtra);
                }
            } else if ("com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
                try {
                    sendNotification(intent.getStringExtra("message"), m_NotificationId, true);
                    cls.getMethod("s3eGCMClientNotificationReceived", new Class[0]).invoke(cls.newInstance(), new Object[0]);
                } catch (Throwable th) {
                    cls.getMethod("s3eGCMClientNotificationReceived", new Class[0]).invoke(cls.newInstance(), new Object[0]);
                    throw th;
                }
            }
        } catch (Exception e) {
            Log.d("GCMClient", "GCM receiver delivery failed", e);
        }
        setResultCode(-1);
    }
}
