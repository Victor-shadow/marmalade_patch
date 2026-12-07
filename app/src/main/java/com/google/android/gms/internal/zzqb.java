package com.google.android.gms.internal;

import android.support.v4.media.TransportMediator;
import android.support.v4.view.MotionEventCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb.smali */
public interface zzqb {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zza.smali */
    public static final class zza extends zzsu {
        private static volatile zza[] zzaZZ;
        public Integer zzaZr;
        public zzf zzbaa;
        public zzf zzbab;
        public Boolean zzbac;

        public zza() {
            zzDQ();
        }

        public static zza[] zzDP() {
            if (zzaZZ == null) {
                synchronized (zzss.zzbut) {
                    if (zzaZZ == null) {
                        zzaZZ = new zza[0];
                    }
                }
            }
            return zzaZZ;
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
            zzf zzfVar = this.zzbaa;
            if (zzfVar == null) {
                if (zzaVar.zzbaa != null) {
                    return false;
                }
            } else if (!zzfVar.equals(zzaVar.zzbaa)) {
                return false;
            }
            zzf zzfVar2 = this.zzbab;
            if (zzfVar2 == null) {
                if (zzaVar.zzbab != null) {
                    return false;
                }
            } else if (!zzfVar2.equals(zzaVar.zzbab)) {
                return false;
            }
            Boolean bool = this.zzbac;
            Boolean bool2 = zzaVar.zzbac;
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
            Integer num = this.zzaZr;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            zzf zzfVar = this.zzbaa;
            int iHashCode3 = (iHashCode2 + (zzfVar == null ? 0 : zzfVar.hashCode())) * 31;
            zzf zzfVar2 = this.zzbab;
            int iHashCode4 = (iHashCode3 + (zzfVar2 == null ? 0 : zzfVar2.hashCode())) * 31;
            Boolean bool = this.zzbac;
            return iHashCode4 + (bool != null ? bool.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzaZr;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            zzf zzfVar = this.zzbaa;
            if (zzfVar != null) {
                zzsnVar.zza(2, zzfVar);
            }
            zzf zzfVar2 = this.zzbab;
            if (zzfVar2 != null) {
                zzsnVar.zza(3, zzfVar2);
            }
            Boolean bool = this.zzbac;
            if (bool != null) {
                zzsnVar.zze(4, bool.booleanValue());
            }
            super.writeTo(zzsnVar);
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzC, reason: merged with bridge method [inline-methods] */
        public zza mergeFrom(zzsm zzsmVar) throws IOException {
            zzf zzfVar;
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzaZr = Integer.valueOf(zzsmVar.zzJb());
                        continue;
                    case 18:
                        if (this.zzbaa == null) {
                            this.zzbaa = new zzf();
                        }
                        zzfVar = this.zzbaa;
                        break;
                    case 26:
                        if (this.zzbab == null) {
                            this.zzbab = new zzf();
                        }
                        zzfVar = this.zzbab;
                        break;
                    case 32:
                        this.zzbac = Boolean.valueOf(zzsmVar.zzJc());
                        continue;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        continue;
                        break;
                }
                zzsmVar.zza(zzfVar);
            }
        }

        public zza zzDQ() {
            this.zzaZr = null;
            this.zzbaa = null;
            this.zzbab = null;
            this.zzbac = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            Integer num = this.zzaZr;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            zzf zzfVar = this.zzbaa;
            if (zzfVar != null) {
                iZzz += zzsn.zzc(2, zzfVar);
            }
            zzf zzfVar2 = this.zzbab;
            if (zzfVar2 != null) {
                iZzz += zzsn.zzc(3, zzfVar2);
            }
            Boolean bool = this.zzbac;
            return bool != null ? iZzz + zzsn.zzf(4, bool.booleanValue()) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zzb.smali */
    public static final class zzb extends zzsu {
        private static volatile zzb[] zzbad;
        public Integer count;
        public String name;
        public zzc[] zzbae;
        public Long zzbaf;
        public Long zzbag;

        public zzb() {
            zzDS();
        }

        public static zzb[] zzDR() {
            if (zzbad == null) {
                synchronized (zzss.zzbut) {
                    if (zzbad == null) {
                        zzbad = new zzb[0];
                    }
                }
            }
            return zzbad;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            if (!zzss.equals(this.zzbae, zzbVar.zzbae)) {
                return false;
            }
            String str = this.name;
            if (str == null) {
                if (zzbVar.name != null) {
                    return false;
                }
            } else if (!str.equals(zzbVar.name)) {
                return false;
            }
            Long l = this.zzbaf;
            if (l == null) {
                if (zzbVar.zzbaf != null) {
                    return false;
                }
            } else if (!l.equals(zzbVar.zzbaf)) {
                return false;
            }
            Long l2 = this.zzbag;
            if (l2 == null) {
                if (zzbVar.zzbag != null) {
                    return false;
                }
            } else if (!l2.equals(zzbVar.zzbag)) {
                return false;
            }
            Integer num = this.count;
            Integer num2 = zzbVar.count;
            if (num == null) {
                if (num2 != null) {
                    return false;
                }
            } else if (!num.equals(num2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (((527 + getClass().getName().hashCode()) * 31) + zzss.hashCode(this.zzbae)) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.zzbaf;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.zzbag;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Integer num = this.count;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            zzc[] zzcVarArr = this.zzbae;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzbae;
                    if (i >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i];
                    if (zzcVar != null) {
                        zzsnVar.zza(1, zzcVar);
                    }
                    i++;
                }
            }
            String str = this.name;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            Long l = this.zzbaf;
            if (l != null) {
                zzsnVar.zzb(3, l.longValue());
            }
            Long l2 = this.zzbag;
            if (l2 != null) {
                zzsnVar.zzb(4, l2.longValue());
            }
            Integer num = this.count;
            if (num != null) {
                zzsnVar.zzA(5, num.intValue());
            }
            super.writeTo(zzsnVar);
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzD, reason: merged with bridge method [inline-methods] */
        public zzb mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        int iZzc = zzsx.zzc(zzsmVar, 10);
                        zzc[] zzcVarArr = this.zzbae;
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
                        this.zzbae = zzcVarArr2;
                        break;
                    case 18:
                        this.name = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzbaf = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 32:
                        this.zzbag = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_9 /* 40 */:
                        this.count = Integer.valueOf(zzsmVar.zzJb());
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

        public zzb zzDS() {
            this.zzbae = zzc.zzDT();
            this.name = null;
            this.zzbaf = null;
            this.zzbag = null;
            this.count = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            int iZzz = super.zzz();
            zzc[] zzcVarArr = this.zzbae;
            if (zzcVarArr != null && zzcVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zzc[] zzcVarArr2 = this.zzbae;
                    if (i >= zzcVarArr2.length) {
                        break;
                    }
                    zzc zzcVar = zzcVarArr2[i];
                    if (zzcVar != null) {
                        iZzz += zzsn.zzc(1, zzcVar);
                    }
                    i++;
                }
            }
            String str = this.name;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            Long l = this.zzbaf;
            if (l != null) {
                iZzz += zzsn.zzd(3, l.longValue());
            }
            Long l2 = this.zzbag;
            if (l2 != null) {
                iZzz += zzsn.zzd(4, l2.longValue());
            }
            Integer num = this.count;
            return num != null ? iZzz + zzsn.zzC(5, num.intValue()) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zzc.smali */
    public static final class zzc extends zzsu {
        private static volatile zzc[] zzbah;
        public String name;
        public Float zzaZo;
        public String zzamJ;
        public Long zzbai;

        public zzc() {
            zzDU();
        }

        public static zzc[] zzDT() {
            if (zzbah == null) {
                synchronized (zzss.zzbut) {
                    if (zzbah == null) {
                        zzbah = new zzc[0];
                    }
                }
            }
            return zzbah;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzc)) {
                return false;
            }
            zzc zzcVar = (zzc) obj;
            String str = this.name;
            if (str == null) {
                if (zzcVar.name != null) {
                    return false;
                }
            } else if (!str.equals(zzcVar.name)) {
                return false;
            }
            String str2 = this.zzamJ;
            if (str2 == null) {
                if (zzcVar.zzamJ != null) {
                    return false;
                }
            } else if (!str2.equals(zzcVar.zzamJ)) {
                return false;
            }
            Long l = this.zzbai;
            if (l == null) {
                if (zzcVar.zzbai != null) {
                    return false;
                }
            } else if (!l.equals(zzcVar.zzbai)) {
                return false;
            }
            Float f = this.zzaZo;
            Float f2 = zzcVar.zzaZo;
            if (f == null) {
                if (f2 != null) {
                    return false;
                }
            } else if (!f.equals(f2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zzamJ;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l = this.zzbai;
            int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
            Float f = this.zzaZo;
            return iHashCode4 + (f != null ? f.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            String str = this.name;
            if (str != null) {
                zzsnVar.zzn(1, str);
            }
            String str2 = this.zzamJ;
            if (str2 != null) {
                zzsnVar.zzn(2, str2);
            }
            Long l = this.zzbai;
            if (l != null) {
                zzsnVar.zzb(3, l.longValue());
            }
            Float f = this.zzaZo;
            if (f != null) {
                zzsnVar.zzb(4, f.floatValue());
            }
            super.writeTo(zzsnVar);
        }

        public zzc zzDU() {
            this.name = null;
            this.zzamJ = null;
            this.zzbai = null;
            this.zzaZo = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzE, reason: merged with bridge method [inline-methods] */
        public zzc mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        this.name = zzsmVar.readString();
                        break;
                    case 18:
                        this.zzamJ = zzsmVar.readString();
                        break;
                    case MotionEventCompat.AXIS_DISTANCE /* 24 */:
                        this.zzbai = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        this.zzaZo = Float.valueOf(zzsmVar.readFloat());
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
            String str = this.name;
            if (str != null) {
                iZzz += zzsn.zzo(1, str);
            }
            String str2 = this.zzamJ;
            if (str2 != null) {
                iZzz += zzsn.zzo(2, str2);
            }
            Long l = this.zzbai;
            if (l != null) {
                iZzz += zzsn.zzd(3, l.longValue());
            }
            Float f = this.zzaZo;
            return f != null ? iZzz + zzsn.zzc(4, f.floatValue()) : iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zzd.smali */
    public static final class zzd extends zzsu {
        public zze[] zzbaj;

        public zzd() {
            zzDV();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof zzd) && zzss.equals(this.zzbaj, ((zzd) obj).zzbaj);
        }

        public int hashCode() {
            return ((527 + getClass().getName().hashCode()) * 31) + zzss.hashCode(this.zzbaj);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            zze[] zzeVarArr = this.zzbaj;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzbaj;
                    if (i >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i];
                    if (zzeVar != null) {
                        zzsnVar.zza(1, zzeVar);
                    }
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zzd zzDV() {
            this.zzbaj = zze.zzDW();
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzF, reason: merged with bridge method [inline-methods] */
        public zzd mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 10:
                        int iZzc = zzsx.zzc(zzsmVar, 10);
                        zze[] zzeVarArr = this.zzbaj;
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
                        this.zzbaj = zzeVarArr2;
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
            zze[] zzeVarArr = this.zzbaj;
            if (zzeVarArr != null && zzeVarArr.length > 0) {
                int i = 0;
                while (true) {
                    zze[] zzeVarArr2 = this.zzbaj;
                    if (i >= zzeVarArr2.length) {
                        break;
                    }
                    zze zzeVar = zzeVarArr2[i];
                    if (zzeVar != null) {
                        iZzz += zzsn.zzc(1, zzeVar);
                    }
                    i++;
                }
            }
            return iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zze.smali */
    public static final class zze extends zzsu {
        private static volatile zze[] zzbak;
        public String appId;
        public String osVersion;
        public String zzaMV;
        public String zzaVt;
        public String zzaVu;
        public String zzaVx;
        public Boolean zzbaA;
        public String zzbaB;
        public Long zzbaC;
        public Integer zzbaD;
        public Boolean zzbaE;
        public zza[] zzbaF;
        public Integer zzbal;
        public zzb[] zzbam;
        public zzg[] zzban;
        public Long zzbao;
        public Long zzbap;
        public Long zzbaq;
        public Long zzbar;
        public Long zzbas;
        public String zzbat;
        public String zzbau;
        public String zzbav;
        public Integer zzbaw;
        public Long zzbax;
        public Long zzbay;
        public String zzbaz;

        public zze() {
            zzDX();
        }

        public static zze[] zzDW() {
            if (zzbak == null) {
                synchronized (zzss.zzbut) {
                    if (zzbak == null) {
                        zzbak = new zze[0];
                    }
                }
            }
            return zzbak;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zze)) {
                return false;
            }
            zze zzeVar = (zze) obj;
            Integer num = this.zzbal;
            if (num == null) {
                if (zzeVar.zzbal != null) {
                    return false;
                }
            } else if (!num.equals(zzeVar.zzbal)) {
                return false;
            }
            if (!zzss.equals(this.zzbam, zzeVar.zzbam) || !zzss.equals(this.zzban, zzeVar.zzban)) {
                return false;
            }
            Long l = this.zzbao;
            if (l == null) {
                if (zzeVar.zzbao != null) {
                    return false;
                }
            } else if (!l.equals(zzeVar.zzbao)) {
                return false;
            }
            Long l2 = this.zzbap;
            if (l2 == null) {
                if (zzeVar.zzbap != null) {
                    return false;
                }
            } else if (!l2.equals(zzeVar.zzbap)) {
                return false;
            }
            Long l3 = this.zzbaq;
            if (l3 == null) {
                if (zzeVar.zzbaq != null) {
                    return false;
                }
            } else if (!l3.equals(zzeVar.zzbaq)) {
                return false;
            }
            Long l4 = this.zzbar;
            if (l4 == null) {
                if (zzeVar.zzbar != null) {
                    return false;
                }
            } else if (!l4.equals(zzeVar.zzbar)) {
                return false;
            }
            Long l5 = this.zzbas;
            if (l5 == null) {
                if (zzeVar.zzbas != null) {
                    return false;
                }
            } else if (!l5.equals(zzeVar.zzbas)) {
                return false;
            }
            String str = this.zzbat;
            if (str == null) {
                if (zzeVar.zzbat != null) {
                    return false;
                }
            } else if (!str.equals(zzeVar.zzbat)) {
                return false;
            }
            String str2 = this.osVersion;
            if (str2 == null) {
                if (zzeVar.osVersion != null) {
                    return false;
                }
            } else if (!str2.equals(zzeVar.osVersion)) {
                return false;
            }
            String str3 = this.zzbau;
            if (str3 == null) {
                if (zzeVar.zzbau != null) {
                    return false;
                }
            } else if (!str3.equals(zzeVar.zzbau)) {
                return false;
            }
            String str4 = this.zzbav;
            if (str4 == null) {
                if (zzeVar.zzbav != null) {
                    return false;
                }
            } else if (!str4.equals(zzeVar.zzbav)) {
                return false;
            }
            Integer num2 = this.zzbaw;
            if (num2 == null) {
                if (zzeVar.zzbaw != null) {
                    return false;
                }
            } else if (!num2.equals(zzeVar.zzbaw)) {
                return false;
            }
            String str5 = this.zzaVu;
            if (str5 == null) {
                if (zzeVar.zzaVu != null) {
                    return false;
                }
            } else if (!str5.equals(zzeVar.zzaVu)) {
                return false;
            }
            String str6 = this.appId;
            if (str6 == null) {
                if (zzeVar.appId != null) {
                    return false;
                }
            } else if (!str6.equals(zzeVar.appId)) {
                return false;
            }
            String str7 = this.zzaMV;
            if (str7 == null) {
                if (zzeVar.zzaMV != null) {
                    return false;
                }
            } else if (!str7.equals(zzeVar.zzaMV)) {
                return false;
            }
            Long l6 = this.zzbax;
            if (l6 == null) {
                if (zzeVar.zzbax != null) {
                    return false;
                }
            } else if (!l6.equals(zzeVar.zzbax)) {
                return false;
            }
            Long l7 = this.zzbay;
            if (l7 == null) {
                if (zzeVar.zzbay != null) {
                    return false;
                }
            } else if (!l7.equals(zzeVar.zzbay)) {
                return false;
            }
            String str8 = this.zzbaz;
            if (str8 == null) {
                if (zzeVar.zzbaz != null) {
                    return false;
                }
            } else if (!str8.equals(zzeVar.zzbaz)) {
                return false;
            }
            Boolean bool = this.zzbaA;
            if (bool == null) {
                if (zzeVar.zzbaA != null) {
                    return false;
                }
            } else if (!bool.equals(zzeVar.zzbaA)) {
                return false;
            }
            String str9 = this.zzbaB;
            if (str9 == null) {
                if (zzeVar.zzbaB != null) {
                    return false;
                }
            } else if (!str9.equals(zzeVar.zzbaB)) {
                return false;
            }
            Long l8 = this.zzbaC;
            if (l8 == null) {
                if (zzeVar.zzbaC != null) {
                    return false;
                }
            } else if (!l8.equals(zzeVar.zzbaC)) {
                return false;
            }
            Integer num3 = this.zzbaD;
            if (num3 == null) {
                if (zzeVar.zzbaD != null) {
                    return false;
                }
            } else if (!num3.equals(zzeVar.zzbaD)) {
                return false;
            }
            String str10 = this.zzaVx;
            if (str10 == null) {
                if (zzeVar.zzaVx != null) {
                    return false;
                }
            } else if (!str10.equals(zzeVar.zzaVx)) {
                return false;
            }
            String str11 = this.zzaVt;
            if (str11 == null) {
                if (zzeVar.zzaVt != null) {
                    return false;
                }
            } else if (!str11.equals(zzeVar.zzaVt)) {
                return false;
            }
            Boolean bool2 = this.zzbaE;
            if (bool2 == null) {
                if (zzeVar.zzbaE != null) {
                    return false;
                }
            } else if (!bool2.equals(zzeVar.zzbaE)) {
                return false;
            }
            return zzss.equals(this.zzbaF, zzeVar.zzbaF);
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Integer num = this.zzbal;
            int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + zzss.hashCode(this.zzbam)) * 31) + zzss.hashCode(this.zzban)) * 31;
            Long l = this.zzbao;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.zzbap;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.zzbaq;
            int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
            Long l4 = this.zzbar;
            int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
            Long l5 = this.zzbas;
            int iHashCode7 = (iHashCode6 + (l5 == null ? 0 : l5.hashCode())) * 31;
            String str = this.zzbat;
            int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.osVersion;
            int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zzbau;
            int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.zzbav;
            int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num2 = this.zzbaw;
            int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str5 = this.zzaVu;
            int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.appId;
            int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.zzaMV;
            int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Long l6 = this.zzbax;
            int iHashCode16 = (iHashCode15 + (l6 == null ? 0 : l6.hashCode())) * 31;
            Long l7 = this.zzbay;
            int iHashCode17 = (iHashCode16 + (l7 == null ? 0 : l7.hashCode())) * 31;
            String str8 = this.zzbaz;
            int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
            Boolean bool = this.zzbaA;
            int iHashCode19 = (iHashCode18 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str9 = this.zzbaB;
            int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Long l8 = this.zzbaC;
            int iHashCode21 = (iHashCode20 + (l8 == null ? 0 : l8.hashCode())) * 31;
            Integer num3 = this.zzbaD;
            int iHashCode22 = (iHashCode21 + (num3 == null ? 0 : num3.hashCode())) * 31;
            String str10 = this.zzaVx;
            int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.zzaVt;
            int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
            Boolean bool2 = this.zzbaE;
            return ((iHashCode24 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + zzss.hashCode(this.zzbaF);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Integer num = this.zzbal;
            if (num != null) {
                zzsnVar.zzA(1, num.intValue());
            }
            zzb[] zzbVarArr = this.zzbam;
            int i = 0;
            if (zzbVarArr != null && zzbVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zzb[] zzbVarArr2 = this.zzbam;
                    if (i2 >= zzbVarArr2.length) {
                        break;
                    }
                    zzb zzbVar = zzbVarArr2[i2];
                    if (zzbVar != null) {
                        zzsnVar.zza(2, zzbVar);
                    }
                    i2++;
                }
            }
            zzg[] zzgVarArr = this.zzban;
            if (zzgVarArr != null && zzgVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    zzg[] zzgVarArr2 = this.zzban;
                    if (i3 >= zzgVarArr2.length) {
                        break;
                    }
                    zzg zzgVar = zzgVarArr2[i3];
                    if (zzgVar != null) {
                        zzsnVar.zza(3, zzgVar);
                    }
                    i3++;
                }
            }
            Long l = this.zzbao;
            if (l != null) {
                zzsnVar.zzb(4, l.longValue());
            }
            Long l2 = this.zzbap;
            if (l2 != null) {
                zzsnVar.zzb(5, l2.longValue());
            }
            Long l3 = this.zzbaq;
            if (l3 != null) {
                zzsnVar.zzb(6, l3.longValue());
            }
            Long l4 = this.zzbas;
            if (l4 != null) {
                zzsnVar.zzb(7, l4.longValue());
            }
            String str = this.zzbat;
            if (str != null) {
                zzsnVar.zzn(8, str);
            }
            String str2 = this.osVersion;
            if (str2 != null) {
                zzsnVar.zzn(9, str2);
            }
            String str3 = this.zzbau;
            if (str3 != null) {
                zzsnVar.zzn(10, str3);
            }
            String str4 = this.zzbav;
            if (str4 != null) {
                zzsnVar.zzn(11, str4);
            }
            Integer num2 = this.zzbaw;
            if (num2 != null) {
                zzsnVar.zzA(12, num2.intValue());
            }
            String str5 = this.zzaVu;
            if (str5 != null) {
                zzsnVar.zzn(13, str5);
            }
            String str6 = this.appId;
            if (str6 != null) {
                zzsnVar.zzn(14, str6);
            }
            String str7 = this.zzaMV;
            if (str7 != null) {
                zzsnVar.zzn(16, str7);
            }
            Long l5 = this.zzbax;
            if (l5 != null) {
                zzsnVar.zzb(17, l5.longValue());
            }
            Long l6 = this.zzbay;
            if (l6 != null) {
                zzsnVar.zzb(18, l6.longValue());
            }
            String str8 = this.zzbaz;
            if (str8 != null) {
                zzsnVar.zzn(19, str8);
            }
            Boolean bool = this.zzbaA;
            if (bool != null) {
                zzsnVar.zze(20, bool.booleanValue());
            }
            String str9 = this.zzbaB;
            if (str9 != null) {
                zzsnVar.zzn(21, str9);
            }
            Long l7 = this.zzbaC;
            if (l7 != null) {
                zzsnVar.zzb(22, l7.longValue());
            }
            Integer num3 = this.zzbaD;
            if (num3 != null) {
                zzsnVar.zzA(23, num3.intValue());
            }
            String str10 = this.zzaVx;
            if (str10 != null) {
                zzsnVar.zzn(24, str10);
            }
            String str11 = this.zzaVt;
            if (str11 != null) {
                zzsnVar.zzn(25, str11);
            }
            Long l8 = this.zzbar;
            if (l8 != null) {
                zzsnVar.zzb(26, l8.longValue());
            }
            Boolean bool2 = this.zzbaE;
            if (bool2 != null) {
                zzsnVar.zze(28, bool2.booleanValue());
            }
            zza[] zzaVarArr = this.zzbaF;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                while (true) {
                    zza[] zzaVarArr2 = this.zzbaF;
                    if (i >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i];
                    if (zzaVar != null) {
                        zzsnVar.zza(29, zzaVar);
                    }
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zze zzDX() {
            this.zzbal = null;
            this.zzbam = zzb.zzDR();
            this.zzban = zzg.zzDZ();
            this.zzbao = null;
            this.zzbap = null;
            this.zzbaq = null;
            this.zzbar = null;
            this.zzbas = null;
            this.zzbat = null;
            this.osVersion = null;
            this.zzbau = null;
            this.zzbav = null;
            this.zzbaw = null;
            this.zzaVu = null;
            this.appId = null;
            this.zzaMV = null;
            this.zzbax = null;
            this.zzbay = null;
            this.zzbaz = null;
            this.zzbaA = null;
            this.zzbaB = null;
            this.zzbaC = null;
            this.zzbaD = null;
            this.zzaVx = null;
            this.zzaVt = null;
            this.zzbaE = null;
            this.zzbaF = zza.zzDP();
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzG, reason: merged with bridge method [inline-methods] */
        public zze mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzbal = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 18:
                        int iZzc = zzsx.zzc(zzsmVar, 18);
                        zzb[] zzbVarArr = this.zzbam;
                        int length = zzbVarArr == null ? 0 : zzbVarArr.length;
                        int i = iZzc + length;
                        zzb[] zzbVarArr2 = new zzb[i];
                        if (length != 0) {
                            System.arraycopy(zzbVarArr, 0, zzbVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            zzb zzbVar = new zzb();
                            zzbVarArr2[length] = zzbVar;
                            zzsmVar.zza(zzbVar);
                            zzsmVar.zzIX();
                            length++;
                        }
                        zzb zzbVar2 = new zzb();
                        zzbVarArr2[length] = zzbVar2;
                        zzsmVar.zza(zzbVar2);
                        this.zzbam = zzbVarArr2;
                        break;
                    case 26:
                        int iZzc2 = zzsx.zzc(zzsmVar, 26);
                        zzg[] zzgVarArr = this.zzban;
                        int length2 = zzgVarArr == null ? 0 : zzgVarArr.length;
                        int i2 = iZzc2 + length2;
                        zzg[] zzgVarArr2 = new zzg[i2];
                        if (length2 != 0) {
                            System.arraycopy(zzgVarArr, 0, zzgVarArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            zzg zzgVar = new zzg();
                            zzgVarArr2[length2] = zzgVar;
                            zzsmVar.zza(zzgVar);
                            zzsmVar.zzIX();
                            length2++;
                        }
                        zzg zzgVar2 = new zzg();
                        zzgVarArr2[length2] = zzgVar2;
                        zzsmVar.zza(zzgVar2);
                        this.zzban = zzgVarArr2;
                        break;
                    case 32:
                        this.zzbao = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_9 /* 40 */:
                        this.zzbap = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 48:
                        this.zzbaq = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 56:
                        this.zzbas = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 66:
                        this.zzbat = zzsmVar.readString();
                        break;
                    case 74:
                        this.osVersion = zzsmVar.readString();
                        break;
                    case 82:
                        this.zzbau = zzsmVar.readString();
                        break;
                    case 90:
                        this.zzbav = zzsmVar.readString();
                        break;
                    case 96:
                        this.zzbaw = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 106:
                        this.zzaVu = zzsmVar.readString();
                        break;
                    case 114:
                        this.appId = zzsmVar.readString();
                        break;
                    case TransportMediator.KEYCODE_MEDIA_RECORD /* 130 */:
                        this.zzaMV = zzsmVar.readString();
                        break;
                    case 136:
                        this.zzbax = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 144:
                        this.zzbay = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 154:
                        this.zzbaz = zzsmVar.readString();
                        break;
                    case 160:
                        this.zzbaA = Boolean.valueOf(zzsmVar.zzJc());
                        break;
                    case 170:
                        this.zzbaB = zzsmVar.readString();
                        break;
                    case 176:
                        this.zzbaC = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 184:
                        this.zzbaD = Integer.valueOf(zzsmVar.zzJb());
                        break;
                    case 194:
                        this.zzaVx = zzsmVar.readString();
                        break;
                    case 202:
                        this.zzaVt = zzsmVar.readString();
                        break;
                    case 208:
                        this.zzbar = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 224:
                        this.zzbaE = Boolean.valueOf(zzsmVar.zzJc());
                        break;
                    case 234:
                        int iZzc3 = zzsx.zzc(zzsmVar, 234);
                        zza[] zzaVarArr = this.zzbaF;
                        int length3 = zzaVarArr == null ? 0 : zzaVarArr.length;
                        int i3 = iZzc3 + length3;
                        zza[] zzaVarArr2 = new zza[i3];
                        if (length3 != 0) {
                            System.arraycopy(zzaVarArr, 0, zzaVarArr2, 0, length3);
                        }
                        while (length3 < i3 - 1) {
                            zza zzaVar = new zza();
                            zzaVarArr2[length3] = zzaVar;
                            zzsmVar.zza(zzaVar);
                            zzsmVar.zzIX();
                            length3++;
                        }
                        zza zzaVar2 = new zza();
                        zzaVarArr2[length3] = zzaVar2;
                        zzsmVar.zza(zzaVar2);
                        this.zzbaF = zzaVarArr2;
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
            Integer num = this.zzbal;
            if (num != null) {
                iZzz += zzsn.zzC(1, num.intValue());
            }
            zzb[] zzbVarArr = this.zzbam;
            int i = 0;
            if (zzbVarArr != null && zzbVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zzb[] zzbVarArr2 = this.zzbam;
                    if (i2 >= zzbVarArr2.length) {
                        break;
                    }
                    zzb zzbVar = zzbVarArr2[i2];
                    if (zzbVar != null) {
                        iZzz += zzsn.zzc(2, zzbVar);
                    }
                    i2++;
                }
            }
            zzg[] zzgVarArr = this.zzban;
            if (zzgVarArr != null && zzgVarArr.length > 0) {
                int i3 = 0;
                while (true) {
                    zzg[] zzgVarArr2 = this.zzban;
                    if (i3 >= zzgVarArr2.length) {
                        break;
                    }
                    zzg zzgVar = zzgVarArr2[i3];
                    if (zzgVar != null) {
                        iZzz += zzsn.zzc(3, zzgVar);
                    }
                    i3++;
                }
            }
            Long l = this.zzbao;
            if (l != null) {
                iZzz += zzsn.zzd(4, l.longValue());
            }
            Long l2 = this.zzbap;
            if (l2 != null) {
                iZzz += zzsn.zzd(5, l2.longValue());
            }
            Long l3 = this.zzbaq;
            if (l3 != null) {
                iZzz += zzsn.zzd(6, l3.longValue());
            }
            Long l4 = this.zzbas;
            if (l4 != null) {
                iZzz += zzsn.zzd(7, l4.longValue());
            }
            String str = this.zzbat;
            if (str != null) {
                iZzz += zzsn.zzo(8, str);
            }
            String str2 = this.osVersion;
            if (str2 != null) {
                iZzz += zzsn.zzo(9, str2);
            }
            String str3 = this.zzbau;
            if (str3 != null) {
                iZzz += zzsn.zzo(10, str3);
            }
            String str4 = this.zzbav;
            if (str4 != null) {
                iZzz += zzsn.zzo(11, str4);
            }
            Integer num2 = this.zzbaw;
            if (num2 != null) {
                iZzz += zzsn.zzC(12, num2.intValue());
            }
            String str5 = this.zzaVu;
            if (str5 != null) {
                iZzz += zzsn.zzo(13, str5);
            }
            String str6 = this.appId;
            if (str6 != null) {
                iZzz += zzsn.zzo(14, str6);
            }
            String str7 = this.zzaMV;
            if (str7 != null) {
                iZzz += zzsn.zzo(16, str7);
            }
            Long l5 = this.zzbax;
            if (l5 != null) {
                iZzz += zzsn.zzd(17, l5.longValue());
            }
            Long l6 = this.zzbay;
            if (l6 != null) {
                iZzz += zzsn.zzd(18, l6.longValue());
            }
            String str8 = this.zzbaz;
            if (str8 != null) {
                iZzz += zzsn.zzo(19, str8);
            }
            Boolean bool = this.zzbaA;
            if (bool != null) {
                iZzz += zzsn.zzf(20, bool.booleanValue());
            }
            String str9 = this.zzbaB;
            if (str9 != null) {
                iZzz += zzsn.zzo(21, str9);
            }
            Long l7 = this.zzbaC;
            if (l7 != null) {
                iZzz += zzsn.zzd(22, l7.longValue());
            }
            Integer num3 = this.zzbaD;
            if (num3 != null) {
                iZzz += zzsn.zzC(23, num3.intValue());
            }
            String str10 = this.zzaVx;
            if (str10 != null) {
                iZzz += zzsn.zzo(24, str10);
            }
            String str11 = this.zzaVt;
            if (str11 != null) {
                iZzz += zzsn.zzo(25, str11);
            }
            Long l8 = this.zzbar;
            if (l8 != null) {
                iZzz += zzsn.zzd(26, l8.longValue());
            }
            Boolean bool2 = this.zzbaE;
            if (bool2 != null) {
                iZzz += zzsn.zzf(28, bool2.booleanValue());
            }
            zza[] zzaVarArr = this.zzbaF;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                while (true) {
                    zza[] zzaVarArr2 = this.zzbaF;
                    if (i >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i];
                    if (zzaVar != null) {
                        iZzz += zzsn.zzc(29, zzaVar);
                    }
                    i++;
                }
            }
            return iZzz;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zzf.smali */
    public static final class zzf extends zzsu {
        public long[] zzbaG;
        public long[] zzbaH;

        public zzf() {
            zzDY();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzf)) {
                return false;
            }
            zzf zzfVar = (zzf) obj;
            return zzss.equals(this.zzbaG, zzfVar.zzbaG) && zzss.equals(this.zzbaH, zzfVar.zzbaH);
        }

        public int hashCode() {
            return ((((527 + getClass().getName().hashCode()) * 31) + zzss.hashCode(this.zzbaG)) * 31) + zzss.hashCode(this.zzbaH);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            long[] jArr = this.zzbaG;
            int i = 0;
            if (jArr != null && jArr.length > 0) {
                int i2 = 0;
                while (true) {
                    long[] jArr2 = this.zzbaG;
                    if (i2 >= jArr2.length) {
                        break;
                    }
                    zzsnVar.zza(1, jArr2[i2]);
                    i2++;
                }
            }
            long[] jArr3 = this.zzbaH;
            if (jArr3 != null && jArr3.length > 0) {
                while (true) {
                    long[] jArr4 = this.zzbaH;
                    if (i >= jArr4.length) {
                        break;
                    }
                    zzsnVar.zza(2, jArr4[i]);
                    i++;
                }
            }
            super.writeTo(zzsnVar);
        }

        public zzf zzDY() {
            this.zzbaG = zzsx.zzbux;
            this.zzbaH = zzsx.zzbux;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzH, reason: merged with bridge method [inline-methods] */
        public zzf mergeFrom(zzsm zzsmVar) throws IOException {
            int iZzmq;
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        int iZzc = zzsx.zzc(zzsmVar, 8);
                        long[] jArr = this.zzbaG;
                        int length = jArr == null ? 0 : jArr.length;
                        int i = iZzc + length;
                        long[] jArr2 = new long[i];
                        if (length != 0) {
                            System.arraycopy(jArr, 0, jArr2, 0, length);
                        }
                        while (length < i - 1) {
                            jArr2[length] = zzsmVar.zzIZ();
                            zzsmVar.zzIX();
                            length++;
                        }
                        jArr2[length] = zzsmVar.zzIZ();
                        this.zzbaG = jArr2;
                        continue;
                    case 10:
                        iZzmq = zzsmVar.zzmq(zzsmVar.zzJf());
                        int position = zzsmVar.getPosition();
                        int i2 = 0;
                        while (zzsmVar.zzJk() > 0) {
                            zzsmVar.zzIZ();
                            i2++;
                        }
                        zzsmVar.zzms(position);
                        long[] jArr3 = this.zzbaG;
                        int length2 = jArr3 == null ? 0 : jArr3.length;
                        int i3 = i2 + length2;
                        long[] jArr4 = new long[i3];
                        if (length2 != 0) {
                            System.arraycopy(jArr3, 0, jArr4, 0, length2);
                        }
                        while (length2 < i3) {
                            jArr4[length2] = zzsmVar.zzIZ();
                            length2++;
                        }
                        this.zzbaG = jArr4;
                        break;
                    case 16:
                        int iZzc2 = zzsx.zzc(zzsmVar, 16);
                        long[] jArr5 = this.zzbaH;
                        int length3 = jArr5 == null ? 0 : jArr5.length;
                        int i4 = iZzc2 + length3;
                        long[] jArr6 = new long[i4];
                        if (length3 != 0) {
                            System.arraycopy(jArr5, 0, jArr6, 0, length3);
                        }
                        while (length3 < i4 - 1) {
                            jArr6[length3] = zzsmVar.zzIZ();
                            zzsmVar.zzIX();
                            length3++;
                        }
                        jArr6[length3] = zzsmVar.zzIZ();
                        this.zzbaH = jArr6;
                        continue;
                    case 18:
                        iZzmq = zzsmVar.zzmq(zzsmVar.zzJf());
                        int position2 = zzsmVar.getPosition();
                        int i5 = 0;
                        while (zzsmVar.zzJk() > 0) {
                            zzsmVar.zzIZ();
                            i5++;
                        }
                        zzsmVar.zzms(position2);
                        long[] jArr7 = this.zzbaH;
                        int length4 = jArr7 == null ? 0 : jArr7.length;
                        int i6 = i5 + length4;
                        long[] jArr8 = new long[i6];
                        if (length4 != 0) {
                            System.arraycopy(jArr7, 0, jArr8, 0, length4);
                        }
                        while (length4 < i6) {
                            jArr8[length4] = zzsmVar.zzIZ();
                            length4++;
                        }
                        this.zzbaH = jArr8;
                        break;
                    default:
                        if (!zzsx.zzb(zzsmVar, iZzIX)) {
                            return this;
                        }
                        continue;
                        break;
                }
                zzsmVar.zzmr(iZzmq);
            }
        }

        @Override // com.google.android.gms.internal.zzsu
        protected int zzz() {
            long[] jArr;
            int iZzz = super.zzz();
            long[] jArr2 = this.zzbaG;
            int i = 0;
            if (jArr2 != null && jArr2.length > 0) {
                int i2 = 0;
                int iZzar = 0;
                while (true) {
                    jArr = this.zzbaG;
                    if (i2 >= jArr.length) {
                        break;
                    }
                    iZzar += zzsn.zzar(jArr[i2]);
                    i2++;
                }
                iZzz = iZzz + iZzar + (jArr.length * 1);
            }
            long[] jArr3 = this.zzbaH;
            if (jArr3 == null || jArr3.length <= 0) {
                return iZzz;
            }
            int iZzar2 = 0;
            while (true) {
                long[] jArr4 = this.zzbaH;
                if (i >= jArr4.length) {
                    return iZzz + iZzar2 + (jArr4.length * 1);
                }
                iZzar2 += zzsn.zzar(jArr4[i]);
                i++;
            }
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzqb$zzg.smali */
    public static final class zzg extends zzsu {
        private static volatile zzg[] zzbaI;
        public String name;
        public Float zzaZo;
        public String zzamJ;
        public Long zzbaJ;
        public Long zzbai;

        public zzg() {
            zzEa();
        }

        public static zzg[] zzDZ() {
            if (zzbaI == null) {
                synchronized (zzss.zzbut) {
                    if (zzbaI == null) {
                        zzbaI = new zzg[0];
                    }
                }
            }
            return zzbaI;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zzg)) {
                return false;
            }
            zzg zzgVar = (zzg) obj;
            Long l = this.zzbaJ;
            if (l == null) {
                if (zzgVar.zzbaJ != null) {
                    return false;
                }
            } else if (!l.equals(zzgVar.zzbaJ)) {
                return false;
            }
            String str = this.name;
            if (str == null) {
                if (zzgVar.name != null) {
                    return false;
                }
            } else if (!str.equals(zzgVar.name)) {
                return false;
            }
            String str2 = this.zzamJ;
            if (str2 == null) {
                if (zzgVar.zzamJ != null) {
                    return false;
                }
            } else if (!str2.equals(zzgVar.zzamJ)) {
                return false;
            }
            Long l2 = this.zzbai;
            if (l2 == null) {
                if (zzgVar.zzbai != null) {
                    return false;
                }
            } else if (!l2.equals(zzgVar.zzbai)) {
                return false;
            }
            Float f = this.zzaZo;
            Float f2 = zzgVar.zzaZo;
            if (f == null) {
                if (f2 != null) {
                    return false;
                }
            } else if (!f.equals(f2)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = (527 + getClass().getName().hashCode()) * 31;
            Long l = this.zzbaJ;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.name;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zzamJ;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l2 = this.zzbai;
            int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Float f = this.zzaZo;
            return iHashCode5 + (f != null ? f.hashCode() : 0);
        }

        @Override // com.google.android.gms.internal.zzsu
        public void writeTo(zzsn zzsnVar) throws IOException {
            Long l = this.zzbaJ;
            if (l != null) {
                zzsnVar.zzb(1, l.longValue());
            }
            String str = this.name;
            if (str != null) {
                zzsnVar.zzn(2, str);
            }
            String str2 = this.zzamJ;
            if (str2 != null) {
                zzsnVar.zzn(3, str2);
            }
            Long l2 = this.zzbai;
            if (l2 != null) {
                zzsnVar.zzb(4, l2.longValue());
            }
            Float f = this.zzaZo;
            if (f != null) {
                zzsnVar.zzb(5, f.floatValue());
            }
            super.writeTo(zzsnVar);
        }

        public zzg zzEa() {
            this.zzbaJ = null;
            this.name = null;
            this.zzamJ = null;
            this.zzbai = null;
            this.zzaZo = null;
            this.zzbuu = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzsu
        /* JADX INFO: renamed from: zzI, reason: merged with bridge method [inline-methods] */
        public zzg mergeFrom(zzsm zzsmVar) throws IOException {
            while (true) {
                int iZzIX = zzsmVar.zzIX();
                switch (iZzIX) {
                    case 0:
                        return this;
                    case 8:
                        this.zzbaJ = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case 18:
                        this.name = zzsmVar.readString();
                        break;
                    case 26:
                        this.zzamJ = zzsmVar.readString();
                        break;
                    case 32:
                        this.zzbai = Long.valueOf(zzsmVar.zzJa());
                        break;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        this.zzaZo = Float.valueOf(zzsmVar.readFloat());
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
            Long l = this.zzbaJ;
            if (l != null) {
                iZzz += zzsn.zzd(1, l.longValue());
            }
            String str = this.name;
            if (str != null) {
                iZzz += zzsn.zzo(2, str);
            }
            String str2 = this.zzamJ;
            if (str2 != null) {
                iZzz += zzsn.zzo(3, str2);
            }
            Long l2 = this.zzbai;
            if (l2 != null) {
                iZzz += zzsn.zzd(4, l2.longValue());
            }
            Float f = this.zzaZo;
            return f != null ? iZzz + zzsn.zzc(5, f.floatValue()) : iZzz;
        }
    }
}
