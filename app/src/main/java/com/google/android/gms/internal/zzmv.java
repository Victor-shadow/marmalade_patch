package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzmv.smali */
public final class zzmv {
    private static long zzaoc;
    private static IntentFilter zzaob = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static float zzaod = Float.NaN;

    /* JADX WARN: Multi-variable type inference failed */
    public static int zzax(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, zzaob);
        int i = ((intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0)) & 7) != 0 ? 1 : 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzne.zzsl() ? powerManager.isInteractive() : powerManager.isScreenOn()) << 1) | i;
    }

    public static synchronized float zzay(Context context) {
        if (SystemClock.elapsedRealtime() - zzaoc < 60000) {
            float f = zzaod;
            if (f != Float.NaN) {
                return f;
            }
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, zzaob);
        if (intentRegisterReceiver != null) {
            zzaod = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
        }
        zzaoc = SystemClock.elapsedRealtime();
        return zzaod;
    }
}
