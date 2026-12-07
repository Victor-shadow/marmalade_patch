package com.google.android.gms.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzrp;
import com.google.android.gms.measurement.internal.zzaj;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzw;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/AppMeasurementReceiver.smali */
public final class AppMeasurementReceiver extends BroadcastReceiver {
    static zzrp zzOM;
    static Boolean zzON;
    static final Object zzqy = new Object();

    public static boolean zzY(Context context) {
        zzx.zzz(context);
        Boolean bool = zzON;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zZza = zzaj.zza(context, (Class<? extends BroadcastReceiver>) AppMeasurementReceiver.class, false);
        zzON = Boolean.valueOf(zZza);
        return zZza;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        zzp.zza zzaVarZzCK;
        String str;
        zzw zzwVarZzaT = zzw.zzaT(context);
        zzp zzpVarZzAo = zzwVarZzaT.zzAo();
        String action = intent.getAction();
        if (zzwVarZzaT.zzCp().zzkr()) {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Device AppMeasurementReceiver got";
        } else {
            zzaVarZzCK = zzpVarZzAo.zzCK();
            str = "Local AppMeasurementReceiver got";
        }
        zzaVarZzCK.zzj(str, action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            boolean zZzZ = AppMeasurementService.zzZ(context);
            Intent intent2 = new Intent(context, (Class<?>) AppMeasurementService.class);
            intent2.setAction("com.google.android.gms.measurement.UPLOAD");
            synchronized (zzqy) {
                context.startService(intent2);
                if (zZzZ) {
                    try {
                        if (zzOM == null) {
                            zzrp zzrpVar = new zzrp(context, 1, "AppMeasurement WakeLock");
                            zzOM = zzrpVar;
                            zzrpVar.setReferenceCounted(false);
                        }
                        zzOM.acquire(1000L);
                    } catch (SecurityException e) {
                        zzpVarZzAo.zzCF().zzfg("AppMeasurementService at risk of not starting. For more reliable app measurements, add the WAKE_LOCK permission to your manifest.");
                    }
                }
            }
        }
    }
}
