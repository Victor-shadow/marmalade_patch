package com.google.android.gms.common.api;

import android.app.Activity;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/zza.smali */
public abstract class zza {
    private static final Map<Activity, zza> zzagA = new WeakHashMap();
    private static final Object zzqy = new Object();

    public abstract void remove(int i);
}
