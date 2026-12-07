package com.google.android.gms.internal;

import android.support.v4.view.MotionEventCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqa.smali */
public interface zzqa {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqa$zza.smali */
    public static final class zza extends zzsu {
        private static volatile zza[] zzaZR;
        public String name;
        public Boolean zzaZS;

        public zza() {
            zzDL();
        }

        public static zza[] zzDK() {
            if (zzaZR == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZR == null) {
                        zzaZR = new zza[0];
                    }
                }
            }
            return zzaZR;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            String str = this.name;
            if (str == null) {
                if (zzaVar.name != null) {
                    return false;
                }
            } else if (!str.equals(zzaVar.name)) {
                return false;
            }
            Boolean bool = this.zzaZS;
            Boolean bool2 = zzaVar.zzaZS;
            if (bool == null) {
                if (bool2 != null) {
                    return false;
                }
            } else if (!bool.equals(bool2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.zzaZS;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            String str = this.name;
            if (str != null) {
                zzsnVar.zzn(1, str);
            }
            Boolean bool = this.zzaZS;
            if (bool != null) {
                zzsnVar.zze(2, bool.booleanValue());
            }
            super.writeTo(zzsnVar);
        }

        public zza zzDL() {
            this.name = null;
            this.zzaZS = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            String str = this.name;
            if (str != null) {
                iZzz += zzsn.zzo(1, str);
            }
            Boolean bool = this.zzaZS;
            return bool != null ? iZzz + zzsn.zzf(2, bool.booleanValue()) : iZzz;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
        public zza mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        this.name = zzsmVar.readString();
                        break;
                    case 16:
                        this.zzaZS = Boolean.valueOf(zzsmVar.zzJc());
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
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqa$zzb.smali */
    public static final class zzb extends zzsu {
        public String zzaVt;
        public Long zzaZT;
        public Integer zzaZU;
        public zzc[] zzaZV;
        public zza[] zzaZW;
        public zzpz.zza[] zzaZX;

        public zzb() {
            zzDM();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            Long l = this.zzaZT;
            if (l == null) {
                if (zzbVar.zzaZT != null) {
                    return false;
                }
            } else if (!l.equals(zzbVar.zzaZT)) {
                return false;
            }
            String str = this.zzaVt;
            if (str == null) {
                if (zzbVar.zzaVt != null) {
                    return false;
                }
            } else if (!str.equals(zzbVar.zzaVt)) {
                return false;
            }
            Integer num = this.zzaZU;
            if (num == null) {
                if (zzbVar.zzaZU != null) {
                    return false;
                }
            } else if (!num.equals(zzbVar.zzaZU)) {
                return false;
            }
            return zzss.equals(this.zzaZV, zzbVar.zzaZV) && zzss.equals(this.zzaZW, zzbVar.zzaZW) && zzss.equals(this.zzaZX, zzbVar.zzaZX);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Long l = this.zzaZT;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.zzaVt;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.zzaZU;
            return ((((((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + zzss.hashCode(this.zzaZV)) * 31) + zzss.hashCode(this.zzaZW)) * 31) + zzss.hashCode(this.zzaZX);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Long l = this.zzaZT;
            if (l != null) {
                zzsnVar.zzb(1, l.longValue());
            }
            String str = this.zzaVt;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            Integer num = this.zzaZU;
            if (num != null) {
                zzsnVar.zzA(3, num.intValue());
            }
            zzc[] zzcVarArr = this.zzaZV;
            int i = 0;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzaZV;
                    if (i2 >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i2];
                    if (zzcVar != null) {
                        zzsnVar.zza(4, zzcVar);
                    }
                    i2++;
                }
            }
            zza[] zzaVarArr = this.zzaZW;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    zza[] zzaVarArr2 = this.zzaZW;
                    if (i3 >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i3];
                    if (zzaVar != null) {
                        zzsnVar.zza(5, zzaVar);
                    }
                    i3++;
                }
            }
            zzpz.zza[] zzaVarArr3 = this.zzaZX;
            if (zzaVarArr3 != null && zzaVarArr3.length > 0) {
                while (true) {
                    zzpz.zza[] zzaVarArr4 = this.zzaZX;
                    if (i >= zzaVarArr4.length) {
                        break;
                    }
                    zzpz.zza zzaVar2 = zzaVarArr4[i];
                    if (zzaVar2 != null) {
                        zzsnVar.zza(6, zzaVar2);
                    }
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzA, reason: merged with bridge method [inline-methods] */
        public zzb mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzaZT = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 18:
                        this.zzaVt = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzaZU = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        int iZzc = zzsx.zzc(zzsmVar, 34);
                        zzc[] zzcVarArr = this.zzaZV;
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
                        this.zzaZV = zzcVarArr2;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        int iZzc2 = zzsx.zzc(zzsmVar, 42);
                        zza[] zzaVarArr = this.zzaZW;
                        int length2 = zzaVarArr == null ? 0 : zzaVarArr.length;
                        int i2 = iZzc2 + length2;
                        zza[] zzaVarArr2 = new zza[i2];
                        if (length2 != 0) {
                            System.arraycopy(zzaVarArr, 0, zzaVarArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            zza zzaVar = new zza();
                            zzaVarArr2[length2] = zzaVar;
                            zzsmVar.zza(zzaVar);
                            zzsmVar.zzIX();
                            length2++;
                        }
                        zza zzaVar2 = new zza();
                        zzaVarArr2[length2] = zzaVar2;
                        zzsmVar.zza(zzaVar2);
                        this.zzaZW = zzaVarArr2;
                        break;
                    case 50:
                        int iZzc3 = zzsx.zzc(zzsmVar, 50);
                        zzpz.zza[] zzaVarArr3 = this.zzaZX;
                        int length3 = zzaVarArr3 == null ? 0 : zzaVarArr3.length;
                        int i3 = iZzc3 + length3;
                        zzpz.zza[] zzaVarArr4 = new zzpz.zza[i3];
                        if (length3 != 0) {
                            System.arraycopy(zzaVarArr3, 0, zzaVarArr4, 0, length3);
                        }
                        while (length3 < i3 - 1) {
                            zzpz.zza zzaVar3 = new zzpz.zza();
                            zzaVarArr4[length3] = zzaVar3;
                            zzsmVar.zza(zzaVar3);
                            zzsmVar.zzIX();
                            length3++;
                        }
                        zzpz.zza zzaVar4 = new zzpz.zza();
                        zzaVarArr4[length3] = zzaVar4;
                        zzsmVar.zza(zzaVar4);
                        this.zzaZX = zzaVarArr4;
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

        public zzb zzDM() {
            this.zzaZT = null;
            this.zzaVt = null;
            this.zzaZU = null;
            this.zzaZV = zzc.zzDN();
            this.zzaZW = zza.zzDK();
            this.zzaZX = zzpz.zza.zzDA();
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Long l = this.zzaZT;
            if (l != null) {
                iZzz += zzsn.zzd(1, l.longValue());
            }
            String str = this.zzaVt;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            Integer num = this.zzaZU;
            if (num != null) {
                iZzz += zzsn.zzC(3, num.intValue());
            }
            zzc[] zzcVarArr = this.zzaZV;
            int i = 0;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzaZV;
                    if (i2 >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i2];
                    if (zzcVar != null) {
                        iZzz += zzsn.zzc(4, zzcVar);
                    }
                    i2++;
                }
            }
            zza[] zzaVarArr = this.zzaZW;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    zza[] zzaVarArr2 = this.zzaZW;
                    if (i3 >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i3];
                    if (zzaVar != null) {
                        iZzz += zzsn.zzc(5, zzaVar);
                    }
                    i3++;
                }
            }
            zzpz.zza[] zzaVarArr3 = this.zzaZX;
            if (zzaVarArr3 != null && zzaVarArr3.length > 0) {
                while (true) {
                    zzpz.zza[] zzaVarArr4 = this.zzaZX;
                    if (i >= zzaVarArr4.length) {
                        break;
                    }
                    zzpz.zza zzaVar2 = zzaVarArr4[i];
                    if (zzaVar2 != null) {
                        iZzz += zzsn.zzc(6, zzaVar2);
                    }
                    i++;
                }
            }
            return iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqa$zzc.smali */
    public static final class zzc extends zzsu {
        private static volatile zzc[] zzaZY;
        public String key;
        public String value;

        public zzc() {
            zzDO();
        }

        public static zzc[] zzDN() {
            if (zzaZY == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZY == null) {
                        zzaZY = new zzc[0];
                    }
                }
            }
            return zzaZY;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) obj;
            String str = this.key;
            if (str == null) {
                if (zzcVar.key != null) {
                    return false;
                }
            } else if (!str.equals(zzcVar.key)) {
                return false;
            }
            String str2 = this.value;
            String str3 = zzcVar.value;
            if (str2 == null) {
                if (str3 != null) {
                    return false;
                }
            } else if (!str2.equals(str3)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            String str = this.key;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.value;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            String str = this.key;
            if (str != null) {
                zzsnVar.zzn(1, str);
            }
            String str2 = this.value;
            if (str2 != null) {
                zzsnVar.zzn(2, str2);
            }
            super.writeTo(zzsnVar);
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzB, reason: merged with bridge method [inline-methods] */
        public zzc mergeFrom(zzsm zzsmVar) throws IOException {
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
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public zzc zzDO() {
            this.key = null;
            this.value = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            String str = this.key;
            if (str != null) {
                iZzz += zzsn.zzo(1, str);
            }
            String str2 = this.value;
            return str2 != null ? iZzz + zzsn.zzo(2, str2) : iZzz;
        }
    }
}
