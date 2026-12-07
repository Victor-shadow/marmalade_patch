package com.google.android.gms.internal;

import android.support.v4.media.TransportMediator;
import android.support.v4.view.MotionEventCompat;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz.smali */
public interface zzsz {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz$zza.smali */
    public static final class zza extends zzso<zza> {
        public String[] zzbuI;
        public String[] zzbuJ;
        public int[] zzbuK;
        public long[] zzbuL;

        public zza() {
            zzJC();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            if (!zzss.equals(this.zzbuI, zzaVar.zzbuI) || !zzss.equals(this.zzbuJ, zzaVar.zzbuJ) || !zzss.equals(this.zzbuK, zzaVar.zzbuK) || !zzss.equals(this.zzbuL, zzaVar.zzbuL)) {
                return false;
            }
            if (this.zzbuj == null || this.zzbuj.isEmpty()) {
                return zzaVar.zzbuj == null || zzaVar.zzbuj.isEmpty();
            }
            return this.zzbuj.equals(zzaVar.zzbuj);
        }

        public int hashCode() {
            return ((((((((((527 + getClass().getName().hashCode()) * 31) + zzss.hashCode(this.zzbuI)) * 31) + zzss.hashCode(this.zzbuJ)) * 31) + zzss.hashCode(this.zzbuK)) * 31) + zzss.hashCode(this.zzbuL)) * 31) + ((this.zzbuj == null || this.zzbuj.isEmpty()) ? 0 : this.zzbuj.hashCode());
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            String[] strArr = this.zzbuI;
            int i = 0;
            if (strArr != null && strArr.length > 0) {
                int i2 = 0;
                while (true) {
                    String[] strArr2 = this.zzbuI;
                    if (i2 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i2];
                    if (str != null) {
                        zzsnVar.zzn(1, str);
                    }
                    i2++;
                }
            }
            String[] strArr3 = this.zzbuJ;
            if (strArr3 != null && strArr3.length > 0) {
                int i3 = 0;
                while (true) {
                    String[] strArr4 = this.zzbuJ;
                    if (i3 >= strArr4.length) {
                        break;
                    }
                    String str2 = strArr4[i3];
                    if (str2 != null) {
                        zzsnVar.zzn(2, str2);
                    }
                    i3++;
                }
            }
            int[] iArr = this.zzbuK;
            if (iArr != null && iArr.length > 0) {
                int i4 = 0;
                while (true) {
                    int[] iArr2 = this.zzbuK;
                    if (i4 >= iArr2.length) {
                        break;
                    }
                    zzsnVar.zzA(3, iArr2[i4]);
                    i4++;
                }
            }
            long[] jArr = this.zzbuL;
            if (jArr != null && jArr.length > 0) {
                while (true) {
                    long[] jArr2 = this.zzbuL;
                    if (i >= jArr2.length) {
                        break;
                    }
                    zzsnVar.zzb(4, jArr2[i]);
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zza zzJC() {
            this.zzbuI = zzsx.zzbuB;
            this.zzbuJ = zzsx.zzbuB;
            this.zzbuK = zzsx.zzbuw;
            this.zzbuL = zzsx.zzbux;
            this.zzbuj = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzS, reason: merged with bridge method [inline-methods] */
        public zza mergeFrom(zzsm zzsmVar) throws IOException {
            int iZzmq;
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        int iZzc = zzsx.zzc(zzsmVar, 10);
                        String[] strArr = this.zzbuI;
                        int length = strArr == null ? 0 : strArr.length;
                        int i = iZzc + length;
                        String[] strArr2 = new String[i];
                        if (length != 0) {
                            System.arraycopy(strArr, 0, strArr2, 0, length);
                        }
                        while (length < i - 1) {
                            strArr2[length] = zzsmVar.readString();
                            zzsmVar.zzIX();
                            length++;
                        }
                        strArr2[length] = zzsmVar.readString();
                        this.zzbuI = strArr2;
                        continue;
                    case 18:
                        int iZzc2 = zzsx.zzc(zzsmVar, 18);
                        String[] strArr3 = this.zzbuJ;
                        int length2 = strArr3 == null ? 0 : strArr3.length;
                        int i2 = iZzc2 + length2;
                        String[] strArr4 = new String[i2];
                        if (length2 != 0) {
                            System.arraycopy(strArr3, 0, strArr4, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            strArr4[length2] = zzsmVar.readString();
                            zzsmVar.zzIX();
                            length2++;
                        }
                        strArr4[length2] = zzsmVar.readString();
                        this.zzbuJ = strArr4;
                        continue;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        int iZzc3 = zzsx.zzc(zzsmVar, 24);
                        int[] iArr = this.zzbuK;
                        int length3 = iArr == null ? 0 : iArr.length;
                        int i3 = iZzc3 + length3;
                        int[] iArr2 = new int[i3];
                        if (length3 != 0) {
                            System.arraycopy(iArr, 0, iArr2, 0, length3);
                        }
                        while (length3 < i3 - 1) {
                            iArr2[length3] = zzsmVar.zzJb();
                            zzsmVar.zzIX();
                            length3++;
                        }
                        iArr2[length3] = zzsmVar.zzJb();
                        this.zzbuK = iArr2;
                        continue;
                    case 26:
                        iZzmq = zzsmVar.zzmq(zzsmVar.zzJf());
                        int position = zzsmVar.getPosition();
                        int i4 = 0;
                        while (zzsmVar.zzJk() > 0) {
                            zzsmVar.zzJb();
                            i4++;
                        }
                        zzsmVar.zzms(position);
                        int[] iArr3 = this.zzbuK;
                        int length4 = iArr3 == null ? 0 : iArr3.length;
                        int i5 = i4 + length4;
                        int[] iArr4 = new int[i5];
                        if (length4 != 0) {
                            System.arraycopy(iArr3, 0, iArr4, 0, length4);
                        }
                        while (length4 < i5) {
                            iArr4[length4] = zzsmVar.zzJb();
                            length4++;
                        }
                        this.zzbuK = iArr4;
                        break;
                    case 32:
                        int iZzc4 = zzsx.zzc(zzsmVar, 32);
                        long[] jArr = this.zzbuL;
                        int length5 = jArr == null ? 0 : jArr.length;
                        int i6 = iZzc4 + length5;
                        long[] jArr2 = new long[i6];
                        if (length5 != 0) {
                            System.arraycopy(jArr, 0, jArr2, 0, length5);
                        }
                        while (length5 < i6 - 1) {
                            jArr2[length5] = zzsmVar.zzJa();
                            zzsmVar.zzIX();
                            length5++;
                        }
                        jArr2[length5] = zzsmVar.zzJa();
                        this.zzbuL = jArr2;
                        continue;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        iZzmq = zzsmVar.zzmq(zzsmVar.zzJf());
                        int position2 = zzsmVar.getPosition();
                        int i7 = 0;
                        while (zzsmVar.zzJk() > 0) {
                            zzsmVar.zzJa();
                            i7++;
                        }
                        zzsmVar.zzms(position2);
                        long[] jArr3 = this.zzbuL;
                        int length6 = jArr3 == null ? 0 : jArr3.length;
                        int i8 = i7 + length6;
                        long[] jArr4 = new long[i8];
                        if (length6 != 0) {
                            System.arraycopy(jArr3, 0, jArr4, 0, length6);
                        }
                        while (length6 < i8) {
                            jArr4[length6] = zzsmVar.zzJa();
                            length6++;
                        }
                        this.zzbuL = jArr4;
                        break;
                    default:
                        if (!zza(zzsmVar, iZzIX)) {
                            return this;
                        }
                        continue;
                        break;
                }
                zzsmVar.zzmr(iZzmq);
            }
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        protected int zzz() {
            int[] iArr;
            int iZzz = super.zzz();
            String[] strArr = this.zzbuI;
            int i = 0;
            if (strArr != null && strArr.length > 0) {
                int i2 = 0;
                int iZzgO = 0;
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.zzbuI;
                    if (i2 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i2];
                    if (str != null) {
                        i3++;
                        iZzgO += zzsn.zzgO(str);
                    }
                    i2++;
                }
                iZzz = iZzz + iZzgO + (i3 * 1);
            }
            String[] strArr3 = this.zzbuJ;
            if (strArr3 != null && strArr3.length > 0) {
                int i4 = 0;
                int iZzgO2 = 0;
                int i5 = 0;
                while (true) {
                    String[] strArr4 = this.zzbuJ;
                    if (i4 >= strArr4.length) {
                        break;
                    }
                    String str2 = strArr4[i4];
                    if (str2 != null) {
                        i5++;
                        iZzgO2 += zzsn.zzgO(str2);
                    }
                    i4++;
                }
                iZzz = iZzz + iZzgO2 + (i5 * 1);
            }
            int[] iArr2 = this.zzbuK;
            if (iArr2 != null && iArr2.length > 0) {
                int i6 = 0;
                int iZzmx = 0;
                while (true) {
                    iArr = this.zzbuK;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    iZzmx += zzsn.zzmx(iArr[i6]);
                    i6++;
                }
                iZzz = iZzz + iZzmx + (iArr.length * 1);
            }
            long[] jArr = this.zzbuL;
            if (jArr == null || jArr.length <= 0) {
                return iZzz;
            }
            int iZzas = 0;
            while (true) {
                long[] jArr2 = this.zzbuL;
                if (i >= jArr2.length) {
                    return iZzz + iZzas + (jArr2.length * 1);
                }
                iZzas += zzsn.zzas(jArr2[i]);
                i++;
            }
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz$zzb.smali */
    public static final class zzb extends zzso<zzb> {
        public String version;
        public int zzbuM;
        public String zzbuN;

        public zzb() {
            zzJD();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            if (this.zzbuM != zzbVar.zzbuM) {
                return false;
            }
            String str = this.zzbuN;
            if (str == null) {
                if (zzbVar.zzbuN != null) {
                    return false;
                }
            } else if (!str.equals(zzbVar.zzbuN)) {
                return false;
            }
            String str2 = this.version;
            if (str2 == null) {
                if (zzbVar.version != null) {
                    return false;
                }
            } else if (!str2.equals(zzbVar.version)) {
                return false;
            }
            if (this.zzbuj == null || this.zzbuj.isEmpty()) {
                return zzbVar.zzbuj == null || zzbVar.zzbuj.isEmpty();
            }
            return this.zzbuj.equals(zzbVar.zzbuj);
        }

        public int hashCode() {
            int iHashCode = (((527 + getClass().getName().hashCode()) * 31) + this.zzbuM) * 31;
            String str = this.zzbuN;
            int iHashCode2 = 0;
            int iHashCode3 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.version;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            if (this.zzbuj != null && !this.zzbuj.isEmpty()) {
                iHashCode2 = this.zzbuj.hashCode();
            }
            return iHashCode4 + iHashCode2;
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            int i = this.zzbuM;
            if (i != 0) {
                zzsnVar.zzA(1, i);
            }
            if (!this.zzbuN.equals("")) {
                zzsnVar.zzn(2, this.zzbuN);
            }
            if (!this.version.equals("")) {
                zzsnVar.zzn(3, this.version);
            }
            super.writeTo(zzsnVar);
        }

        public zzb zzJD() {
            this.zzbuM = 0;
            this.zzbuN = "";
            this.version = "";
            this.zzbuj = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzT, reason: merged with bridge method [inline-methods] */
        public zzb mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        int iZzJb = zzsmVar.zzJb();
                        switch (iZzJb) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case MotionEventCompat.AXIS_RX /* 12 */:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case MotionEventCompat.AXIS_WHEEL /* 21 */:
                            case MotionEventCompat.AXIS_GAS /* 22 */:
                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                            case MotionEventCompat.AXIS_TILT /* 25 */:
                            case 26:
                                this.zzbuM = iZzJb;
                                break;
                        }
                        break;
                    case 18:
                        this.zzbuN = zzsmVar.readString();
                        break;
                    case 26:
                        this.version = zzsmVar.readString();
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

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            int i = this.zzbuM;
            if (i != 0) {
                iZzz += zzsn.zzC(1, i);
            }
            if (!this.zzbuN.equals("")) {
                iZzz += zzsn.zzo(2, this.zzbuN);
            }
            return !this.version.equals("") ? iZzz + zzsn.zzo(3, this.version) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz$zzc.smali */
    public static final class zzc extends zzso<zzc> {
        public byte[] zzbuO;
        public byte[][] zzbuP;
        public boolean zzbuQ;

        public zzc() {
            zzJE();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) obj;
            if (!Arrays.equals(this.zzbuO, zzcVar.zzbuO) || !zzss.zza(this.zzbuP, zzcVar.zzbuP) || this.zzbuQ != zzcVar.zzbuQ) {
                return false;
            }
            if (this.zzbuj == null || this.zzbuj.isEmpty()) {
                return zzcVar.zzbuj == null || zzcVar.zzbuj.isEmpty();
            }
            return this.zzbuj.equals(zzcVar.zzbuj);
        }

        public int hashCode() {
            return ((((((((527 + getClass().getName().hashCode()) * 31) + Arrays.hashCode(this.zzbuO)) * 31) + zzss.zza(this.zzbuP)) * 31) + (this.zzbuQ ? 1231 : 1237)) * 31) + ((this.zzbuj == null || this.zzbuj.isEmpty()) ? 0 : this.zzbuj.hashCode());
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            if (!Arrays.equals(this.zzbuO, zzsx.zzbuD)) {
                zzsnVar.zza(1, this.zzbuO);
            }
            byte[][] bArr = this.zzbuP;
            if (bArr != null && bArr.length > 0) {
                int i = 0;
                while (true) {
                    byte[][] bArr2 = this.zzbuP;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        zzsnVar.zza(2, bArr3);
                    }
                    i++;
                }
            }
            boolean z = this.zzbuQ;
            if (z) {
                zzsnVar.zze(3, z);
            }
            super.writeTo(zzsnVar);
        }

        public zzc zzJE() {
            this.zzbuO = zzsx.zzbuD;
            this.zzbuP = zzsx.zzbuC;
            this.zzbuQ = false;
            this.zzbuj = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzU, reason: merged with bridge method [inline-methods] */
        public zzc mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        this.zzbuO = zzsmVar.readBytes();
                        break;
                    case 18:
                        int iZzc = zzsx.zzc(zzsmVar, 18);
                        byte[][] bArr = this.zzbuP;
                        int length = bArr == null ? 0 : bArr.length;
                        int i = iZzc + length;
                        byte[][] bArr2 = new byte[i][];
                        if (length != 0) {
                            System.arraycopy(bArr, 0, bArr2, 0, length);
                        }
                        while (length < i - 1) {
                            bArr2[length] = zzsmVar.readBytes();
                            zzsmVar.zzIX();
                            length++;
                        }
                        bArr2[length] = zzsmVar.readBytes();
                        this.zzbuP = bArr2;
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzbuQ = zzsmVar.zzJc();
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

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            if (!Arrays.equals(this.zzbuO, zzsx.zzbuD)) {
                iZzz += zzsn.zzb(1, this.zzbuO);
            }
            byte[][] bArr = this.zzbuP;
            if (bArr != null && bArr.length > 0) {
                int i = 0;
                int iZzG = 0;
                int i2 = 0;
                while (true) {
                    byte[][] bArr2 = this.zzbuP;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        i2++;
                        iZzG += zzsn.zzG(bArr3);
                    }
                    i++;
                }
                iZzz = iZzz + iZzG + (i2 * 1);
            }
            boolean z = this.zzbuQ;
            return z ? iZzz + zzsn.zzf(3, z) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz$zzd.smali */
    public static final class zzd extends zzso<zzd> {
        public String tag;
        public long zzbuR;
        public long zzbuS;
        public long zzbuT;
        public int zzbuU;
        public boolean zzbuV;
        public zze[] zzbuW;
        public zzb zzbuX;
        public byte[] zzbuY;
        public byte[] zzbuZ;
        public byte[] zzbva;
        public zza zzbvb;
        public String zzbvc;
        public long zzbvd;
        public zzc zzbve;
        public byte[] zzbvf;
        public int zzbvg;
        public int[] zzbvh;
        public long zzbvi;
        public int zzob;

        public zzd() {
            zzJF();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzd)) {
                return false;
            }
            zzd zzdVar = (zzd) obj;
            if (this.zzbuR != zzdVar.zzbuR || this.zzbuS != zzdVar.zzbuS || this.zzbuT != zzdVar.zzbuT) {
                return false;
            }
            String str = this.tag;
            if (str == null) {
                if (zzdVar.tag != null) {
                    return false;
                }
            } else if (!str.equals(zzdVar.tag)) {
                return false;
            }
            if (this.zzbuU != zzdVar.zzbuU || this.zzob != zzdVar.zzob || this.zzbuV != zzdVar.zzbuV || !zzss.equals(this.zzbuW, zzdVar.zzbuW)) {
                return false;
            }
            zzb zzbVar = this.zzbuX;
            if (zzbVar == null) {
                if (zzdVar.zzbuX != null) {
                    return false;
                }
            } else if (!zzbVar.equals(zzdVar.zzbuX)) {
                return false;
            }
            if (!Arrays.equals(this.zzbuY, zzdVar.zzbuY) || !Arrays.equals(this.zzbuZ, zzdVar.zzbuZ) || !Arrays.equals(this.zzbva, zzdVar.zzbva)) {
                return false;
            }
            zza zzaVar = this.zzbvb;
            if (zzaVar == null) {
                if (zzdVar.zzbvb != null) {
                    return false;
                }
            } else if (!zzaVar.equals(zzdVar.zzbvb)) {
                return false;
            }
            String str2 = this.zzbvc;
            if (str2 == null) {
                if (zzdVar.zzbvc != null) {
                    return false;
                }
            } else if (!str2.equals(zzdVar.zzbvc)) {
                return false;
            }
            if (this.zzbvd != zzdVar.zzbvd) {
                return false;
            }
            zzc zzcVar = this.zzbve;
            if (zzcVar == null) {
                if (zzdVar.zzbve != null) {
                    return false;
                }
            } else if (!zzcVar.equals(zzdVar.zzbve)) {
                return false;
            }
            if (!Arrays.equals(this.zzbvf, zzdVar.zzbvf) || this.zzbvg != zzdVar.zzbvg || !zzss.equals(this.zzbvh, zzdVar.zzbvh) || this.zzbvi != zzdVar.zzbvi) {
                return false;
            }
            if (this.zzbuj == null || this.zzbuj.isEmpty()) {
                return zzdVar.zzbuj == null || zzdVar.zzbuj.isEmpty();
            }
            return this.zzbuj.equals(zzdVar.zzbuj);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            long j = this.zzbuR;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.zzbuS;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.zzbuT;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            String str = this.tag;
            int iHashCode2 = 0;
            int iHashCode3 = (((((((((i3 + (str == null ? 0 : str.hashCode())) * 31) + this.zzbuU) * 31) + this.zzob) * 31) + (this.zzbuV ? 1231 : 1237)) * 31) + zzss.hashCode(this.zzbuW)) * 31;
            zzb zzbVar = this.zzbuX;
            int iHashCode4 = (((((((iHashCode3 + (zzbVar == null ? 0 : zzbVar.hashCode())) * 31) + Arrays.hashCode(this.zzbuY)) * 31) + Arrays.hashCode(this.zzbuZ)) * 31) + Arrays.hashCode(this.zzbva)) * 31;
            zza zzaVar = this.zzbvb;
            int iHashCode5 = (iHashCode4 + (zzaVar == null ? 0 : zzaVar.hashCode())) * 31;
            String str2 = this.zzbvc;
            int iHashCode6 = str2 == null ? 0 : str2.hashCode();
            long j4 = this.zzbvd;
            int i4 = (((iHashCode5 + iHashCode6) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            zzc zzcVar = this.zzbve;
            int iHashCode7 = (((((((i4 + (zzcVar == null ? 0 : zzcVar.hashCode())) * 31) + Arrays.hashCode(this.zzbvf)) * 31) + this.zzbvg) * 31) + zzss.hashCode(this.zzbvh)) * 31;
            long j5 = this.zzbvi;
            int i5 = (iHashCode7 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            if (this.zzbuj != null && !this.zzbuj.isEmpty()) {
                iHashCode2 = this.zzbuj.hashCode();
            }
            return i5 + iHashCode2;
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            long j = this.zzbuR;
            if (j != 0) {
                zzsnVar.zzb(1, j);
            }
            if (!this.tag.equals("")) {
                zzsnVar.zzn(2, this.tag);
            }
            zze[] zzeVarArr = this.zzbuW;
            int i = 0;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzbuW;
                    if (i2 >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i2];
                    if (zzeVar != null) {
                        zzsnVar.zza(3, zzeVar);
                    }
                    i2++;
                }
            }
            if (!Arrays.equals(this.zzbuY, zzsx.zzbuD)) {
                zzsnVar.zza(6, this.zzbuY);
            }
            zza zzaVar = this.zzbvb;
            if (zzaVar != null) {
                zzsnVar.zza(7, zzaVar);
            }
            if (!Arrays.equals(this.zzbuZ, zzsx.zzbuD)) {
                zzsnVar.zza(8, this.zzbuZ);
            }
            zzb zzbVar = this.zzbuX;
            if (zzbVar != null) {
                zzsnVar.zza(9, zzbVar);
            }
            boolean z = this.zzbuV;
            if (z) {
                zzsnVar.zze(10, z);
            }
            int i3 = this.zzbuU;
            if (i3 != 0) {
                zzsnVar.zzA(11, i3);
            }
            int i4 = this.zzob;
            if (i4 != 0) {
                zzsnVar.zzA(12, i4);
            }
            if (!Arrays.equals(this.zzbva, zzsx.zzbuD)) {
                zzsnVar.zza(13, this.zzbva);
            }
            if (!this.zzbvc.equals("")) {
                zzsnVar.zzn(14, this.zzbvc);
            }
            long j2 = this.zzbvd;
            if (j2 != 180000) {
                zzsnVar.zzc(15, j2);
            }
            zzc zzcVar = this.zzbve;
            if (zzcVar != null) {
                zzsnVar.zza(16, zzcVar);
            }
            long j3 = this.zzbuS;
            if (j3 != 0) {
                zzsnVar.zzb(17, j3);
            }
            if (!Arrays.equals(this.zzbvf, zzsx.zzbuD)) {
                zzsnVar.zza(18, this.zzbvf);
            }
            int i5 = this.zzbvg;
            if (i5 != 0) {
                zzsnVar.zzA(19, i5);
            }
            int[] iArr = this.zzbvh;
            if (iArr != null && iArr.length > 0) {
                while (true) {
                    int[] iArr2 = this.zzbvh;
                    if (i >= iArr2.length) {
                        break;
                    }
                    zzsnVar.zzA(20, iArr2[i]);
                    i++;
                }
            }
            long j4 = this.zzbuT;
            if (j4 != 0) {
                zzsnVar.zzb(21, j4);
            }
            long j5 = this.zzbvi;
            if (j5 != 0) {
                zzsnVar.zzb(22, j5);
            }
            super.writeTo(zzsnVar);
        }

        public zzd zzJF() {
            this.zzbuR = 0L;
            this.zzbuS = 0L;
            this.zzbuT = 0L;
            this.tag = "";
            this.zzbuU = 0;
            this.zzob = 0;
            this.zzbuV = false;
            this.zzbuW = zze.zzJG();
            this.zzbuX = null;
            this.zzbuY = zzsx.zzbuD;
            this.zzbuZ = zzsx.zzbuD;
            this.zzbva = zzsx.zzbuD;
            this.zzbvb = null;
            this.zzbvc = "";
            this.zzbvd = 180000L;
            this.zzbve = null;
            this.zzbvf = zzsx.zzbuD;
            this.zzbvg = 0;
            this.zzbvh = zzsx.zzbuw;
            this.zzbvi = 0L;
            this.zzbuj = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzV, reason: merged with bridge method [inline-methods] */
        public zzd mergeFrom(zzsm zzsmVar) throws IOException {
            zzsu zzsuVar;
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzbuR = zzsmVar.zzJa();
                        continue;
                    case 18:
                        this.tag = zzsmVar.readString();
                        continue;
                    case 26:
                        int iZzc = zzsx.zzc(zzsmVar, 26);
                        zze[] zzeVarArr = this.zzbuW;
                        int length = zzeVarArr == null ? 0 : zzeVarArr.length;
                        int i = iZzc + length;
                        zze[] zzeVarArr2 = new zze[i];
                        if (length != 0) {
                            System.arraycopy(zzeVarArr, 0, zzeVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            zze zzeVar = new zze();
                            zzeVarArr2[length] = zzeVar;
                            zzsmVar.zza(zzeVar);
                            zzsmVar.zzIX();
                            length++;
                        }
                        zze zzeVar2 = new zze();
                        zzeVarArr2[length] = zzeVar2;
                        zzsmVar.zza(zzeVar2);
                        this.zzbuW = zzeVarArr2;
                        continue;
                    case 50:
                        this.zzbuY = zzsmVar.readBytes();
                        continue;
                    case 58:
                        if (this.zzbvb == null) {
                            this.zzbvb = new zza();
                        }
                        zzsuVar = this.zzbvb;
                        break;
                    case 66:
                        this.zzbuZ = zzsmVar.readBytes();
                        continue;
                    case 74:
                        if (this.zzbuX == null) {
                            this.zzbuX = new zzb();
                        }
                        zzsuVar = this.zzbuX;
                        break;
                    case 80:
                        this.zzbuV = zzsmVar.zzJc();
                        continue;
                    case 88:
                        this.zzbuU = zzsmVar.zzJb();
                        continue;
                    case 96:
                        this.zzob = zzsmVar.zzJb();
                        continue;
                    case 106:
                        this.zzbva = zzsmVar.readBytes();
                        continue;
                    case 114:
                        this.zzbvc = zzsmVar.readString();
                        continue;
                    case 120:
                        this.zzbvd = zzsmVar.zzJe();
                        continue;
                    case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                        if (this.zzbve == null) {
                            this.zzbve = new zzc();
                        }
                        zzsuVar = this.zzbve;
                        break;
                    case 136:
                        this.zzbuS = zzsmVar.zzJa();
                        continue;
                    case 146:
                        this.zzbvf = zzsmVar.readBytes();
                        continue;
                    case 152:
                        int iZzJb = zzsmVar.zzJb();
                        switch (iZzJb) {
                            case 0:
                            case 1:
                            case 2:
                                this.zzbvg = iZzJb;
                                break;
                            default:
                                continue;
                        }
                        break;
                    case 160:
                        int iZzc2 = zzsx.zzc(zzsmVar, 160);
                        int[] iArr = this.zzbvh;
                        int length2 = iArr == null ? 0 : iArr.length;
                        int i2 = iZzc2 + length2;
                        int[] iArr2 = new int[i2];
                        if (length2 != 0) {
                            System.arraycopy(iArr, 0, iArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            iArr2[length2] = zzsmVar.zzJb();
                            zzsmVar.zzIX();
                            length2++;
                        }
                        iArr2[length2] = zzsmVar.zzJb();
                        this.zzbvh = iArr2;
                        continue;
                    case 162:
                        int iZzmq = zzsmVar.zzmq(zzsmVar.zzJf());
                        int position = zzsmVar.getPosition();
                        int i3 = 0;
                        while (zzsmVar.zzJk() > 0) {
                            zzsmVar.zzJb();
                            i3++;
                        }
                        zzsmVar.zzms(position);
                        int[] iArr3 = this.zzbvh;
                        int length3 = iArr3 == null ? 0 : iArr3.length;
                        int i4 = i3 + length3;
                        int[] iArr4 = new int[i4];
                        if (length3 != 0) {
                            System.arraycopy(iArr3, 0, iArr4, 0, length3);
                        }
                        while (length3 < i4) {
                            iArr4[length3] = zzsmVar.zzJb();
                            length3++;
                        }
                        this.zzbvh = iArr4;
                        zzsmVar.zzmr(iZzmq);
                        continue;
                    case 168:
                        this.zzbuT = zzsmVar.zzJa();
                        continue;
                    case 176:
                        this.zzbvi = zzsmVar.zzJa();
                        continue;
                    default:
                        if (!zza(zzsmVar, iZzIX)) {
                            return this;
                        }
                        continue;
                        break;
                }
                zzsmVar.zza(zzsuVar);
            }
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        protected int zzz() {
            int[] iArr;
            int iZzz = super.zzz();
            long j = this.zzbuR;
            if (j != 0) {
                iZzz += zzsn.zzd(1, j);
            }
            if (!this.tag.equals("")) {
                iZzz += zzsn.zzo(2, this.tag);
            }
            zze[] zzeVarArr = this.zzbuW;
            int i = 0;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzbuW;
                    if (i2 >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i2];
                    if (zzeVar != null) {
                        iZzz += zzsn.zzc(3, zzeVar);
                    }
                    i2++;
                }
            }
            if (!Arrays.equals(this.zzbuY, zzsx.zzbuD)) {
                iZzz += zzsn.zzb(6, this.zzbuY);
            }
            zza zzaVar = this.zzbvb;
            if (zzaVar != null) {
                iZzz += zzsn.zzc(7, zzaVar);
            }
            if (!Arrays.equals(this.zzbuZ, zzsx.zzbuD)) {
                iZzz += zzsn.zzb(8, this.zzbuZ);
            }
            zzb zzbVar = this.zzbuX;
            if (zzbVar != null) {
                iZzz += zzsn.zzc(9, zzbVar);
            }
            boolean z = this.zzbuV;
            if (z) {
                iZzz += zzsn.zzf(10, z);
            }
            int i3 = this.zzbuU;
            if (i3 != 0) {
                iZzz += zzsn.zzC(11, i3);
            }
            int i4 = this.zzob;
            if (i4 != 0) {
                iZzz += zzsn.zzC(12, i4);
            }
            if (!Arrays.equals(this.zzbva, zzsx.zzbuD)) {
                iZzz += zzsn.zzb(13, this.zzbva);
            }
            if (!this.zzbvc.equals("")) {
                iZzz += zzsn.zzo(14, this.zzbvc);
            }
            long j2 = this.zzbvd;
            if (j2 != 180000) {
                iZzz += zzsn.zze(15, j2);
            }
            zzc zzcVar = this.zzbve;
            if (zzcVar != null) {
                iZzz += zzsn.zzc(16, zzcVar);
            }
            long j3 = this.zzbuS;
            if (j3 != 0) {
                iZzz += zzsn.zzd(17, j3);
            }
            if (!Arrays.equals(this.zzbvf, zzsx.zzbuD)) {
                iZzz += zzsn.zzb(18, this.zzbvf);
            }
            int i5 = this.zzbvg;
            if (i5 != 0) {
                iZzz += zzsn.zzC(19, i5);
            }
            int[] iArr2 = this.zzbvh;
            if (iArr2 != null && iArr2.length > 0) {
                int iZzmx = 0;
                while (true) {
                    iArr = this.zzbvh;
                    if (i >= iArr.length) {
                        break;
                    }
                    iZzmx += zzsn.zzmx(iArr[i]);
                    i++;
                }
                iZzz = iZzz + iZzmx + (iArr.length * 2);
            }
            long j4 = this.zzbuT;
            if (j4 != 0) {
                iZzz += zzsn.zzd(21, j4);
            }
            long j5 = this.zzbvi;
            return j5 != 0 ? iZzz + zzsn.zzd(22, j5) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsz$zze.smali */
    public static final class zze extends zzso<zze> {
        private static volatile zze[] zzbvj;
        public String key;
        public String value;

        public zze() {
            zzJH();
        }

        public static zze[] zzJG() {
            if (zzbvj == null) {
                synchronized (zzss.zzbut) {
                    if (zzbvj == null) {
                        zzbvj = new zze[0];
                    }
                }
            }
            return zzbvj;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zze)) {
                return false;
            }
            zze zzeVar = (zze) obj;
            String str = this.key;
            if (str == null) {
                if (zzeVar.key != null) {
                    return false;
                }
            } else if (!str.equals(zzeVar.key)) {
                return false;
            }
            String str2 = this.value;
            if (str2 == null) {
                if (zzeVar.value != null) {
                    return false;
                }
            } else if (!str2.equals(zzeVar.value)) {
                return false;
            }
            if (this.zzbuj == null || this.zzbuj.isEmpty()) {
                return zzeVar.zzbuj == null || zzeVar.zzbuj.isEmpty();
            }
            return this.zzbuj.equals(zzeVar.zzbuj);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            String str = this.key;
            int iHashCode2 = 0;
            int iHashCode3 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.value;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            if (this.zzbuj != null && !this.zzbuj.isEmpty()) {
                iHashCode2 = this.zzbuj.hashCode();
            }
            return iHashCode4 + iHashCode2;
        }

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            if (!this.key.equals("")) {
                zzsnVar.zzn(1, this.key);
            }
            if (!this.value.equals("")) {
                zzsnVar.zzn(2, this.value);
            }
            super.writeTo(zzsnVar);
        }

        public zze zzJH() {
            this.key = "";
            this.value = "";
            this.zzbuj = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzW, reason: merged with bridge method [inline-methods] */
        public zze mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        this.key = zzsmVar.readString();
                        break;
                    case 18:
                        this.value = zzsmVar.readString();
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

        @Override // com.google.android.gms.internal.zzso, com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            if (!this.key.equals("")) {
                iZzz += zzsn.zzo(1, this.key);
            }
            return !this.value.equals("") ? iZzz + zzsn.zzo(2, this.value) : iZzz;
        }
    }
}
