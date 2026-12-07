package com.google.android.gms.drive;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.drive.internal.zzaa;
import com.google.android.gms.drive.internal.zzac;
import com.google.android.gms.drive.internal.zzs;
import com.google.android.gms.drive.internal.zzu;
import com.google.android.gms.drive.internal.zzx;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/Drive.smali */
public final class Drive {
    public static final Api<Api.ApiOptions.NoOptions> API;
    public static final DriveApi DriveApi;
    public static final DrivePreferencesApi DrivePreferencesApi;
    public static final Scope SCOPE_APPFOLDER;
    public static final Scope SCOPE_FILE;
    public static final Api.zzc<zzu> zzUI;
    public static final Scope zzaoE;
    public static final Scope zzaoF;
    public static final Api<zzb> zzaoG;
    public static final zzd zzaoH;
    public static final zzf zzaoI;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/Drive$zza.smali */
    public static abstract class zza<O extends Api.ApiOptions> extends Api.zza<zzu, O> {
        protected abstract Bundle zza(O o);

        @Override // com.google.android.gms.common.api.Api.zza
        public zzu zza(Context context, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, O o, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzu(context, looper, zzfVar, connectionCallbacks, onConnectionFailedListener, zza(o));
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/drive/Drive$zzb.smali */
    public static class zzb implements Api.ApiOptions.Optional {
        private final Bundle zzUH;

        public Bundle zzsw() {
            return this.zzUH;
        }
    }

    static {
        Api.zzc<zzu> zzcVar = new Api.zzc<>();
        zzUI = zzcVar;
        SCOPE_FILE = new Scope(Scopes.DRIVE_FILE);
        SCOPE_APPFOLDER = new Scope(Scopes.DRIVE_APPFOLDER);
        zzaoE = new Scope("https://www.googleapis.com/auth/drive");
        zzaoF = new Scope("https://www.googleapis.com/auth/drive.apps");
        API = new Api<>("Drive.API", new zza<Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.drive.Drive.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.drive.Drive.zza
            public Bundle zza(Api.ApiOptions.NoOptions noOptions) {
                return new Bundle();
            }
        }, zzcVar);
        zzaoG = new Api<>("Drive.INTERNAL_API", new zza<zzb>() { // from class: com.google.android.gms.drive.Drive.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.drive.Drive.zza
            public Bundle zza(zzb zzbVar) {
                return zzbVar == null ? new Bundle() : zzbVar.zzsw();
            }
        }, zzcVar);
        DriveApi = new zzs();
        zzaoH = new zzx();
        zzaoI = new zzac();
        DrivePreferencesApi = new zzaa();
    }

    private Drive() {
    }
}
