package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.common.server.converter.ConverterWrapper;
import com.google.android.gms.internal.zzmo;
import com.google.android.gms.internal.zznb;
import com.google.android.gms.internal.zznc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/server/response/FastJsonResponse.smali */
public abstract class FastJsonResponse {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/server/response/FastJsonResponse$Field.smali */
    public static class Field<I, O> implements SafeParcelable {
        public static final com.google.android.gms.common.server.response.zza CREATOR = new com.google.android.gms.common.server.response.zza();
        private final int mVersionCode;
        protected final int zzamL;
        protected final boolean zzamM;
        protected final int zzamN;
        protected final boolean zzamO;
        protected final String zzamP;
        protected final int zzamQ;
        protected final Class<? extends FastJsonResponse> zzamR;
        protected final String zzamS;
        private FieldMappingDictionary zzamT;
        private zza<I, O> zzamU;

        Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, ConverterWrapper converterWrapper) {
            this.mVersionCode = i;
            this.zzamL = i2;
            this.zzamM = z;
            this.zzamN = i3;
            this.zzamO = z2;
            this.zzamP = str;
            this.zzamQ = i4;
            zza<I, O> zzaVar = null;
            if (str2 == null) {
                this.zzamR = null;
                this.zzamS = null;
            } else {
                this.zzamR = SafeParcelResponse.class;
                this.zzamS = str2;
            }
            this.zzamU = converterWrapper != null ? (zza<I, O>) converterWrapper.zzrh() : zzaVar;
        }

        protected Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, zza<I, O> zzaVar) {
            this.mVersionCode = 1;
            this.zzamL = i;
            this.zzamM = z;
            this.zzamN = i2;
            this.zzamO = z2;
            this.zzamP = str;
            this.zzamQ = i3;
            this.zzamR = cls;
            this.zzamS = cls == null ? null : cls.getCanonicalName();
            this.zzamU = zzaVar;
        }

        public static Field zza(String str, int i, zza<?, ?> zzaVar, boolean z) {
            return new Field(zzaVar.zzrj(), z, zzaVar.zzrk(), false, str, i, null, zzaVar);
        }

        public static <T extends FastJsonResponse> Field<T, T> zza(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> zzb(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        public static Field<Integer, Integer> zzi(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        public static Field<Double, Double> zzj(String str, int i) {
            return new Field<>(4, false, 4, false, str, i, null, null);
        }

        public static Field<Boolean, Boolean> zzk(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        public static Field<String, String> zzl(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        public static Field<ArrayList<String>, ArrayList<String>> zzm(String str, int i) {
            return new Field<>(7, true, 7, true, str, i, null, null);
        }

        public I convertBack(O o) {
            return this.zzamU.convertBack(o);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getVersionCode() {
            return this.mVersionCode;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Field\n");
            sb.append("            versionCode=").append(this.mVersionCode).append('\n');
            sb.append("                 typeIn=").append(this.zzamL).append('\n');
            sb.append("            typeInArray=").append(this.zzamM).append('\n');
            sb.append("                typeOut=").append(this.zzamN).append('\n');
            sb.append("           typeOutArray=").append(this.zzamO).append('\n');
            sb.append("        outputFieldName=").append(this.zzamP).append('\n');
            sb.append("      safeParcelFieldId=").append(this.zzamQ).append('\n');
            sb.append("       concreteTypeName=").append(zzru()).append('\n');
            if (zzrt() != null) {
                sb.append("     concreteType.class=").append(zzrt().getCanonicalName()).append('\n');
            }
            StringBuilder sbAppend = sb.append("          converterName=");
            zza<I, O> zzaVar = this.zzamU;
            sbAppend.append(zzaVar == null ? "null" : zzaVar.getClass().getCanonicalName()).append('\n');
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            com.google.android.gms.common.server.response.zza.zza(this, parcel, i);
        }

        public void zza(FieldMappingDictionary fieldMappingDictionary) {
            this.zzamT = fieldMappingDictionary;
        }

        public int zzrj() {
            return this.zzamL;
        }

        public int zzrk() {
            return this.zzamN;
        }

        public Field<I, O> zzro() {
            return new Field<>(this.mVersionCode, this.zzamL, this.zzamM, this.zzamN, this.zzamO, this.zzamP, this.zzamQ, this.zzamS, zzrw());
        }

        public boolean zzrp() {
            return this.zzamM;
        }

        public boolean zzrq() {
            return this.zzamO;
        }

        public String zzrr() {
            return this.zzamP;
        }

        public int zzrs() {
            return this.zzamQ;
        }

        public Class<? extends FastJsonResponse> zzrt() {
            return this.zzamR;
        }

        String zzru() {
            String str = this.zzamS;
            if (str == null) {
                return null;
            }
            return str;
        }

        public boolean zzrv() {
            return this.zzamU != null;
        }

        ConverterWrapper zzrw() {
            zza<I, O> zzaVar = this.zzamU;
            if (zzaVar == null) {
                return null;
            }
            return ConverterWrapper.zza(zzaVar);
        }

        public Map<String, Field<?, ?>> zzrx() {
            zzx.zzz(this.zzamS);
            zzx.zzz(this.zzamT);
            return this.zzamT.zzcR(this.zzamS);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/server/response/FastJsonResponse$zza.smali */
    public interface zza<I, O> {
        I convertBack(O o);

        int zzrj();

        int zzrk();
    }

    private void zza(StringBuilder sb, Field field, Object obj) {
        String string;
        if (field.zzrj() == 11) {
            string = field.zzrt().cast(obj).toString();
        } else if (field.zzrj() != 7) {
            sb.append(obj);
            return;
        } else {
            string = "\"";
            sb.append("\"");
            sb.append(zznb.zzcU((String) obj));
        }
        sb.append(string);
    }

    private void zza(StringBuilder sb, Field field, ArrayList<Object> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(",");
            }
            Object obj = arrayList.get(i);
            if (obj != null) {
                zza(sb, field, obj);
            }
        }
        sb.append("]");
    }

    public String toString() {
        StringBuilder sbAppend;
        String strZzj;
        Map<String, Field<?, ?>> mapZzrl = zzrl();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapZzrl.keySet()) {
            Field<?, ?> field = mapZzrl.get(str);
            if (zza(field)) {
                Object objZza = zza(field, zzb(field));
                sb.append(sb.length() == 0 ? "{" : ",");
                sb.append("\"").append(str).append("\":");
                if (objZza == null) {
                    sb.append("null");
                } else {
                    switch (field.zzrk()) {
                        case 8:
                            sbAppend = sb.append("\"");
                            strZzj = zzmo.zzj((byte[]) objZza);
                            break;
                        case 9:
                            sbAppend = sb.append("\"");
                            strZzj = zzmo.zzk((byte[]) objZza);
                            break;
                        case 10:
                            zznc.zza(sb, (HashMap) objZza);
                            continue;
                        default:
                            if (field.zzrp()) {
                                zza(sb, (Field) field, (ArrayList<Object>) objZza);
                            } else {
                                zza(sb, field, objZza);
                                continue;
                            }
                            break;
                    }
                    sbAppend.append(strZzj).append("\"");
                }
            }
        }
        sb.append(sb.length() > 0 ? "}" : "{}");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <O, I> I zza(Field<I, O> field, Object obj) {
        return ((Field) field).zzamU != null ? field.convertBack(obj) : obj;
    }

    protected boolean zza(Field field) {
        if (field.zzrk() != 11) {
            return zzcO(field.zzrr());
        }
        boolean zZzrq = field.zzrq();
        String strZzrr = field.zzrr();
        return zZzrq ? zzcQ(strZzrr) : zzcP(strZzrr);
    }

    protected Object zzb(Field field) {
        String strZzrr = field.zzrr();
        if (field.zzrt() == null) {
            return zzcN(field.zzrr());
        }
        zzx.zza(zzcN(field.zzrr()) == null, "Concrete field shouldn't be value object: %s", field.zzrr());
        HashMap<String, Object> mapZzrn = field.zzrq() ? zzrn() : zzrm();
        if (mapZzrn != null) {
            return mapZzrn.get(strZzrr);
        }
        try {
            return getClass().getMethod("get" + Character.toUpperCase(strZzrr.charAt(0)) + strZzrr.substring(1), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract Object zzcN(String str);

    protected abstract boolean zzcO(String str);

    protected boolean zzcP(String str) {
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected boolean zzcQ(String str) {
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    }

    public abstract Map<String, Field<?, ?>> zzrl();

    public HashMap<String, Object> zzrm() {
        return null;
    }

    public HashMap<String, Object> zzrn() {
        return null;
    }
}
