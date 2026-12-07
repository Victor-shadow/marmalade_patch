package com.nickchops.s3eAndroidFullscreen;

import com.ideaworks3d.marmalade.LoaderAPI;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nickchops/s3eAndroidFullscreen/s3eAndroidFullscreen.smali */
public final class s3eAndroidFullscreen {
    public static final s3eAndroidFullscreen Instance = new s3eAndroidFullscreen();
    private static int flags;
    private static boolean fullscreen;

    public boolean s3eAndroidFullscreenIsImmersiveSupported() {
        return supported();
    }

    public boolean supported() {
        return true;
    }

    public void s3eAndroidFullscreenOn(boolean z, boolean z2, boolean z3) {
        int i;
        if (!z2) {
            i = 1284;
        } else {
            i = 1798;
        }
        if (z && supported()) {
            i |= z3 ? 4096 : 2048;
        }
        fullscreen = true;
        flags = i;
        apply(i);
    }

    public void s3eAndroidFullscreenOff(boolean z, boolean z2, boolean z3) {
        fullscreen = false;
        flags = 0;
        apply(0);
    }

    public static void onWindowFocusChanged(boolean z) {
        if (!z || !fullscreen) {
            return;
        }
        apply(flags);
    }

    private static void apply(final int i) {
        if (LoaderAPI.getActivity() == null) {
            return;
        }
        LoaderAPI.getActivity().runOnUiThread(new Runnable() { // from class: com.nickchops.s3eAndroidFullscreen.s3eAndroidFullscreen.1
            @Override // java.lang.Runnable
            public void run() {
                if (LoaderAPI.getActivity() != null) {
                    LoaderAPI.getActivity().getWindow().getDecorView().setSystemUiVisibility(i);
                }
            }
        });
    }
}
