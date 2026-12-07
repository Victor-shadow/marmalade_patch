package com.google.android.gms.auth;

import android.content.Intent;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/auth/GooglePlayServicesAvailabilityException.smali */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zzVn;

    GooglePlayServicesAvailabilityException(int i, String str, Intent intent) {
        super(str, intent);
        this.zzVn = i;
    }

    public int getConnectionStatusCode() {
        return this.zzVn;
    }
}
