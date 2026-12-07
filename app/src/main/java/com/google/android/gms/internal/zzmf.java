package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzf;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzmf.smali */
public final class zzmf {
    public static final Api<Api.ApiOptions.NoOptions> API;
    public static final Api.zzc<zzmj> zzUI;
    private static final Api.zza<zzmj, Api.ApiOptions.NoOptions> zzUJ;
    public static final zzmg zzamA;

    static {
        Api.zzc<zzmj> zzcVar = new Api.zzc<>();
        zzUI = zzcVar;
        Api.zza<zzmj, Api.ApiOptions.NoOptions> zzaVar = new Api.zza<zzmj, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzmf.1
            @Override // com.google.android.gms.common.api.Api.zza
            /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
            public zzmj zza(Context context, Looper looper, zzf zzfVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
                return new zzmj(context, looper, zzfVar, connectionCallbacks, onConnectionFailedListener);
            }
        };
        zzUJ = zzaVar;
        API = new Api<>("Common.API", zzaVar, zzcVar);
        zzamA = new zzmh();
    }
}
