package com.google.android.gms.games.internal.game;

import android.net.Uri;
import android.os.Parcelable;
import com.google.android.gms.common.data.Freezable;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/internal/game/GameBadge.smali */
public interface GameBadge extends Parcelable, Freezable<GameBadge> {
    String getDescription();

    Uri getIconImageUri();

    String getTitle();

    int getType();
}
