package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/UserAttributeParcel.smali */
public class UserAttributeParcel implements SafeParcelable {
    public static final zzah CREATOR = new zzah();
    public final String name;
    public final int versionCode;
    public final String zzaVW;
    public final long zzaZm;
    public final Long zzaZn;
    public final Float zzaZo;
    public final String zzamJ;

    UserAttributeParcel(int i, String str, long j, Long l, Float f, String str2, String str3) {
        this.versionCode = i;
        this.name = str;
        this.zzaZm = j;
        this.zzaZn = l;
        this.zzaZo = f;
        this.zzamJ = str2;
        this.zzaVW = str3;
    }

    UserAttributeParcel(zzai zzaiVar) {
        this(zzaiVar.mName, zzaiVar.zzaZp, zzaiVar.zzNc, zzaiVar.zzaUa);
    }

    UserAttributeParcel(String str, long j, Object obj, String str2) {
        com.google.android.gms.common.internal.zzx.zzcM(str);
        this.versionCode = 1;
        this.name = str;
        this.zzaZm = j;
        this.zzaVW = str2;
        String str3 = null;
        if (obj != null) {
            if (obj instanceof Long) {
                this.zzaZn = (Long) obj;
            } else if (obj instanceof Float) {
                this.zzaZn = null;
                this.zzaZo = (Float) obj;
            } else {
                if (!(obj instanceof String)) {
                    throw new IllegalArgumentException("User attribute given of un-supported type");
                }
                this.zzaZn = null;
                this.zzaZo = null;
                str3 = (String) obj;
            }
            this.zzamJ = str3;
        }
        this.zzaZn = null;
        this.zzaZo = null;
        this.zzamJ = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object getValue() {
        Long l = this.zzaZn;
        if (l != null) {
            return l;
        }
        Float f = this.zzaZo;
        if (f != null) {
            return f;
        }
        String str = this.zzamJ;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzah.zza(this, parcel, i);
    }
}
