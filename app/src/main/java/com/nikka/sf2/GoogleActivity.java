package com.nikka.sf2;

import android.os.Bundle;
import com.nickchops.s3eAndroidFullscreen.s3eAndroidFullscreen;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2/GoogleActivity.smali */
public class GoogleActivity extends s3eFBAnalytics {
    private final s3eAndroidFullscreen fullscreen = s3eAndroidFullscreen.Instance;

    protected boolean isImmersiveSupported() {
        return true;
    }

    @Override // com.nikka.gpgs.BaseGameActivity, com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        getWindow().addFlags(128);
        super.onCreate(bundle);
        if (isImmersiveSupported()) {
            this.fullscreen.s3eAndroidFullscreenOn(true, true, true);
        }
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        s3eAndroidFullscreen.onWindowFocusChanged(z);
    }
}
