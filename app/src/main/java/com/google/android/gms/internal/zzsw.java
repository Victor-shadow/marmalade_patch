package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsw.smali */
final class zzsw {
    final int tag;
    final byte[] zzbuv;

    zzsw(int i, byte[] bArr) {
        this.tag = i;
        this.zzbuv = bArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzsw)) {
            return false;
        }
        zzsw zzswVar = (zzsw) obj;
        return this.tag == zzswVar.tag && Arrays.equals(this.zzbuv, zzswVar.zzbuv);
    }

    public int hashCode() {
        return ((527 + this.tag) * 31) + Arrays.hashCode(this.zzbuv);
    }

    void writeTo(zzsn zzsnVar) throws IOException {
        zzsnVar.zzmB(this.tag);
        zzsnVar.zzH(this.zzbuv);
    }

    int zzz() {
        return zzsn.zzmC(this.tag) + 0 + this.zzbuv.length;
    }
}
