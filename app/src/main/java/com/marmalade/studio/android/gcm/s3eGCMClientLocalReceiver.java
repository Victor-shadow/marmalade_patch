package com.marmalade.studio.android.gcm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/s3eGCMClientLocalReceiver.smali */
public final class s3eGCMClientLocalReceiver extends s3eGCMClientReceiverBase {
    @Override // com.marmalade.studio.android.gcm.s3eGCMClientReceiverBase, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        try {
            sendNotification(intent.getStringExtra("alarm_message"), intent.getIntExtra("requestCode", 0), false);
        } catch (RuntimeException e) {
            Log.d("GCMClient", "Could not display local notification", e);
        }
    }
}
