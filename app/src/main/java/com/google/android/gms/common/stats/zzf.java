package com.google.android.gms.common.stats;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/stats/zzf.smali */
public abstract class zzf {
    public abstract int getEventType();

    public abstract long getTimeMillis();

    public String toString() {
        return getTimeMillis() + "\t" + getEventType() + "\t" + zzrL() + zzrO();
    }

    public abstract long zzrL();

    public abstract String zzrO();
}
