package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsr.smali */
class zzsr implements Cloneable {
    private zzsp<?, ?> zzbuq;
    private Object zzbur;
    private List<zzsw> zzbus = new ArrayList();

    zzsr() {
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzz()];
        writeTo(zzsn.zzE(bArr));
        return bArr;
    }

    public boolean equals(Object obj) {
        List<zzsw> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzsr)) {
            return false;
        }
        zzsr zzsrVar = (zzsr) obj;
        if (this.zzbur == null || zzsrVar.zzbur == null) {
            List<zzsw> list2 = this.zzbus;
            if (list2 != null && (list = zzsrVar.zzbus) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), zzsrVar.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        zzsp<?, ?> zzspVar = this.zzbuq;
        if (zzspVar != zzsrVar.zzbuq) {
            return false;
        }
        if (!zzspVar.zzbuk.isArray()) {
            return this.zzbur.equals(zzsrVar.zzbur);
        }
        Object obj2 = this.zzbur;
        if (obj2 instanceof byte[]) {
            return Arrays.equals((byte[]) obj2, (byte[]) zzsrVar.zzbur);
        }
        if (obj2 instanceof int[]) {
            return Arrays.equals((int[]) obj2, (int[]) zzsrVar.zzbur);
        }
        if (obj2 instanceof long[]) {
            return Arrays.equals((long[]) obj2, (long[]) zzsrVar.zzbur);
        }
        if (obj2 instanceof float[]) {
            return Arrays.equals((float[]) obj2, (float[]) zzsrVar.zzbur);
        }
        if (obj2 instanceof double[]) {
            return Arrays.equals((double[]) obj2, (double[]) zzsrVar.zzbur);
        }
        return obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzsrVar.zzbur) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzsrVar.zzbur);
    }

    public int hashCode() {
        try {
            return 527 + Arrays.hashCode(toByteArray());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void writeTo(zzsn zzsnVar) throws IOException {
        Object obj = this.zzbur;
        if (obj != null) {
            this.zzbuq.zza(obj, zzsnVar);
            return;
        }
        Iterator<zzsw> it = this.zzbus.iterator();
        while (it.hasNext()) {
            it.next().writeTo(zzsnVar);
        }
    }

    /* JADX INFO: renamed from: zzJr, reason: merged with bridge method [inline-methods] */
    public final zzsr clone() {
        Object objClone;
        zzsr zzsrVar = new zzsr();
        try {
            zzsrVar.zzbuq = this.zzbuq;
            List<zzsw> list = this.zzbus;
            if (list == null) {
                zzsrVar.zzbus = null;
            } else {
                zzsrVar.zzbus.addAll(list);
            }
            Object obj = this.zzbur;
            if (obj != null) {
                if (obj instanceof zzsu) {
                    objClone = ((zzsu) obj).mo4clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzsrVar.zzbur = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof zzsu[]) {
                        zzsu[] zzsuVarArr = (zzsu[]) obj;
                        zzsu[] zzsuVarArr2 = new zzsu[zzsuVarArr.length];
                        zzsrVar.zzbur = zzsuVarArr2;
                        while (i < zzsuVarArr.length) {
                            zzsuVarArr2[i] = zzsuVarArr[i].mo4clone();
                            i++;
                        }
                    }
                }
                zzsrVar.zzbur = objClone;
            }
            return zzsrVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    void zza(zzsw zzswVar) {
        this.zzbus.add(zzswVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T zzb(zzsp<?, T> zzspVar) {
        if (this.zzbur == null) {
            this.zzbuq = zzspVar;
            this.zzbur = zzspVar.zzJ(this.zzbus);
            this.zzbus = null;
        } else if (this.zzbuq != zzspVar) {
            throw new IllegalStateException("Tried to getExtension with a differernt Extension.");
        }
        return (T) this.zzbur;
    }

    int zzz() {
        Object obj = this.zzbur;
        if (obj != null) {
            return this.zzbuq.zzY(obj);
        }
        Iterator<zzsw> it = this.zzbus.iterator();
        int iZzz = 0;
        while (it.hasNext()) {
            iZzz += it.next().zzz();
        }
        return iZzz;
    }
}
