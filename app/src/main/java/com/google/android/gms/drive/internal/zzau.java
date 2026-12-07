package com.google.android.gms.drive.internal;

import com.google.android.gms.internal.zzsm;
import com.google.android.gms.internal.zzsn;
import com.google.android.gms.internal.zzso;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/internal/zzau.smali */
public final class zzau extends zzso<zzau> {
    public long zzarW;
    public long zzarZ;

    public zzau() {
        zztm();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzau)) {
            return false;
        }
        zzau zzauVar = (zzau) obj;
        if (this.zzarZ != zzauVar.zzarZ || this.zzarW != zzauVar.zzarW) {
            return false;
        }
        if (this.zzbuj == null || this.zzbuj.isEmpty()) {
            return zzauVar.zzbuj == null || zzauVar.zzbuj.isEmpty();
        }
        return this.zzbuj.equals(zzauVar.zzbuj);
    }

    public int hashCode() {
        int iHashCode = (527 + getClass().getName().hashCode()) * 31;
        long j = this.zzarZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.zzarW;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((this.zzbuj == null || this.zzbuj.isEmpty()) ? 0 : this.zzbuj.hashCode());
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    public void writeTo(zzsn zzsnVar) throws IOException {
        zzsnVar.zzc(1, this.zzarZ);
        zzsnVar.zzc(2, this.zzarW);
        super.writeTo(zzsnVar);
    }

    @Override // com.google.android.gms.internal.zzsu
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public zzau mergeFrom(zzsm zzsmVar) throws IOException {
        while (true) {
            int iZzIX = zzsmVar.zzIX();
            switch (iZzIX) {
                case 0:
                    return this;
                case 8:
                    this.zzarZ = zzsmVar.zzJe();
                    break;
                case 16:
                    this.zzarW = zzsmVar.zzJe();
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

    public zzau zztm() {
        this.zzarZ = -1L;
        this.zzarW = -1L;
        this.zzbuj = null;
        this.zzbuu = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
    protected int zzz() {
        return super.zzz() + zzsn.zze(1, this.zzarZ) + zzsn.zze(2, this.zzarW);
    }
}
