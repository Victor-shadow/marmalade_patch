package com.google.android.gms.playlog.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzsu;
import java.util.ArrayList;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/playlog/internal/zzf.smali */
public class zzf extends zzj<zza> {
    private final String zzTJ;
    private final zzd zzbdT;
    private final zzb zzbdU;
    private boolean zzbdV;
    private final Object zzpV;

    public zzf(Context context, Looper looper, zzd zzdVar, com.google.android.gms.common.internal.zzf zzfVar) {
        super(context, looper, 24, zzfVar, zzdVar, zzdVar);
        this.zzTJ = context.getPackageName();
        zzd zzdVar2 = (zzd) zzx.zzz(zzdVar);
        this.zzbdT = zzdVar2;
        zzdVar2.zza(this);
        this.zzbdU = new zzb();
        this.zzpV = new Object();
        this.zzbdV = true;
    }

    private void zzEW() {
        LogEvent logEvent;
        com.google.android.gms.common.internal.zzb.zzab(!this.zzbdV);
        if (this.zzbdU.isEmpty()) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            PlayLoggerContext playLoggerContext = null;
            for (zzb.zza zzaVar : this.zzbdU.zzEU()) {
                if (zzaVar.zzbdI != null) {
                    zzqJ().zza(this.zzTJ, zzaVar.zzbdG, zzsu.toByteArray(zzaVar.zzbdI));
                } else {
                    if (zzaVar.zzbdG.equals(playLoggerContext)) {
                        logEvent = zzaVar.zzbdH;
                    } else {
                        if (!arrayList.isEmpty()) {
                            zzqJ().zza(this.zzTJ, playLoggerContext, arrayList);
                            arrayList.clear();
                        }
                        playLoggerContext = zzaVar.zzbdG;
                        logEvent = zzaVar.zzbdH;
                    }
                    arrayList.add(logEvent);
                }
            }
            if (!arrayList.isEmpty()) {
                zzqJ().zza(this.zzTJ, playLoggerContext, arrayList);
            }
            this.zzbdU.clear();
        } catch (RemoteException e) {
            Log.e("PlayLoggerImpl", "Couldn't send cached log events to AndroidLog service.  Retaining in memory cache.");
        }
    }

    private void zzc(PlayLoggerContext playLoggerContext, LogEvent logEvent) {
        this.zzbdU.zza(playLoggerContext, logEvent);
    }

    private void zzd(PlayLoggerContext playLoggerContext, LogEvent logEvent) {
        String str;
        try {
            zzEW();
            zzqJ().zza(this.zzTJ, playLoggerContext, logEvent);
        } catch (RemoteException e) {
            str = "Couldn't send log event.  Will try caching.";
            Log.e("PlayLoggerImpl", str);
            zzc(playLoggerContext, logEvent);
        } catch (IllegalStateException e2) {
            str = "Service was disconnected.  Will try caching.";
            Log.e("PlayLoggerImpl", str);
            zzc(playLoggerContext, logEvent);
        }
    }

    public void start() {
        synchronized (this.zzpV) {
            if (!isConnecting() && !isConnected()) {
                this.zzbdT.zzat(true);
                zzqG();
            }
        }
    }

    public void stop() {
        synchronized (this.zzpV) {
            this.zzbdT.zzat(false);
            disconnect();
        }
    }

    void zzau(boolean z) {
        synchronized (this.zzpV) {
            boolean z2 = this.zzbdV;
            this.zzbdV = z;
            if (z2 && !z) {
                zzEW();
            }
        }
    }

    public void zzb(PlayLoggerContext playLoggerContext, LogEvent logEvent) {
        synchronized (this.zzpV) {
            if (this.zzbdV) {
                zzc(playLoggerContext, logEvent);
            } else {
                zzd(playLoggerContext, logEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzj
    /* JADX INFO: renamed from: zzdO, reason: merged with bridge method [inline-methods] */
    public zza zzW(IBinder iBinder) {
        return zza.AbstractBinderC0061zza.zzdN(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzj
    protected String zzgu() {
        return "com.google.android.gms.playlog.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzj
    protected String zzgv() {
        return "com.google.android.gms.playlog.internal.IPlayLogService";
    }
}
