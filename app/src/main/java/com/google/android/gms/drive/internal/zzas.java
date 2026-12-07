package com.google.android.gms.drive.internal;

import android.support.v4.view.MotionEventCompat;
import com.google.android.gms.internal.zzsm;
import com.google.android.gms.internal.zzsn;
import com.google.android.gms.internal.zzso;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/internal/zzas.smali */
public final class zzas extends zzso<zzas> {
    public int versionCode;
    public long zzarV;
    public long zzarW;
    public long zzarX;

    public zzas() {
        zztk();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzas)) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        if (this.versionCode != zzasVar.versionCode || this.zzarV != zzasVar.zzarV || this.zzarW != zzasVar.zzarW || this.zzarX != zzasVar.zzarX) {
            return false;
        }
        if (this.zzbuj == null || this.zzbuj.isEmpty()) {
            return zzasVar.zzbuj == null || zzasVar.zzbuj.isEmpty();
        }
        return this.zzbuj.equals(zzasVar.zzbuj);
    }

    public int hashCode() {
        int iHashCode = (((527 + getClass().getName().hashCode()) * 31) + this.versionCode) * 31;
        long j = this.zzarV;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.zzarW;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.zzarX;
        return ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((this.zzbuj == null || this.zzbuj.isEmpty()) ? 0 : this.zzbuj.hashCode());
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    public void writeTo(zzsn zzsnVar) throws IOException {
        zzsnVar.zzA(1, this.versionCode);
        zzsnVar.zzc(2, this.zzarV);
        zzsnVar.zzc(3, this.zzarW);
        zzsnVar.zzc(4, this.zzarX);
        super.writeTo(zzsnVar);
    }

    @Override // com.google.android.gms.internal.zzsu
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public zzas mergeFrom(zzsm zzsmVar) throws IOException {
        while (true) {
            int iZzIX = zzsmVar.zzIX();
            switch (iZzIX) {
                case 0:
                    return this;
                case 8:
                    this.versionCode = zzsmVar.zzJb();
                    break;
                case 16:
                    this.zzarV = zzsmVar.zzJe();
                    break;
                case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                    this.zzarW = zzsmVar.zzJe();
                    break;
                case 32:
                    this.zzarX = zzsmVar.zzJe();
                    break;
                default:
                    if (!zza(zzsmVar, iZzIX)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    public zzas zztk() {
        this.versionCode = 1;
        this.zzarV = -1L;
        this.zzarW = -1L;
        this.zzarX = -1L;
        this.zzbuj = null;
        this.zzbuu = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    protected int zzz() {
        return super.zzz() + zzsn.zzC(1, this.versionCode) + zzsn.zze(2, this.zzarV) + zzsn.zze(3, this.zzarW) + zzsn.zze(4, this.zzarX);
    }
}
