package com.google.android.gms.games.appcontent;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/appcontent/AppContentSectionEntityCreator.smali */
public class AppContentSectionEntityCreator implements Parcelable.Creator<AppContentSectionEntity> {
    static void zza(AppContentSectionEntity appContentSectionEntity, Parcel parcel, int i) {
        int iZzav = zzb.zzav(parcel);
        zzb.zzc(parcel, 1, appContentSectionEntity.getActions(), false);
        zzb.zzc(parcel, CredentialsApi.ACTIVITY_RESULT_ADD_ACCOUNT, appContentSectionEntity.getVersionCode());
        zzb.zzc(parcel, 3, appContentSectionEntity.zzwk(), false);
        zzb.zza(parcel, 4, appContentSectionEntity.zzvQ(), false);
        zzb.zza(parcel, 5, appContentSectionEntity.getExtras(), false);
        zzb.zza(parcel, 6, appContentSectionEntity.zzwc(), false);
        zzb.zza(parcel, 7, appContentSectionEntity.getTitle(), false);
        zzb.zza(parcel, 8, appContentSectionEntity.getType(), false);
        zzb.zza(parcel, 9, appContentSectionEntity.getId(), false);
        zzb.zza(parcel, 10, appContentSectionEntity.zzwl(), false);
        zzb.zzc(parcel, 14, appContentSectionEntity.zzwa(), false);
        zzb.zzI(parcel, iZzav);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzej, reason: merged with bridge method [inline-methods] */
    public AppContentSectionEntity createFromParcel(Parcel parcel) {
        int iZzau = zza.zzau(parcel);
        ArrayList arrayListZzc = null;
        ArrayList arrayListZzc2 = null;
        String strZzp = null;
        Bundle bundleZzr = null;
        String strZzp2 = null;
        String strZzp3 = null;
        String strZzp4 = null;
        String strZzp5 = null;
        String strZzp6 = null;
        ArrayList arrayListZzc3 = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzau) {
            int iZzat = zza.zzat(parcel);
            switch (zza.zzca(iZzat)) {
                case 1:
                    arrayListZzc = zza.zzc(parcel, iZzat, AppContentActionEntity.CREATOR);
                    break;
                case 3:
                    arrayListZzc2 = zza.zzc(parcel, iZzat, AppContentCardEntity.CREATOR);
                    break;
                case 4:
                    strZzp = zza.zzp(parcel, iZzat);
                    break;
                case 5:
                    bundleZzr = zza.zzr(parcel, iZzat);
                    break;
                case 6:
                    strZzp2 = zza.zzp(parcel, iZzat);
                    break;
                case 7:
                    strZzp3 = zza.zzp(parcel, iZzat);
                    break;
                case 8:
                    strZzp4 = zza.zzp(parcel, iZzat);
                    break;
                case 9:
                    strZzp5 = zza.zzp(parcel, iZzat);
                    break;
                case 10:
                    strZzp6 = zza.zzp(parcel, iZzat);
                    break;
                case 14:
                    arrayListZzc3 = zza.zzc(parcel, iZzat, AppContentAnnotationEntity.CREATOR);
                    break;
                case CredentialsApi.ACTIVITY_RESULT_ADD_ACCOUNT /* 1000 */:
                    iZzg = zza.zzg(parcel, iZzat);
                    break;
                default:
                    zza.zzb(parcel, iZzat);
                    break;
            }
        }
        if (parcel.dataPosition() == iZzau) {
            return new AppContentSectionEntity(iZzg, arrayListZzc, arrayListZzc2, strZzp, bundleZzr, strZzp2, strZzp3, strZzp4, strZzp5, strZzp6, arrayListZzc3);
        }
        throw new zza.C0012zza("Overread allowed size end=" + iZzau, parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgl, reason: merged with bridge method [inline-methods] */
    public AppContentSectionEntity[] newArray(int i) {
        return new AppContentSectionEntity[i];
    }
}
