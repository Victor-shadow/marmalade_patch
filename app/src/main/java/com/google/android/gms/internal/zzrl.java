package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.signin.internal.zzg;
import com.google.android.gms.signin.internal.zzh;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzrl.smali */
public final class zzrl {
    public static final Api<zzro> API;
    public static final Api.zzc<zzh> zzUI;
    public static final Api.zza<zzh, zzro> zzUJ;
    public static final Scope zzWW;
    public static final Scope zzWX;
    public static final Api<zza> zzaoG;
    public static final Api.zzc<zzh> zzavN;
    static final Api.zza<zzh, zza> zzbgS;
    public static final zzrm zzbgT;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzrl$zza.smali */
    public static class zza implements Api.ApiOptions.HasOptions {
        private final Bundle zzbgU;

        public Bundle zzFF() {
            return this.zzbgU;
        }
    }

    static {
        Api.zzc<zzh> zzcVar = new Api.zzc<>();
        zzUI = zzcVar;
        Api.zzc<zzh> zzcVar2 = new Api.zzc<>();
        zzavN = zzcVar2;
        Api.zza<zzh, zzro> zzaVar = new Api.zza<zzh, zzro>() { // from class: com.google.android.gms.internal.zzrl.1
            @Override // com.google.android.gms.common.api.Api.zza
            public zzh zza(Context context, Looper looper, zzf zzfVar, zzro zzroVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
                if (zzroVar == null) {
                    zzroVar = zzro.zzbgV;
                }
                return new zzh(context, looper, true, zzfVar, zzroVar, connectionCallbacks, onConnectionFailedListener);
            }
        };
        zzUJ = zzaVar;
        Api.zza<zzh, zza> zzaVar2 = new Api.zza<zzh, zza>() { // from class: com.google.android.gms.internal.zzrl.2
            @Override // com.google.android.gms.common.api.Api.zza
            public zzh zza(Context context, Looper looper, zzf zzfVar, zza zzaVar3, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
                return new zzh(context, looper, false, zzfVar, zzaVar3.zzFF(), connectionCallbacks, onConnectionFailedListener);
            }
        };
        zzbgS = zzaVar2;
        zzWW = new Scope(Scopes.PROFILE);
        zzWX = new Scope("email");
        API = new Api<>("SignIn.API", zzaVar, zzcVar);
        zzaoG = new Api<>("SignIn.INTERNAL_API", zzaVar2, zzcVar2);
        zzbgT = new zzg();
    }
}
