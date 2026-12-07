package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.support.v4.content.AsyncTaskLoader;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.zzu;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/auth/api/signin/internal/zzb.smali */
public class zzb extends AsyncTaskLoader<Void> implements zzu {
    private Semaphore zzXp;
    private Set<GoogleApiClient> zzXq;

    public zzb(Context context, Set<GoogleApiClient> set) {
        super(context);
        this.zzXp = new Semaphore(0);
        this.zzXq = set;
    }

    @Override // android.support.v4.content.Loader
    protected void onStartLoading() {
        this.zzXp.drainPermits();
        forceLoad();
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    /* JADX INFO: renamed from: zzmZ, reason: merged with bridge method [inline-methods] */
    public Void loadInBackground() {
        Iterator<GoogleApiClient> it = this.zzXq.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().zza(this)) {
                i++;
            }
        }
        try {
            this.zzXp.tryAcquire(i, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzu
    public void zzna() {
        this.zzXp.release();
    }
}
