package com.appsflyer.extension.s3eAppsFlyerInstallReceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/extension/s3eAppsFlyerInstallReceiver/s3eAppsFlyerInstallReceiver.smali */
public final class s3eAppsFlyerInstallReceiver extends BroadcastReceiver {
    public static final String TAG = "s3eAppsFlyer";

    private static native void native_onInstallRefererRecievedCallback(String[] strArr, String[] strArr2);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i("s3eAppsFlyer", "Got intent " + intent);
        if (intent != null) {
            Log.i("s3eAppsFlyer", "referrer=" + intent.getStringExtra("referrer"));
        }
        if (context == null || intent == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            return;
        }
        Bundle extras = intent.getExtras();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (extras != null) {
            for (String str : extras.keySet()) {
                Object obj = extras.get(str);
                if (obj instanceof String) {
                    arrayList.add(str);
                    arrayList2.add((String) obj);
                    Log.i("s3eAppsFlyer", String.valueOf(str) + "=" + obj);
                }
            }
        }
        context.getSharedPreferences("s3eappsflyer-data", 0).edit().putString("referrer", intent.getStringExtra("referrer")).commit();
        if (!arrayList.isEmpty()) {
            try {
                native_onInstallRefererRecievedCallback((String[]) arrayList.toArray(new String[arrayList.size()]), (String[]) arrayList2.toArray(new String[arrayList2.size()]));
                return;
            } catch (UnsatisfiedLinkError e) {
                Log.i("s3eAppsFlyer", "Failed to send InstallRefererRecievedCallback");
                return;
            }
        }
        Log.i("s3eAppsFlyer", "No referer info found");
    }
}
