package com.google.android.gms.internal;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzd;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.common.stats.zzg;
import com.google.android.gms.common.stats.zzi;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzrp.smali */
public class zzrp {
    private final Context mContext;
    private final String zzanQ;
    private final PowerManager.WakeLock zzbhm;
    private WorkSource zzbhn;
    private final int zzbho;
    private final String zzbhp;
    private boolean zzbhq;
    private int zzbhr;
    private int zzbhs;
    private static String TAG = "WakeLock";
    private static String zzbhl = "*gcore*:";
    private static boolean DEBUG = false;

    public zzrp(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    public zzrp(Context context, int i, String str, String str2, String str3) {
        this.zzbhq = true;
        zzx.zzh(str, "Wake lock name can NOT be empty");
        this.zzbho = i;
        this.zzbhp = str2;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if (zzni.zzcV(str3) || "com.google.android.gms" == str3) {
            this.zzanQ = str;
        } else {
            this.zzanQ = zzbhl + str;
        }
        this.zzbhm = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (zznj.zzaA(applicationContext)) {
            if (zzni.zzcV(str3)) {
                if (zzd.zzakE && zzlz.isInitialized()) {
                    Log.e(TAG, "callingPackage is not supposed to be empty for wakelock " + this.zzanQ + "!", new IllegalArgumentException());
                    str3 = "com.google.android.gms";
                } else {
                    str3 = context.getPackageName();
                }
            }
            WorkSource workSourceZzl = zznj.zzl(context, str3);
            this.zzbhn = workSourceZzl;
            zzc(workSourceZzl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0077  */
    /* JADX WARN: Code duplicated, block: B:14:0x007d A[Catch: all -> 0x009f, TryCatch #0 {, blocks: (B:6:0x0069, B:8:0x006e, B:14:0x007d, B:15:0x009d, B:12:0x0079), top: B:20:0x0069 }] */
    private void zzfJ(String str) {
        boolean zZzfK = zzfK(str);
        String strZzn = zzn(str, zZzfK);
        if (DEBUG) {
            Log.d(TAG, "Release:\n mWakeLockName: " + this.zzanQ + "\n mSecondaryName: " + this.zzbhp + "\nmReferenceCounted: " + this.zzbhq + "\nreason: " + str + "\n mOpenEventCount" + this.zzbhs + "\nuseWithReason: " + zZzfK + "\ntrackingName: " + strZzn);
        }
        synchronized (this) {
            boolean z = this.zzbhq;
            if (z) {
                int i = this.zzbhr - 1;
                this.zzbhr = i;
                if (i == 0 || zZzfK) {
                    zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 8, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn));
                    this.zzbhs--;
                } else if (!z && this.zzbhs == 1) {
                    zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 8, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn));
                    this.zzbhs--;
                }
            } else if (!z) {
                zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 8, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn));
                this.zzbhs--;
            }
        }
    }

    private boolean zzfK(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.zzbhp)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0081  */
    /* JADX WARN: Code duplicated, block: B:14:0x0087 A[Catch: all -> 0x00aa, TryCatch #0 {, blocks: (B:6:0x0073, B:8:0x0077, B:14:0x0087, B:15:0x00a8, B:12:0x0083), top: B:20:0x0073 }] */
    private void zzj(String str, long j) {
        boolean zZzfK = zzfK(str);
        String strZzn = zzn(str, zZzfK);
        if (DEBUG) {
            Log.d(TAG, "Acquire:\n mWakeLockName: " + this.zzanQ + "\n mSecondaryName: " + this.zzbhp + "\nmReferenceCounted: " + this.zzbhq + "\nreason: " + str + "\nmOpenEventCount" + this.zzbhs + "\nuseWithReason: " + zZzfK + "\ntrackingName: " + strZzn + "\ntimeout: " + j);
        }
        synchronized (this) {
            boolean z = this.zzbhq;
            if (z) {
                int i = this.zzbhr;
                this.zzbhr = i + 1;
                if (i == 0 || zZzfK) {
                    zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 7, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn), j);
                    this.zzbhs++;
                } else if (!z && this.zzbhs == 0) {
                    zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 7, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn), j);
                    this.zzbhs++;
                }
            } else if (!z) {
                zzi.zzrZ().zza(this.mContext, zzg.zza(this.zzbhm, strZzn), 7, this.zzanQ, strZzn, this.zzbho, zznj.zzb(this.zzbhn), j);
                this.zzbhs++;
            }
        }
    }

    private String zzn(String str, boolean z) {
        return (this.zzbhq && z) ? str : this.zzbhp;
    }

    public void acquire(long j) {
        if (!zzne.zzsg() && this.zzbhq) {
            Log.wtf(TAG, "Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: " + this.zzanQ);
        }
        zzj(null, j);
        this.zzbhm.acquire(j);
    }

    public boolean isHeld() {
        return this.zzbhm.isHeld();
    }

    public void release() {
        zzfJ(null);
        this.zzbhm.release();
    }

    public void setReferenceCounted(boolean z) {
        this.zzbhm.setReferenceCounted(z);
        this.zzbhq = z;
    }

    public void zzc(WorkSource workSource) {
        if (!zznj.zzaA(this.mContext) || workSource == null) {
            return;
        }
        WorkSource workSource2 = this.zzbhn;
        if (workSource2 != null) {
            workSource2.add(workSource);
        } else {
            this.zzbhn = workSource;
        }
        this.zzbhm.setWorkSource(this.zzbhn);
    }
}
