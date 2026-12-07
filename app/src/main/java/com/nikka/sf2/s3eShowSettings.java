package com.nikka.sf2;

import android.content.Intent;
import android.net.Uri;
import com.ideaworks3d.marmalade.LoaderAPI;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2/s3eShowSettings.smali */
public final class s3eShowSettings implements LoaderAPI.ActivityResultListener {
    private static final int REQUEST = 8356;
    public static s3eShowSettings Self;
    private boolean pending;

    public native void onSettingsClose();

    public s3eShowSettings() {
        Self = this;
    }

    public void s3eShowSettings() {
        if (this.pending || LoaderAPI.getActivity() == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + LoaderAPI.getActivity().getPackageName()));
        this.pending = true;
        LoaderAPI.addActivityResultListener(this);
        try {
            LoaderAPI.getActivity().startActivityForResult(intent, REQUEST);
        } catch (RuntimeException e) {
            this.pending = false;
            LoaderAPI.removeActivityResultListener(this);
            onSettingsClose();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.pending && i == REQUEST) {
            this.pending = false;
            LoaderAPI.removeActivityResultListener(this);
            onSettingsClose();
        }
    }

    @Override // com.ideaworks3d.marmalade.LoaderAPI.ActivityResultListener
    public void onActivityResultEvent(LoaderAPI.ActivityResultEvent activityResultEvent) {
        onActivityResult(activityResultEvent.m_requestCode, activityResultEvent.m_resultCode, activityResultEvent.m_intent);
    }
}
