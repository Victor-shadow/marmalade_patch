package com.google.android.gms.measurement;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzrp;
import com.google.android.gms.measurement.internal.zzaj;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzw;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/AppMeasurementService.smali */
public final class AppMeasurementService extends Service {
    private static Boolean zzOO;
    private final Handler mHandler = new Handler();

    private zzp zzAo() {
        return zzw.zzaT(this).zzAo();
    }

    public static boolean zzZ(Context context) {
        zzx.zzz(context);
        Boolean bool = zzOO;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zZza = zzaj.zza(context, (Class<? extends Service>) AppMeasurementService.class);
        zzOO = Boolean.valueOf(zZza);
        return zZza;
    }

    private void zziz() {
        try {
            synchronized (AppMeasurementReceiver.zzqy) {
                try {
                    zzrp zzrpVar = AppMeasurementReceiver.zzOM;
                    if (zzrpVar != null && zzrpVar.isHeld()) {
                        zzrpVar.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (SecurityException e) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent == null) {
            zzAo().zzCE().zzfg("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new com.google.android.gms.measurement.internal.zzx(zzw.zzaT(this));
        }
        zzAo().zzCF().zzj("onBind received unknown action", action);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        zzp.zza zzaVarZzCK;
        String str;
        super.onCreate();
        zzw zzwVarZzaT = zzw.zzaT(this);
        zzp zzpVarZzAo = zzwVarZzaT.zzAo();
        if (zzwVarZzaT.zzCp().zzkr()) {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Device AppMeasurementService is starting up";
        } else {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Local AppMeasurementService is starting up";
        }
        zzaVarZzCK.zzfg(str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        zzp.zza zzaVarZzCK;
        String str;
        zzw zzwVarZzaT = zzw.zzaT(this);
        zzp zzpVarZzAo = zzwVarZzaT.zzAo();
        if (zzwVarZzaT.zzCp().zzkr()) {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Device AppMeasurementService is shutting down";
        } else {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Local AppMeasurementService is shutting down";
        }
        zzaVarZzCK.zzfg(str);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        if (intent == null) {
            zzAo().zzCE().zzfg("onRebind called with null intent");
        } else {
            zzAo().zzCK().zzj("onRebind called. action", intent.getAction());
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, final int i2) {
        zzp.zza zzaVarZzCK;
        String str;
        zziz();
        final zzw zzwVarZzaT = zzw.zzaT(this);
        final zzp zzpVarZzAo = zzwVarZzaT.zzAo();
        String action = intent.getAction();
        if (zzwVarZzaT.zzCp().zzkr()) {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Device AppMeasurementService called. startId, action";
        } else {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Local AppMeasurementService called. startId, action";
        }
        zzaVarZzCK.zze(str, Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zzwVarZzaT.zzCn().zzg(new Runnable() { // from class: com.google.android.gms.measurement.AppMeasurementService.1
                @Override // java.lang.Runnable
                public void run() {
                    zzwVarZzaT.zzDc();
                    AppMeasurementService.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.measurement.AppMeasurementService.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zzp.zza zzaVarZzCK2;
                            String str2;
                            if (AppMeasurementService.this.stopSelfResult(i2)) {
                                if (zzwVarZzaT.zzCp().zzkr()) {
                                    zzaVarZzCK2 = zzpVarZzAo.zzCK();
                                    str2 = "Device AppMeasurementService processed last upload request";
                                } else {
                                    zzaVarZzCK2 = zzpVarZzAo.zzCK();
                                    str2 = "Local AppMeasurementService processed last upload request";
                                }
                                zzaVarZzCK2.zzfg(str2);
                            }
                        }
                    });
                }
            });
        }
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        if (intent == null) {
            zzAo().zzCE().zzfg("onUnbind called with null intent");
            return true;
        }
        zzAo().zzCK().zzj("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
