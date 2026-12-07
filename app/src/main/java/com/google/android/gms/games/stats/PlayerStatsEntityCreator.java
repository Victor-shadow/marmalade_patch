package com.google.android.gms.games.stats;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/stats/PlayerStatsEntityCreator.smali */
public class PlayerStatsEntityCreator implements Parcelable.Creator<PlayerStatsEntity> {
    static void zza(PlayerStatsEntity playerStatsEntity, Parcel parcel, int i) {
        int iZzav = zzb.zzav(parcel);
        zzb.zza(parcel, 1, playerStatsEntity.getAverageSessionLength());
        zzb.zzc(parcel, CredentialsApi.ACTIVITY_RESULT_ADD_ACCOUNT, playerStatsEntity.getVersionCode());
        zzb.zza(parcel, 2, playerStatsEntity.getChurnProbability());
        zzb.zzc(parcel, 3, playerStatsEntity.getDaysSinceLastPlayed());
        zzb.zzc(parcel, 4, playerStatsEntity.getNumberOfPurchases());
        zzb.zzc(parcel, 5, playerStatsEntity.getNumberOfSessions());
        zzb.zza(parcel, 6, playerStatsEntity.getSessionPercentile());
        zzb.zza(parcel, 7, playerStatsEntity.getSpendPercentile());
        zzb.zza(parcel, 8, playerStatsEntity.zzxV(), false);
        zzb.zza(parcel, 9, playerStatsEntity.getSpendProbability());
        zzb.zzI(parcel, iZzav);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzeE, reason: merged with bridge method [inline-methods] */
    public PlayerStatsEntity createFromParcel(Parcel parcel) {
        int iZzau = zza.zzau(parcel);
        Bundle bundleZzr = null;
        int iZzg = 0;
        float fZzl = 0.0f;
        float fZzl2 = 0.0f;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
        float fZzl3 = 0.0f;
        float fZzl4 = 0.0f;
        float fZzl5 = 0.0f;
        while (parcel.dataPosition() < iZzau) {
            int iZzat = zza.zzat(parcel);
            switch (zza.zzca(iZzat)) {
                case 1:
                    fZzl = zza.zzl(parcel, iZzat);
                    break;
                case 2:
                    fZzl2 = zza.zzl(parcel, iZzat);
                    break;
                case 3:
                    iZzg2 = zza.zzg(parcel, iZzat);
                    break;
                case 4:
                    iZzg3 = zza.zzg(parcel, iZzat);
                    break;
                case 5:
                    iZzg4 = zza.zzg(parcel, iZzat);
                    break;
                case 6:
                    fZzl3 = zza.zzl(parcel, iZzat);
                    break;
                case 7:
                    fZzl4 = zza.zzl(parcel, iZzat);
                    break;
                case 8:
                    bundleZzr = zza.zzr(parcel, iZzat);
                    break;
                case 9:
                    fZzl5 = zza.zzl(parcel, iZzat);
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
            return new PlayerStatsEntity(iZzg, fZzl, fZzl2, iZzg2, iZzg3, iZzg4, fZzl3, fZzl4, bundleZzr, fZzl5);
        }
        throw new zza.C0012zza("Overread allowed size end=" + iZzau, parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgW, reason: merged with bridge method [inline-methods] */
    public PlayerStatsEntity[] newArray(int i) {
        return new PlayerStatsEntity[i];
    }
}
