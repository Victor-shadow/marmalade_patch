package com.google.android.gms.internal;

import android.support.v4.view.MotionEventCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz.smali */
public interface zzpz {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zza.smali */
    public static final class zza extends zzsu {
        private static volatile zza[] zzaZq;
        public Integer zzaZr;
        public zze[] zzaZs;
        public zzb[] zzaZt;

        public zza() {
            zzDB();
        }

        public static zza[] zzDA() {
            if (zzaZq == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZq == null) {
                        zzaZq = new zza[0];
                    }
                }
            }
            return zzaZq;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            Integer num = this.zzaZr;
            if (num == null) {
                if (zzaVar.zzaZr != null) {
                    return false;
                }
            } else if (!num.equals(zzaVar.zzaZr)) {
                return false;
            }
            return zzss.equals(this.zzaZs, zzaVar.zzaZs) && zzss.equals(this.zzaZt, zzaVar.zzaZt);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzaZr;
            return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + zzss.hashCode(this.zzaZs)) * 31) + zzss.hashCode(this.zzaZt);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZr;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            zze[] zzeVarArr = this.zzaZs;
            int i = 0;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzaZs;
                    if (i2 >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i2];
                    if (zzeVar != null) {
                        zzsnVar.zza(2, zzeVar);
                    }
                    i2++;
                }
            }
            zzb[] zzbVarArr = this.zzaZt;
            if (zzbVarArr != null && zzbVarArr.length > 0) {
                while (true) {
                    zzb[] zzbVarArr2 = this.zzaZt;
                    if (i >= zzbVarArr2.length) {
                        break;
                    }
                    zzb zzbVar = zzbVarArr2[i];
                    if (zzbVar != null) {
                        zzsnVar.zza(3, zzbVar);
                    }
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zza zzDB() {
            this.zzaZr = null;
            this.zzaZs = zze.zzDH();
            this.zzaZt = zzb.zzDC();
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
        public zza mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzaZr = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 18:
                        int iZzc = zzsx.zzc(zzsmVar, 18);
                        zze[] zzeVarArr = this.zzaZs;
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
                        this.zzaZs = zzeVarArr2;
                        break;
                    case 26:
                        int iZzc2 = zzsx.zzc(zzsmVar, 26);
                        zzb[] zzbVarArr = this.zzaZt;
                        int length2 = zzbVarArr == null ? 0 : zzbVarArr.length;
                        int i2 = iZzc2 + length2;
                        zzb[] zzbVarArr2 = new zzb[i2];
                        if (length2 != 0) {
                            System.arraycopy(zzbVarArr, 0, zzbVarArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            zzb zzbVar = new zzb();
                            zzbVarArr2[length2] = zzbVar;
                            zzsmVar.zza(zzbVar);
                            zzsmVar.zzIX();
                            length2++;
                        }
                        zzb zzbVar2 = new zzb();
                        zzbVarArr2[length2] = zzbVar2;
                        zzsmVar.zza(zzbVar2);
                        this.zzaZt = zzbVarArr2;
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZr;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            zze[] zzeVarArr = this.zzaZs;
            int i = 0;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzaZs;
                    if (i2 >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i2];
                    if (zzeVar != null) {
                        iZzz += zzsn.zzc(2, zzeVar);
                    }
                    i2++;
                }
            }
            zzb[] zzbVarArr = this.zzaZt;
            if (zzbVarArr != null && zzbVarArr.length > 0) {
                while (true) {
                    zzb[] zzbVarArr2 = this.zzaZt;
                    if (i >= zzbVarArr2.length) {
                        break;
                    }
                    zzb zzbVar = zzbVarArr2[i];
                    if (zzbVar != null) {
                        iZzz += zzsn.zzc(3, zzbVar);
                    }
                    i++;
                }
            }
            return iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zzb.smali */
    public static final class zzb extends zzsu {
        private static volatile zzb[] zzaZu;
        public Integer zzaZv;
        public String zzaZw;
        public zzc[] zzaZx;
        public Boolean zzaZy;
        public zzd zzaZz;

        public zzb() {
            zzDD();
        }

        public static zzb[] zzDC() {
            if (zzaZu == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZu == null) {
                        zzaZu = new zzb[0];
                    }
                }
            }
            return zzaZu;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            Integer num = this.zzaZv;
            if (num == null) {
                if (zzbVar.zzaZv != null) {
                    return false;
                }
            } else if (!num.equals(zzbVar.zzaZv)) {
                return false;
            }
            String str = this.zzaZw;
            if (str == null) {
                if (zzbVar.zzaZw != null) {
                    return false;
                }
            } else if (!str.equals(zzbVar.zzaZw)) {
                return false;
            }
            if (!zzss.equals(this.zzaZx, zzbVar.zzaZx)) {
                return false;
            }
            Boolean bool = this.zzaZy;
            if (bool == null) {
                if (zzbVar.zzaZy != null) {
                    return false;
                }
            } else if (!bool.equals(zzbVar.zzaZy)) {
                return false;
            }
            zzd zzdVar = this.zzaZz;
            zzd zzdVar2 = zzbVar.zzaZz;
            if (zzdVar == null) {
                if (zzdVar2 != null) {
                    return false;
                }
            } else if (!zzdVar.equals(zzdVar2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzaZv;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.zzaZw;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + zzss.hashCode(this.zzaZx)) * 31;
            Boolean bool = this.zzaZy;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            zzd zzdVar = this.zzaZz;
            return iHashCode4 + (zzdVar != null ? zzdVar.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZv;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            String str = this.zzaZw;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            zzc[] zzcVarArr = this.zzaZx;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzaZx;
                    if (i >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i];
                    if (zzcVar != null) {
                        zzsnVar.zza(3, zzcVar);
                    }
                    i++;
                }
            }
            Boolean bool = this.zzaZy;
            if (bool != null) {
                zzsnVar.zze(4, bool.booleanValue());
            }
            zzd zzdVar = this.zzaZz;
            if (zzdVar != null) {
                zzsnVar.zza(5, zzdVar);
            }
            super.writeTo(zzsnVar);
        }

        public zzb zzDD() {
            this.zzaZv = null;
            this.zzaZw = null;
            this.zzaZx = zzc.zzDE();
            this.zzaZy = null;
            this.zzaZz = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
        public zzb mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzaZv = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 18:
                        this.zzaZw = zzsmVar.readString();
                        break;
                    case 26:
                        int iZzc = zzsx.zzc(zzsmVar, 26);
                        zzc[] zzcVarArr = this.zzaZx;
                        int length = zzcVarArr == null ? 0 : zzcVarArr.length;
                        int i = iZzc + length;
                        zzc[] zzcVarArr2 = new zzc[i];
                        if (length != 0) {
                            System.arraycopy(zzcVarArr, 0, zzcVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            zzc zzcVar = new zzc();
                            zzcVarArr2[length] = zzcVar;
                            zzsmVar.zza(zzcVar);
                            zzsmVar.zzIX();
                            length++;
                        }
                        zzc zzcVar2 = new zzc();
                        zzcVarArr2[length] = zzcVar2;
                        zzsmVar.zza(zzcVar2);
                        this.zzaZx = zzcVarArr2;
                        break;
                    case 32:
                        this.zzaZy = Boolean.valueOf(zzsmVar.zzJc());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        if (this.zzaZz == null) {
                            this.zzaZz = new zzd();
                        }
                        zzsmVar.zza(this.zzaZz);
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZv;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            String str = this.zzaZw;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            zzc[] zzcVarArr = this.zzaZx;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzaZx;
                    if (i >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i];
                    if (zzcVar != null) {
                        iZzz += zzsn.zzc(3, zzcVar);
                    }
                    i++;
                }
            }
            Boolean bool = this.zzaZy;
            if (bool != null) {
                iZzz += zzsn.zzf(4, bool.booleanValue());
            }
            zzd zzdVar = this.zzaZz;
            return zzdVar != null ? iZzz + zzsn.zzc(5, zzdVar) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zzc.smali */
    public static final class zzc extends zzsu {
        private static volatile zzc[] zzaZA;
        public zzf zzaZB;
        public zzd zzaZC;
        public Boolean zzaZD;
        public String zzaZE;

        public zzc() {
            zzDF();
        }

        public static zzc[] zzDE() {
            if (zzaZA == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZA == null) {
                        zzaZA = new zzc[0];
                    }
                }
            }
            return zzaZA;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) obj;
            zzf zzfVar = this.zzaZB;
            if (zzfVar == null) {
                if (zzcVar.zzaZB != null) {
                    return false;
                }
            } else if (!zzfVar.equals(zzcVar.zzaZB)) {
                return false;
            }
            zzd zzdVar = this.zzaZC;
            if (zzdVar == null) {
                if (zzcVar.zzaZC != null) {
                    return false;
                }
            } else if (!zzdVar.equals(zzcVar.zzaZC)) {
                return false;
            }
            Boolean bool = this.zzaZD;
            if (bool == null) {
                if (zzcVar.zzaZD != null) {
                    return false;
                }
            } else if (!bool.equals(zzcVar.zzaZD)) {
                return false;
            }
            String str = this.zzaZE;
            String str2 = zzcVar.zzaZE;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            zzf zzfVar = this.zzaZB;
            int iHashCode2 = (iHashCode + (zzfVar == null ? 0 : zzfVar.hashCode())) * 31;
            zzd zzdVar = this.zzaZC;
            int iHashCode3 = (iHashCode2 + (zzdVar == null ? 0 : zzdVar.hashCode())) * 31;
            Boolean bool = this.zzaZD;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.zzaZE;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            zzf zzfVar = this.zzaZB;
            if (zzfVar != null) {
                zzsnVar.zza(1, zzfVar);
            }
            zzd zzdVar = this.zzaZC;
            if (zzdVar != null) {
                zzsnVar.zza(2, zzdVar);
            }
            Boolean bool = this.zzaZD;
            if (bool != null) {
                zzsnVar.zze(3, bool.booleanValue());
            }
            String str = this.zzaZE;
            if (str != null) {
                zzsnVar.zzn(4, str);
            }
            super.writeTo(zzsnVar);
        }

        public zzc zzDF() {
            this.zzaZB = null;
            this.zzaZC = null;
            this.zzaZD = null;
            this.zzaZE = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
        public zzc mergeFrom(zzsm zzsmVar) throws IOException {
            zzsu zzsuVar;
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        if (this.zzaZB == null) {
                            this.zzaZB = new zzf();
                        }
                        zzsuVar = this.zzaZB;
                        break;
                    case 18:
                        if (this.zzaZC == null) {
                            this.zzaZC = new zzd();
                        }
                        zzsuVar = this.zzaZC;
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzaZD = Boolean.valueOf(zzsmVar.zzJc());
                        continue;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        this.zzaZE = zzsmVar.readString();
                        continue;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        continue;
                        break;
                }
                zzsmVar.zza(zzsuVar);
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            zzf zzfVar = this.zzaZB;
            if (zzfVar != null) {
                iZzz += zzsn.zzc(1, zzfVar);
            }
            zzd zzdVar = this.zzaZC;
            if (zzdVar != null) {
                iZzz += zzsn.zzc(2, zzdVar);
            }
            Boolean bool = this.zzaZD;
            if (bool != null) {
                iZzz += zzsn.zzf(3, bool.booleanValue());
            }
            String str = this.zzaZE;
            return str != null ? iZzz + zzsn.zzo(4, str) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zzd.smali */
    public static final class zzd extends zzsu {
        public Integer zzaZF;
        public Boolean zzaZG;
        public String zzaZH;
        public String zzaZI;
        public String zzaZJ;

        public zzd() {
            zzDG();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzd)) {
                return false;
            }
            zzd zzdVar = (zzd) obj;
            Integer num = this.zzaZF;
            if (num == null) {
                if (zzdVar.zzaZF != null) {
                    return false;
                }
            } else if (!num.equals(zzdVar.zzaZF)) {
                return false;
            }
            Boolean bool = this.zzaZG;
            if (bool == null) {
                if (zzdVar.zzaZG != null) {
                    return false;
                }
            } else if (!bool.equals(zzdVar.zzaZG)) {
                return false;
            }
            String str = this.zzaZH;
            if (str == null) {
                if (zzdVar.zzaZH != null) {
                    return false;
                }
            } else if (!str.equals(zzdVar.zzaZH)) {
                return false;
            }
            String str2 = this.zzaZI;
            if (str2 == null) {
                if (zzdVar.zzaZI != null) {
                    return false;
                }
            } else if (!str2.equals(zzdVar.zzaZI)) {
                return false;
            }
            String str3 = this.zzaZJ;
            String str4 = zzdVar.zzaZJ;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzaZF;
            int iIntValue = (iHashCode + (num == null ? 0 : num.intValue())) * 31;
            Boolean bool = this.zzaZG;
            int iHashCode2 = (iIntValue + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.zzaZH;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zzaZI;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zzaZJ;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZF;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            Boolean bool = this.zzaZG;
            if (bool != null) {
                zzsnVar.zze(2, bool.booleanValue());
            }
            String str = this.zzaZH;
            if (str != null) {
                zzsnVar.zzn(3, str);
            }
            String str2 = this.zzaZI;
            if (str2 != null) {
                zzsnVar.zzn(4, str2);
            }
            String str3 = this.zzaZJ;
            if (str3 != null) {
                zzsnVar.zzn(5, str3);
            }
            super.writeTo(zzsnVar);
        }

        public zzd zzDG() {
            this.zzaZF = null;
            this.zzaZG = null;
            this.zzaZH = null;
            this.zzaZI = null;
            this.zzaZJ = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
        public zzd mergeFrom(zzsm zzsmVar) throws IOException {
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
                                this.zzaZF = Integer.valueOf(iZzJb);
                                break;
                        }
                        break;
                    case 16:
                        this.zzaZG = Boolean.valueOf(zzsmVar.zzJc());
                        break;
                    case 26:
                        this.zzaZH = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        this.zzaZI = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        this.zzaZJ = zzsmVar.readString();
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZF;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            Boolean bool = this.zzaZG;
            if (bool != null) {
                iZzz += zzsn.zzf(2, bool.booleanValue());
            }
            String str = this.zzaZH;
            if (str != null) {
                iZzz += zzsn.zzo(3, str);
            }
            String str2 = this.zzaZI;
            if (str2 != null) {
                iZzz += zzsn.zzo(4, str2);
            }
            String str3 = this.zzaZJ;
            return str3 != null ? iZzz + zzsn.zzo(5, str3) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zze.smali */
    public static final class zze extends zzsu {
        private static volatile zze[] zzaZK;
        public String zzaZL;
        public zzc zzaZM;
        public Integer zzaZv;

        public zze() {
            zzDI();
        }

        public static zze[] zzDH() {
            if (zzaZK == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZK == null) {
                        zzaZK = new zze[0];
                    }
                }
            }
            return zzaZK;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zze)) {
                return false;
            }
            zze zzeVar = (zze) obj;
            Integer num = this.zzaZv;
            if (num == null) {
                if (zzeVar.zzaZv != null) {
                    return false;
                }
            } else if (!num.equals(zzeVar.zzaZv)) {
                return false;
            }
            String str = this.zzaZL;
            if (str == null) {
                if (zzeVar.zzaZL != null) {
                    return false;
                }
            } else if (!str.equals(zzeVar.zzaZL)) {
                return false;
            }
            zzc zzcVar = this.zzaZM;
            zzc zzcVar2 = zzeVar.zzaZM;
            if (zzcVar == null) {
                if (zzcVar2 != null) {
                    return false;
                }
            } else if (!zzcVar.equals(zzcVar2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzaZv;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.zzaZL;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            zzc zzcVar = this.zzaZM;
            return iHashCode3 + (zzcVar != null ? zzcVar.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZv;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            String str = this.zzaZL;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            zzc zzcVar = this.zzaZM;
            if (zzcVar != null) {
                zzsnVar.zza(3, zzcVar);
            }
            super.writeTo(zzsnVar);
        }

        public zze zzDI() {
            this.zzaZv = null;
            this.zzaZL = null;
            this.zzaZM = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
        public zze mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzaZv = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 18:
                        this.zzaZL = zzsmVar.readString();
                        break;
                    case 26:
                        if (this.zzaZM == null) {
                            this.zzaZM = new zzc();
                        }
                        zzsmVar.zza(this.zzaZM);
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZv;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            String str = this.zzaZL;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            zzc zzcVar = this.zzaZM;
            return zzcVar != null ? iZzz + zzsn.zzc(3, zzcVar) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzpz$zzf.smali */
    public static final class zzf extends zzsu {
        public Integer zzaZN;
        public String zzaZO;
        public Boolean zzaZP;
        public String[] zzaZQ;

        public zzf() {
            zzDJ();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzf)) {
                return false;
            }
            zzf zzfVar = (zzf) obj;
            Integer num = this.zzaZN;
            if (num == null) {
                if (zzfVar.zzaZN != null) {
                    return false;
                }
            } else if (!num.equals(zzfVar.zzaZN)) {
                return false;
            }
            String str = this.zzaZO;
            if (str == null) {
                if (zzfVar.zzaZO != null) {
                    return false;
                }
            } else if (!str.equals(zzfVar.zzaZO)) {
                return false;
            }
            Boolean bool = this.zzaZP;
            if (bool == null) {
                if (zzfVar.zzaZP != null) {
                    return false;
                }
            } else if (!bool.equals(zzfVar.zzaZP)) {
                return false;
            }
            return zzss.equals(this.zzaZQ, zzfVar.zzaZQ);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzaZN;
            int iIntValue = (iHashCode + (num == null ? 0 : num.intValue())) * 31;
            String str = this.zzaZO;
            int iHashCode2 = (iIntValue + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.zzaZP;
            return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + zzss.hashCode(this.zzaZQ);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZN;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            String str = this.zzaZO;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            Boolean bool = this.zzaZP;
            if (bool != null) {
                zzsnVar.zze(3, bool.booleanValue());
            }
            String[] strArr = this.zzaZQ;
            if (strArr != null && strArr.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr2 = this.zzaZQ;
                    if (i >= strArr2.length) {
                        break;
                    }
                    String str2 = strArr2[i];
                    if (str2 != null) {
                        zzsnVar.zzn(4, str2);
                    }
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zzf zzDJ() {
            this.zzaZN = null;
            this.zzaZO = null;
            this.zzaZP = null;
            this.zzaZQ = zzsx.zzbuB;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
        public zzf mergeFrom(zzsm zzsmVar) throws IOException {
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
                                this.zzaZN = Integer.valueOf(iZzJb);
                                break;
                        }
                        break;
                    case 18:
                        this.zzaZO = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzaZP = Boolean.valueOf(zzsmVar.zzJc());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        int iZzc = zzsx.zzc(zzsmVar, 34);
                        String[] strArr = this.zzaZQ;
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
                        this.zzaZQ = strArr2;
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZN;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            String str = this.zzaZO;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            Boolean bool = this.zzaZP;
            if (bool != null) {
                iZzz += zzsn.zzf(3, bool.booleanValue());
            }
            String[] strArr = this.zzaZQ;
            if (strArr == null || strArr.length <= 0) {
                return iZzz;
            }
            int i = 0;
            int iZzgO = 0;
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.zzaZQ;
                if (i >= strArr2.length) {
                    return iZzz + iZzgO + (i2 * 1);
                }
                String str2 = strArr2[i];
                if (str2 != null) {
                    i2++;
                    iZzgO += zzsn.zzgO(str2);
                }
                i++;
            }
        }
    }
}
