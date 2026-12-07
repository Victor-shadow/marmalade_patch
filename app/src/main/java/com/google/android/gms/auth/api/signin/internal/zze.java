package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/auth/api/signin/internal/zze.smali */
public class zze {
    static int zzXy = 31;
    private int zzXz = 1;

    public zze zzP(boolean z) {
        this.zzXz = (zzXy * this.zzXz) + (z ? 1 : 0);
        return this;
    }

    public int zzne() {
        return this.zzXz;
    }

    public zze zzp(Object obj) {
        this.zzXz = (zzXy * this.zzXz) + (obj == null ? 0 : obj.hashCode());
        return this;
    }
}
