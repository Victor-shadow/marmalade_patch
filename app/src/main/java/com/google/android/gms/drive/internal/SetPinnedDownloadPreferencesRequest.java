package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/internal/SetPinnedDownloadPreferencesRequest.smali */
public class SetPinnedDownloadPreferencesRequest implements SafeParcelable {
    public static final Parcelable.Creator<SetPinnedDownloadPreferencesRequest> CREATOR = new zzbs();
    final int mVersionCode;
    final ParcelableTransferPreferences zzasu;

    SetPinnedDownloadPreferencesRequest(int i, ParcelableTransferPreferences parcelableTransferPreferences) {
        this.mVersionCode = i;
        this.zzasu = parcelableTransferPreferences;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbs.zza(this, parcel, i);
    }
}
