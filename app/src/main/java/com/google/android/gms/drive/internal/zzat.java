package com.google.android.gms.drive.internal;

import android.support.v4.view.MotionEventCompat;
import com.google.android.gms.internal.zzsm;
import com.google.android.gms.internal.zzsn;
import com.google.android.gms.internal.zzso;
import com.google.android.gms.internal.zzst;
import com.google.android.gms.internal.zzsu;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/internal/zzat.smali */
public final class zzat extends zzso<zzat> {
    public int versionCode;
    public long zzarW;
    public String zzarY;
    public long zzarZ;
    public int zzasa;

    public zzat() {
        zztl();
    }

    public static zzat zzm(byte[] bArr) throws zzst {
        return (zzat) zzsu.mergeFrom(new zzat(), bArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzat)) {
            return false;
        }
        zzat zzatVar = (zzat) obj;
        if (this.versionCode != zzatVar.versionCode) {
            return false;
        }
        String str = this.zzarY;
        if (str == null) {
            if (zzatVar.zzarY != null) {
                return false;
            }
        } else if (!str.equals(zzatVar.zzarY)) {
            return false;
        }
        if (this.zzarZ != zzatVar.zzarZ || this.zzarW != zzatVar.zzarW || this.zzasa != zzatVar.zzasa) {
            return false;
        }
        if (this.zzbuj == null || this.zzbuj.isEmpty()) {
            return zzatVar.zzbuj == null || zzatVar.zzbuj.isEmpty();
        }
        return this.zzbuj.equals(zzatVar.zzbuj);
    }

    public int hashCode() {
        int iHashCode = (((527 + getClass().getName().hashCode()) * 31) + this.versionCode) * 31;
        String str = this.zzarY;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j = this.zzarZ;
        int i = (((iHashCode + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.zzarW;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.zzasa) * 31;
        if (this.zzbuj != null && !this.zzbuj.isEmpty()) {
            iHashCode2 = this.zzbuj.hashCode();
        }
        return i2 + iHashCode2;
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    public void writeTo(zzsn zzsnVar) throws IOException {
        zzsnVar.zzA(1, this.versionCode);
        zzsnVar.zzn(2, this.zzarY);
        zzsnVar.zzc(3, this.zzarZ);
        zzsnVar.zzc(4, this.zzarW);
        int i = this.zzasa;
        if (i != -1) {
            zzsnVar.zzA(5, i);
        }
        super.writeTo(zzsnVar);
    }

    @Override // com.google.android.gms.internal.zzsu
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public zzat mergeFrom(zzsm zzsmVar) throws IOException {
        while (true) {
            int iZzIX = zzsmVar.zzIX();
            switch (iZzIX) {
                case 0:
                    return this;
                case 8:
                    this.versionCode = zzsmVar.zzJb();
                    break;
                case 18:
                    this.zzarY = zzsmVar.readString();
                    break;
                case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                    this.zzarZ = zzsmVar.zzJe();
                    break;
                case 32:
                    this.zzarW = zzsmVar.zzJe();
                    break;
                case MotionEventCompat.AXIS_GENERIC_9 /* 40 */:
                    this.zzasa = zzsmVar.zzJb();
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

    public zzat zztl() {
        this.versionCode = 1;
        this.zzarY = "";
        this.zzarZ = -1L;
        this.zzarW = -1L;
        this.zzasa = -1;
        this.zzbuj = null;
        this.zzbuu = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    protected int zzz() {
        int iZzz = super.zzz() + zzsn.zzC(1, this.versionCode) + zzsn.zzo(2, this.zzarY) + zzsn.zze(3, this.zzarZ) + zzsn.zze(4, this.zzarW);
        int i = this.zzasa;
        return i != -1 ? iZzz + zzsn.zzC(5, i) : iZzz;
    }
}
