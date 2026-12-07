package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzi.smali */
class zzi {
    final String mName;
    final String zzaUa;
    final long zzaVP;
    final long zzaVQ;
    final long zzaVR;

    zzi(String str, String str2, long j, long j2, long j3) {
        com.google.android.gms.common.internal.zzx.zzcM(str);
        com.google.android.gms.common.internal.zzx.zzcM(str2);
        com.google.android.gms.common.internal.zzx.zzac(j >= 0);
        com.google.android.gms.common.internal.zzx.zzac(j2 >= 0);
        this.zzaUa = str;
        this.mName = str2;
        this.zzaVP = j;
        this.zzaVQ = j2;
        this.zzaVR = j3;
    }

    zzi zzCB() {
        return new zzi(this.zzaUa, this.mName, this.zzaVP + 1, 1 + this.zzaVQ, this.zzaVR);
    }

    zzi zzab(long j) {
        return new zzi(this.zzaUa, this.mName, this.zzaVP, this.zzaVQ, j);
    }
}
