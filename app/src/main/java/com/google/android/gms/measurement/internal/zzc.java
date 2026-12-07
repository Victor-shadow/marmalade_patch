package com.google.android.gms.measurement.internal;

import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.internal.zzpz;
import com.google.android.gms.internal.zzqb;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzc.smali */
class zzc extends zzz {
    zzc(zzw zzwVar) {
        super(zzwVar);
    }

    private Boolean zza(zzpz.zzb zzbVar, zzqb.zzb zzbVar2, long j) {
        String str;
        Object obj;
        if (zzbVar.zzaZz != null) {
            Boolean boolZzac = new zzs(zzbVar.zzaZz).zzac(j);
            if (boolZzac == null) {
                return null;
            }
            if (!boolZzac.booleanValue()) {
                return false;
            }
        }
        HashSet hashSet = new HashSet();
        for (zzpz.zzc zzcVar : zzbVar.zzaZx) {
            if (TextUtils.isEmpty(zzcVar.zzaZE)) {
                zzAo().zzCF().zzj("null or empty param name in filter. event", zzbVar2.name);
                return null;
            }
            hashSet.add(zzcVar.zzaZE);
        }
        ArrayMap arrayMap = new ArrayMap();
        for (zzqb.zzc zzcVar2 : zzbVar2.zzbae) {
            if (hashSet.contains(zzcVar2.name)) {
                if (zzcVar2.zzbai != null) {
                    str = zzcVar2.name;
                    obj = zzcVar2.zzbai;
                } else if (zzcVar2.zzaZo != null) {
                    str = zzcVar2.name;
                    obj = zzcVar2.zzaZo;
                } else {
                    if (zzcVar2.zzamJ == null) {
                        zzAo().zzCF().zze("Unknown value for param. event, param", zzbVar2.name, zzcVar2.name);
                        return null;
                    }
                    str = zzcVar2.name;
                    obj = zzcVar2.zzamJ;
                }
                arrayMap.put(str, obj);
            }
        }
        for (zzpz.zzc zzcVar3 : zzbVar.zzaZx) {
            String str2 = zzcVar3.zzaZE;
            if (TextUtils.isEmpty(str2)) {
                zzAo().zzCF().zzj("Event has empty param name. event", zzbVar2.name);
                return null;
            }
            Object obj2 = arrayMap.get(str2);
            if (obj2 instanceof Long) {
                if (zzcVar3.zzaZC == null) {
                    zzAo().zzCF().zze("No number filter for long param. event, param", zzbVar2.name, str2);
                    return null;
                }
                Boolean boolZzac2 = new zzs(zzcVar3.zzaZC).zzac(((Long) obj2).longValue());
                if (boolZzac2 == null) {
                    return null;
                }
                if (!boolZzac2.booleanValue()) {
                    return false;
                }
            } else if (obj2 instanceof Float) {
                if (zzcVar3.zzaZC == null) {
                    zzAo().zzCF().zze("No number filter for float param. event, param", zzbVar2.name, str2);
                    return null;
                }
                Boolean boolZzi = new zzs(zzcVar3.zzaZC).zzi(((Float) obj2).floatValue());
                if (boolZzi == null) {
                    return null;
                }
                if (!boolZzi.booleanValue()) {
                    return false;
                }
            } else {
                if (!(obj2 instanceof String)) {
                    zzp zzpVarZzAo = zzAo();
                    if (obj2 == null) {
                        zzpVarZzAo.zzCK().zze("Missing param for filter. event, param", zzbVar2.name, str2);
                        return false;
                    }
                    zzpVarZzAo.zzCF().zze("Unknown param type. event, param", zzbVar2.name, str2);
                    return null;
                }
                if (zzcVar3.zzaZB == null) {
                    zzAo().zzCF().zze("No string filter for String param. event, param", zzbVar2.name, str2);
                    return null;
                }
                Boolean boolZzfp = new zzae(zzcVar3.zzaZB).zzfp((String) obj2);
                if (boolZzfp == null) {
                    return null;
                }
                if (!boolZzfp.booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    private Boolean zza(zzpz.zze zzeVar, zzqb.zzg zzgVar) {
        zzp.zza zzaVarZzCF;
        String str;
        zzp.zza zzaVarZzCF2;
        String str2;
        String str3;
        String str4;
        zzpz.zzc zzcVar = zzeVar.zzaZM;
        if (zzcVar == null) {
            zzaVarZzCF = zzAo().zzCF();
            str = "Missing property filter. property";
        } else if (zzgVar.zzbai != null) {
            if (zzcVar.zzaZC != null) {
                return new zzs(zzcVar.zzaZC).zzac(zzgVar.zzbai.longValue());
            }
            zzaVarZzCF = zzAo().zzCF();
            str = "No number filter for long property. property";
        } else if (zzgVar.zzaZo != null) {
            if (zzcVar.zzaZC != null) {
                return new zzs(zzcVar.zzaZC).zzi(zzgVar.zzaZo.floatValue());
            }
            zzaVarZzCF = zzAo().zzCF();
            str = "No number filter for float property. property";
        } else {
            if (zzgVar.zzamJ != null) {
                if (zzcVar.zzaZB != null) {
                    return new zzae(zzcVar.zzaZB).zzfp(zzgVar.zzamJ);
                }
                if (zzcVar.zzaZC == null) {
                    zzAo().zzCF().zzj("No string or number filter defined. property", zzgVar.name);
                } else {
                    zzs zzsVar = new zzs(zzcVar.zzaZC);
                    if (zzcVar.zzaZC.zzaZG.booleanValue()) {
                        if (zzeR(zzgVar.zzamJ)) {
                            try {
                                float f = Float.parseFloat(zzgVar.zzamJ);
                                if (!Float.isInfinite(f)) {
                                    return zzsVar.zzi(f);
                                }
                                zzAo().zzCF().zze("User property value exceeded Float value range. property, value", zzgVar.name, zzgVar.zzamJ);
                            } catch (NumberFormatException e) {
                                zzAo().zzCF().zze("User property value exceeded Float value range. property, value", zzgVar.name, zzgVar.zzamJ);
                            }
                        } else {
                            zzaVarZzCF2 = zzAo().zzCF();
                            str2 = zzgVar.name;
                            str3 = zzgVar.zzamJ;
                            str4 = "Invalid user property value for Float number filter. property, value";
                        }
                    } else if (zzeQ(zzgVar.zzamJ)) {
                        try {
                            return zzsVar.zzac(Long.parseLong(zzgVar.zzamJ));
                        } catch (NumberFormatException e2) {
                            zzaVarZzCF2 = zzAo().zzCF();
                            str2 = zzgVar.name;
                            str3 = zzgVar.zzamJ;
                            str4 = "User property value exceeded Long value range. property, value";
                        }
                    } else {
                        zzaVarZzCF2 = zzAo().zzCF();
                        str2 = zzgVar.name;
                        str3 = zzgVar.zzamJ;
                        str4 = "Invalid user property value for Long number filter. property, value";
                    }
                    zzaVarZzCF2.zze(str4, str2, str3);
                }
                return null;
            }
            zzaVarZzCF = zzAo().zzCF();
            str = "User property has no value, property";
        }
        zzaVarZzCF.zzj(str, zzgVar.name);
        return null;
    }

    void zza(String str, zzpz.zza[] zzaVarArr) {
        zzCj().zzb(str, zzaVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    zzqb.zza[] zza(String str, zzqb.zzb[] zzbVarArr, zzqb.zzg[] zzgVarArr) {
        Boolean bool;
        Boolean bool2;
        String str2;
        ArrayMap arrayMap;
        Boolean bool3;
        ArrayMap arrayMap2;
        String str3;
        zzi zziVarZzCB;
        Boolean bool4;
        String str4;
        zzc zzcVar = this;
        String str5 = str;
        zzqb.zzb[] zzbVarArr2 = zzbVarArr;
        com.google.android.gms.common.internal.zzx.zzcM(str);
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        ArrayMap arrayMap5 = new ArrayMap();
        String str6 = "Skipping failed audience ID";
        Boolean bool5 = true;
        Boolean bool6 = false;
        if (zzbVarArr2 != null) {
            ArrayMap arrayMap6 = new ArrayMap();
            int length = zzbVarArr2.length;
            String str7 = "Filter definition";
            int i = 0;
            while (i < length) {
                zzqb.zzb zzbVar = zzbVarArr2[i];
                int i2 = length;
                zzi zziVarZzI = zzCj().zzI(str5, zzbVar.name);
                if (zziVarZzI == null) {
                    zzAo().zzCF().zzj("Event aggregate wasn't created during raw event logging. event", zzbVar.name);
                    arrayMap2 = arrayMap6;
                    str3 = str6;
                    zziVarZzCB = new zzi(str, zzbVar.name, 1L, 1L, zzbVar.zzbaf.longValue());
                } else {
                    arrayMap2 = arrayMap6;
                    str3 = str6;
                    zziVarZzCB = zziVarZzI.zzCB();
                }
                zzCj().zza(zziVarZzCB);
                long j = zziVarZzCB.zzaVP;
                ArrayMap arrayMap7 = arrayMap2;
                Map<Integer, List<zzpz.zzb>> mapZzL = (Map) arrayMap7.get(zzbVar.name);
                if (mapZzL == null) {
                    mapZzL = zzCj().zzL(str5, zzbVar.name);
                    if (mapZzL == null) {
                        mapZzL = new ArrayMap<>();
                    }
                    arrayMap7.put(zzbVar.name, mapZzL);
                }
                zzAo().zzCK().zze("Found audiences. event, audience count", zzbVar.name, Integer.valueOf(mapZzL.size()));
                Iterator<Integer> it = mapZzL.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    if (hashSet.contains(Integer.valueOf(iIntValue))) {
                        zzAo().zzCK().zzj(str3, Integer.valueOf(iIntValue));
                    } else {
                        zzqb.zza zzaVar = (zzqb.zza) arrayMap3.get(Integer.valueOf(iIntValue));
                        if (zzaVar == null) {
                            zzaVar = new zzqb.zza();
                            arrayMap3.put(Integer.valueOf(iIntValue), zzaVar);
                            bool4 = bool6;
                            zzaVar.zzbac = bool4;
                        } else {
                            bool4 = bool6;
                        }
                        ArrayMap arrayMap8 = arrayMap7;
                        List<zzpz.zzb> list = mapZzL.get(Integer.valueOf(iIntValue));
                        Map<Integer, List<zzpz.zzb>> map = mapZzL;
                        BitSet bitSet = (BitSet) arrayMap4.get(Integer.valueOf(iIntValue));
                        Iterator<Integer> it2 = it;
                        BitSet bitSet2 = (BitSet) arrayMap5.get(Integer.valueOf(iIntValue));
                        if (bitSet == null) {
                            BitSet bitSet3 = new BitSet();
                            arrayMap4.put(Integer.valueOf(iIntValue), bitSet3);
                            bitSet2 = new BitSet();
                            arrayMap5.put(Integer.valueOf(iIntValue), bitSet2);
                            bitSet = bitSet3;
                        }
                        ArrayMap arrayMap9 = arrayMap5;
                        if (zzaVar.zzbab != null || zzaVar.zzbac.booleanValue()) {
                            bool6 = bool4;
                        } else {
                            zzqb.zzf zzfVarZzC = zzCj().zzC(str5, iIntValue);
                            if (zzfVarZzC == null) {
                                zzaVar.zzbac = bool5;
                                bool6 = bool4;
                            } else {
                                zzaVar.zzbab = zzfVarZzC;
                                int i3 = 0;
                                while (i3 < zzfVarZzC.zzbaH.length * 64) {
                                    if (zzaj.zza(zzfVarZzC.zzbaH, i3)) {
                                        zzAo().zzCK().zze("Event filter already evaluated true. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i3));
                                        bitSet.set(i3);
                                        bitSet2.set(i3);
                                    }
                                    i3++;
                                    zzfVarZzC = zzfVarZzC;
                                    arrayMap4 = arrayMap4;
                                    bool4 = bool4;
                                }
                                bool6 = bool4;
                            }
                        }
                        ArrayMap arrayMap10 = arrayMap4;
                        for (Iterator<zzpz.zzb> it3 = list.iterator(); it3.hasNext(); it3 = it3) {
                            zzpz.zzb next = it3.next();
                            if (zzAo().zzQ(2)) {
                                zzAo().zzCK().zzd("Evaluating filter. audience, filter, event", Integer.valueOf(iIntValue), next.zzaZv, next.zzaZw);
                                str4 = str7;
                                zzAo().zzCK().zzj(str4, next);
                            } else {
                                str4 = str7;
                            }
                            if (next.zzaZv.intValue() > 256) {
                                zzAo().zzCF().zzj("Invalid event filter ID > 256. id", next.zzaZv);
                            } else if (!bitSet2.get(next.zzaZv.intValue())) {
                                Boolean boolZza = zza(next, zzbVar, j);
                                zzAo().zzCK().zzj("Event filter result", boolZza);
                                if (boolZza == null) {
                                    hashSet.add(Integer.valueOf(iIntValue));
                                } else {
                                    bitSet2.set(next.zzaZv.intValue());
                                    if (boolZza.booleanValue()) {
                                        bitSet.set(next.zzaZv.intValue());
                                    }
                                }
                            }
                            str7 = str4;
                        }
                        mapZzL = map;
                        it = it2;
                        arrayMap5 = arrayMap9;
                        bool5 = bool5;
                        arrayMap4 = arrayMap10;
                        arrayMap7 = arrayMap8;
                    }
                }
                ArrayMap arrayMap11 = arrayMap7;
                Boolean bool7 = bool5;
                i++;
                zzbVarArr2 = zzbVarArr;
                str6 = str3;
                zzcVar = this;
                str7 = str7;
                length = i2;
                arrayMap5 = arrayMap5;
                bool5 = bool7;
                arrayMap6 = arrayMap11;
                bool6 = bool6;
            }
            bool = bool6;
            bool2 = bool5;
            arrayMap = arrayMap4;
            str2 = str7;
        } else {
            bool = bool6;
            bool2 = bool5;
            str2 = "Filter definition";
            arrayMap = arrayMap4;
        }
        zzc zzcVar2 = zzcVar;
        String str8 = str6;
        zzqb.zzg[] zzgVarArr2 = zzgVarArr;
        ArrayMap arrayMap12 = arrayMap5;
        if (zzgVarArr2 != null) {
            ArrayMap arrayMap13 = new ArrayMap();
            int length2 = zzgVarArr2.length;
            int i4 = 0;
            while (i4 < length2) {
                zzqb.zzg zzgVar = zzgVarArr2[i4];
                Map<Integer, List<zzpz.zze>> mapZzM = (Map) arrayMap13.get(zzgVar.name);
                if (mapZzM == null) {
                    mapZzM = zzCj().zzM(str5, zzgVar.name);
                    if (mapZzM == null) {
                        mapZzM = new ArrayMap<>();
                    }
                    arrayMap13.put(zzgVar.name, mapZzM);
                }
                zzAo().zzCK().zze("Found audiences. property, audience count", zzgVar.name, Integer.valueOf(mapZzM.size()));
                Iterator<Integer> it4 = mapZzM.keySet().iterator();
                while (it4.hasNext()) {
                    int iIntValue2 = it4.next().intValue();
                    if (hashSet.contains(Integer.valueOf(iIntValue2))) {
                        zzAo().zzCK().zzj(str8, Integer.valueOf(iIntValue2));
                    } else {
                        zzqb.zza zzaVar2 = (zzqb.zza) arrayMap3.get(Integer.valueOf(iIntValue2));
                        if (zzaVar2 == null) {
                            zzaVar2 = new zzqb.zza();
                            arrayMap3.put(Integer.valueOf(iIntValue2), zzaVar2);
                            bool3 = bool;
                            zzaVar2.zzbac = bool3;
                        } else {
                            bool3 = bool;
                        }
                        String str9 = str8;
                        List<zzpz.zze> list2 = mapZzM.get(Integer.valueOf(iIntValue2));
                        Iterator<Integer> it5 = it4;
                        ArrayMap arrayMap14 = arrayMap13;
                        ArrayMap arrayMap15 = arrayMap;
                        BitSet bitSet4 = (BitSet) arrayMap15.get(Integer.valueOf(iIntValue2));
                        int i5 = length2;
                        BitSet bitSet5 = (BitSet) arrayMap12.get(Integer.valueOf(iIntValue2));
                        if (bitSet4 == null) {
                            BitSet bitSet6 = new BitSet();
                            arrayMap15.put(Integer.valueOf(iIntValue2), bitSet6);
                            bitSet5 = new BitSet();
                            arrayMap12.put(Integer.valueOf(iIntValue2), bitSet5);
                            bitSet4 = bitSet6;
                        }
                        Map<Integer, List<zzpz.zze>> map2 = mapZzM;
                        if (zzaVar2.zzbab != null || zzaVar2.zzbac.booleanValue()) {
                            bool = bool3;
                        } else {
                            zzqb.zzf zzfVarZzC2 = zzCj().zzC(str5, iIntValue2);
                            bool = bool3;
                            Boolean bool8 = bool2;
                            if (zzfVarZzC2 == null) {
                                zzaVar2.zzbac = bool8;
                            } else {
                                zzaVar2.zzbab = zzfVarZzC2;
                                for (int i6 = 0; i6 < zzfVarZzC2.zzbaH.length * 64; i6++) {
                                    if (zzaj.zza(zzfVarZzC2.zzbaH, i6)) {
                                        bitSet4.set(i6);
                                        bitSet5.set(i6);
                                    }
                                }
                            }
                        }
                        Iterator<zzpz.zze> it6 = list2.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                arrayMap12 = arrayMap12;
                                break;
                            }
                            zzpz.zze next2 = it6.next();
                            if (zzAo().zzQ(2)) {
                                zzAo().zzCK().zzd("Evaluating filter. audience, filter, property", Integer.valueOf(iIntValue2), next2.zzaZv, next2.zzaZL);
                                zzAo().zzCK().zzj(str2, next2);
                            }
                            if (next2.zzaZv != null && next2.zzaZv.intValue() <= 256) {
                                if (bitSet5.get(next2.zzaZv.intValue())) {
                                    zzAo().zzCK().zze("Property filter already evaluated true. audience ID, filter ID", Integer.valueOf(iIntValue2), next2.zzaZv);
                                } else {
                                    Boolean boolZza2 = zzcVar2.zza(next2, zzgVar);
                                    zzAo().zzCK().zzj("Property filter result", boolZza2);
                                    if (boolZza2 == null) {
                                        hashSet.add(Integer.valueOf(iIntValue2));
                                    } else {
                                        bitSet5.set(next2.zzaZv.intValue());
                                        if (boolZza2.booleanValue()) {
                                            bitSet4.set(next2.zzaZv.intValue());
                                        }
                                    }
                                }
                                it6 = it6;
                                arrayMap12 = arrayMap12;
                            }
                            zzAo().zzCF().zzj("Invalid property filter ID. id", String.valueOf(next2.zzaZv));
                            hashSet.add(Integer.valueOf(iIntValue2));
                            break;
                        }
                        str5 = str;
                        it4 = it5;
                        arrayMap = arrayMap15;
                        str8 = str9;
                        arrayMap13 = arrayMap14;
                        length2 = i5;
                        mapZzM = map2;
                        arrayMap12 = arrayMap12;
                    }
                }
                i4++;
                str5 = str;
                zzgVarArr2 = zzgVarArr;
                arrayMap13 = arrayMap13;
                arrayMap12 = arrayMap12;
            }
        }
        ArrayMap arrayMap16 = arrayMap12;
        ArrayMap arrayMap17 = arrayMap;
        zzqb.zza[] zzaVarArr = new zzqb.zza[arrayMap17.size()];
        Iterator it7 = arrayMap17.keySet().iterator();
        int i7 = 0;
        while (it7.hasNext()) {
            int iIntValue3 = ((Integer) it7.next()).intValue();
            if (!hashSet.contains(Integer.valueOf(iIntValue3))) {
                zzqb.zza zzaVar3 = (zzqb.zza) arrayMap3.get(Integer.valueOf(iIntValue3));
                if (zzaVar3 == null) {
                    zzaVar3 = new zzqb.zza();
                }
                int i8 = i7 + 1;
                zzaVarArr[i7] = zzaVar3;
                zzaVar3.zzaZr = Integer.valueOf(iIntValue3);
                zzaVar3.zzbaa = new zzqb.zzf();
                zzaVar3.zzbaa.zzbaH = zzaj.zza((BitSet) arrayMap17.get(Integer.valueOf(iIntValue3)));
                zzaVar3.zzbaa.zzbaG = zzaj.zza((BitSet) arrayMap16.get(Integer.valueOf(iIntValue3)));
                zzCj().zza(str, iIntValue3, zzaVar3.zzbaa);
                i7 = i8;
            }
        }
        return (zzqb.zza[]) Arrays.copyOf(zzaVarArr, i7);
    }

    boolean zzeQ(String str) {
        return Pattern.matches("[+-]?[0-9]+", str);
    }

    boolean zzeR(String str) {
        return Pattern.matches("[+-]?(([0-9]+\\.?)|([0-9]*\\.[0-9]+))", str);
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    protected void zziJ() {
    }
}
