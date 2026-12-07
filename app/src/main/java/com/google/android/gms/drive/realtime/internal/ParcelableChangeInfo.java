package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.realtime.internal.event.ParcelableEvent;
import java.util.List;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/realtime/internal/ParcelableChangeInfo.smali */
public class ParcelableChangeInfo implements SafeParcelable {
    public static final Parcelable.Creator<ParcelableChangeInfo> CREATOR = new zzp();
    final int mVersionCode;
    final long zzaez;
    final List<ParcelableEvent> zzpH;

    ParcelableChangeInfo(int i, long j, List<ParcelableEvent> list) {
        this.mVersionCode = i;
        this.zzaez = j;
        this.zzpH = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
