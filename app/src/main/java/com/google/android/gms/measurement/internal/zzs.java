package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.zzpz;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzs.smali */
class zzs {
    final boolean zzaWY;
    final int zzaWZ;
    long zzaXa;
    float zzaXb;
    long zzaXc;
    float zzaXd;
    long zzaXe;
    float zzaXf;
    final boolean zzaXg;

    public zzs(zzpz.zzd zzdVar) {
        com.google.android.gms.common.internal.zzx.zzz(zzdVar);
        boolean z = false;
        boolean z2 = (zzdVar.zzaZF == null || zzdVar.zzaZF.intValue() == 0 || (zzdVar.zzaZF.intValue() == 4 ? zzdVar.zzaZI == null || zzdVar.zzaZJ == null : zzdVar.zzaZH == null)) ? false : true;
        if (z2) {
            this.zzaWZ = zzdVar.zzaZF.intValue();
            if (zzdVar.zzaZG != null && zzdVar.zzaZG.booleanValue()) {
                z = true;
            }
            this.zzaWY = z;
            if (zzdVar.zzaZF.intValue() == 4) {
                String str = zzdVar.zzaZI;
                if (z) {
                    this.zzaXd = Float.parseFloat(str);
                    this.zzaXf = Float.parseFloat(zzdVar.zzaZJ);
                } else {
                    this.zzaXc = Long.parseLong(str);
                    this.zzaXe = Long.parseLong(zzdVar.zzaZJ);
                }
            } else {
                String str2 = zzdVar.zzaZH;
                if (z) {
                    this.zzaXb = Float.parseFloat(str2);
                } else {
                    this.zzaXa = Long.parseLong(str2);
                }
            }
        } else {
            this.zzaWZ = 0;
            this.zzaWY = false;
        }
        this.zzaXg = z2;
    }

    public Boolean zzac(long j) {
        if (!this.zzaXg || this.zzaWY) {
            return null;
        }
        switch (this.zzaWZ) {
            case 1:
                return Boolean.valueOf(j < this.zzaXa);
            case 2:
                return Boolean.valueOf(j > this.zzaXa);
            case 3:
                return Boolean.valueOf(j == this.zzaXa);
            case 4:
                return Boolean.valueOf(j >= this.zzaXc && j <= this.zzaXe);
            default:
                return null;
        }
    }

    public Boolean zzi(float f) {
        if (!this.zzaXg || !this.zzaWY) {
            return null;
        }
        boolean z = true;
        switch (this.zzaWZ) {
            case 1:
                return Boolean.valueOf(f < this.zzaXb);
            case 2:
                return Boolean.valueOf(f > this.zzaXb);
            case 3:
                float f2 = this.zzaXb;
                if (f != f2 && Math.abs(f - f2) >= Math.max(Math.ulp(f), Math.ulp(this.zzaXb)) * 2.0f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                return Boolean.valueOf(f >= this.zzaXd && f <= this.zzaXf);
            default:
                return null;
        }
    }
}
