package com.google.android.gms.games.leaderboard;

import android.os.Bundle;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/leaderboard/LeaderboardScoreBufferHeader.smali */
public final class LeaderboardScoreBufferHeader {
    private final Bundle zzUH;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/leaderboard/LeaderboardScoreBufferHeader$Builder.smali */
    public static final class Builder {
        private Builder() {
        }
    }

    public LeaderboardScoreBufferHeader(Bundle bundle) {
        this.zzUH = bundle == null ? new Bundle() : bundle;
    }

    public Bundle asBundle() {
        return this.zzUH;
    }
}
