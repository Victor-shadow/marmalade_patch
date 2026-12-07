package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.R;
import com.google.android.gms.auth.api.credentials.IdentityProviders;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/auth/api/signin/zzd.smali */
public enum zzd {
    GOOGLE("google.com", R.string.auth_google_play_services_client_google_display_name, IdentityProviders.GOOGLE),
    FACEBOOK("facebook.com", R.string.auth_google_play_services_client_facebook_display_name, IdentityProviders.FACEBOOK);

    private final String zzVY;
    private final String zzXj;
    private final int zzXk;

    zzd(String str, int i, String str2) {
        this.zzXj = str;
        this.zzXk = i;
        this.zzVY = str2;
    }

    public static zzd zzbL(String str) {
        if (str == null) {
            return null;
        }
        for (zzd zzdVar : values()) {
            if (zzdVar.zzmT().equals(str)) {
                return zzdVar;
            }
        }
        Log.w("IdProvider", "Unrecognized providerId: " + str);
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.zzXj;
    }

    public CharSequence zzae(Context context) {
        return context.getResources().getString(this.zzXk);
    }

    public String zzmT() {
        return this.zzXj;
    }
}
