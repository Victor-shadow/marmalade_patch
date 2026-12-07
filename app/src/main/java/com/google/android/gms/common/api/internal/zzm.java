package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.zznk;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzm.smali */
public abstract class zzm {
    private static final ExecutorService zzaiv = Executors.newFixedThreadPool(2, new zznk("GAC_Executor"));

    public static ExecutorService zzpN() {
        return zzaiv;
    }
}
