package com.google.android.gms.games.video;

import android.os.Parcelable;
import com.google.android.gms.common.data.Freezable;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/video/Video.smali */
public interface Video extends Parcelable, Freezable<Video> {
    int getDuration();

    long getFileSize();

    String getPackageName();

    long getStartTime();

    String zzxX();
}
