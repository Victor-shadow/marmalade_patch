package com.google.android.gms.internal;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsq.smali */
public final class zzsq implements Cloneable {
    private static final zzsr zzbum = new zzsr();
    private int mSize;
    private boolean zzbun;
    private int[] zzbuo;
    private zzsr[] zzbup;

    zzsq() {
        this(10);
    }

    zzsq(int i) {
        this.zzbun = false;
        int iIdealIntArraySize = idealIntArraySize(i);
        this.zzbuo = new int[iIdealIntArraySize];
        this.zzbup = new zzsr[iIdealIntArraySize];
        this.mSize = 0;
    }

    private void gc() {
        int i = this.mSize;
        int[] iArr = this.zzbuo;
        zzsr[] zzsrVarArr = this.zzbup;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            zzsr zzsrVar = zzsrVarArr[i3];
            if (zzsrVar != zzbum) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    zzsrVarArr[i2] = zzsrVar;
                    zzsrVarArr[i3] = null;
                }
                i2++;
            }
        }
        this.zzbun = false;
        this.mSize = i2;
    }

    private int idealByteArraySize(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    private int idealIntArraySize(int i) {
        return idealByteArraySize(i * 4) / 4;
    }

    private boolean zza(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean zza(zzsr[] zzsrVarArr, zzsr[] zzsrVarArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!zzsrVarArr[i2].equals(zzsrVarArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private int zzmH(int i) {
        int i2 = this.mSize - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int i5 = this.zzbuo[i4];
            if (i5 < i) {
                i3 = i4 + 1;
            } else {
                if (i5 <= i) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzsq)) {
            return false;
        }
        zzsq zzsqVar = (zzsq) obj;
        return size() == zzsqVar.size() && zza(this.zzbuo, zzsqVar.zzbuo, this.mSize) && zza(this.zzbup, zzsqVar.zzbup, this.mSize);
    }

    public int hashCode() {
        if (this.zzbun) {
            gc();
        }
        int iHashCode = 17;
        for (int i = 0; i < this.mSize; i++) {
            iHashCode = (((iHashCode * 31) + this.zzbuo[i]) * 31) + this.zzbup[i].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    int size() {
        if (this.zzbun) {
            gc();
        }
        return this.mSize;
    }

    /* JADX INFO: renamed from: zzJq, reason: merged with bridge method [inline-methods] */
    public final zzsq clone() {
        int size = size();
        zzsq zzsqVar = new zzsq(size);
        System.arraycopy(this.zzbuo, 0, zzsqVar.zzbuo, 0, size);
        for (int i = 0; i < size; i++) {
            zzsr zzsrVar = this.zzbup[i];
            if (zzsrVar != null) {
                zzsqVar.zzbup[i] = zzsrVar.clone();
            }
        }
        zzsqVar.mSize = size;
        return zzsqVar;
    }

    void zza(int i, zzsr zzsrVar) {
        int iZzmH = zzmH(i);
        if (iZzmH >= 0) {
            this.zzbup[iZzmH] = zzsrVar;
            return;
        }
        int i2 = ~iZzmH;
        int i3 = this.mSize;
        if (i2 < i3) {
            zzsr[] zzsrVarArr = this.zzbup;
            if (zzsrVarArr[i2] == zzbum) {
                this.zzbuo[i2] = i;
                zzsrVarArr[i2] = zzsrVar;
                return;
            }
        }
        if (this.zzbun && i3 >= this.zzbuo.length) {
            gc();
            i2 = ~zzmH(i);
        }
        int i4 = this.mSize;
        if (i4 >= this.zzbuo.length) {
            int iIdealIntArraySize = idealIntArraySize(i4 + 1);
            int[] iArr = new int[iIdealIntArraySize];
            zzsr[] zzsrVarArr2 = new zzsr[iIdealIntArraySize];
            int[] iArr2 = this.zzbuo;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            zzsr[] zzsrVarArr3 = this.zzbup;
            System.arraycopy(zzsrVarArr3, 0, zzsrVarArr2, 0, zzsrVarArr3.length);
            this.zzbuo = iArr;
            this.zzbup = zzsrVarArr2;
        }
        int i5 = this.mSize;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.zzbuo;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            zzsr[] zzsrVarArr4 = this.zzbup;
            System.arraycopy(zzsrVarArr4, i2, zzsrVarArr4, i6, this.mSize - i2);
        }
        this.zzbuo[i2] = i;
        this.zzbup[i2] = zzsrVar;
        this.mSize++;
    }

    zzsr zzmF(int i) {
        zzsr zzsrVar;
        int iZzmH = zzmH(i);
        if (iZzmH < 0 || (zzsrVar = this.zzbup[iZzmH]) == zzbum) {
            return null;
        }
        return zzsrVar;
    }

    zzsr zzmG(int i) {
        if (this.zzbun) {
            gc();
        }
        return this.zzbup[i];
    }
}
