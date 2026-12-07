package com.nikka.sf2;

import android.app.ProgressDialog;
import com.ideaworks3d.marmalade.LoaderAPI;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2/s3eObbGui.smali */
public final class s3eObbGui {
    private ProgressDialog progress;

    public void s3eObbGuiInitialize() {
        onUi(new Runnable() { // from class: com.nikka.sf2.s3eObbGui.1
            @Override // java.lang.Runnable
            public void run() {
                s3eObbGui.this.ensureDialog();
            }
        });
    }

    public void s3eObbGuiUpdate(final long j, final long j2, long j3, long j4) {
        onUi(new Runnable() { // from class: com.nikka.sf2.s3eObbGui.2
            @Override // java.lang.Runnable
            public void run() {
                s3eObbGui.this.ensureDialog();
                if (s3eObbGui.this.progress == null) {
                    return;
                }
                long j5 = j;
                long jMax = Math.max(1L, (j5 / 2147483647L) + ((long) (j5 % 2147483647L == 0 ? 0 : 1)));
                s3eObbGui.this.progress.setMax((int) Math.max(1L, j / jMax));
                s3eObbGui.this.progress.setProgress((int) Math.max(0L, Math.min(j, j2) / jMax));
            }
        });
    }

    public void s3eObbGuiShow() {
        onUi(new Runnable() { // from class: com.nikka.sf2.s3eObbGui.3
            @Override // java.lang.Runnable
            public void run() {
                s3eObbGui.this.ensureDialog();
                if (s3eObbGui.this.progress != null && !s3eObbGui.this.progress.isShowing()) {
                    s3eObbGui.this.progress.show();
                }
            }
        });
    }

    public void s3eObbGuiHide() {
        onUi(new Runnable() { // from class: com.nikka.sf2.s3eObbGui.4
            @Override // java.lang.Runnable
            public void run() {
                if (s3eObbGui.this.progress != null && s3eObbGui.this.progress.isShowing()) {
                    s3eObbGui.this.progress.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureDialog() {
        if (this.progress != null || LoaderAPI.getActivity() == null) {
            return;
        }
        ProgressDialog progressDialog = new ProgressDialog(LoaderAPI.getActivity());
        this.progress = progressDialog;
        progressDialog.setTitle("Game data");
        this.progress.setMessage("Preparing game data");
        this.progress.setProgressStyle(1);
        this.progress.setCancelable(false);
    }

    private void onUi(Runnable runnable) {
        if (LoaderAPI.getActivity() != null) {
            LoaderAPI.getActivity().runOnUiThread(runnable);
        }
    }
}
