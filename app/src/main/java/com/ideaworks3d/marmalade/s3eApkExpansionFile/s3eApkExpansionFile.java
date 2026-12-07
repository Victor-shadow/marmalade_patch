package com.ideaworks3d.marmalade.s3eApkExpansionFile;

import android.content.pm.PackageManager;
import android.os.Environment;
import com.ideaworks3d.marmalade.LoaderAPI;
import java.io.File;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eApkExpansionFile/s3eApkExpansionFile.smali */
public final class s3eApkExpansionFile {
    private String mainPath;
    private String patchPath;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eApkExpansionFile/s3eApkExpansionFile$DownloadingInfo.smali */
    public static final class DownloadingInfo {
        public float mCurrentSpeed;
        public long mOverallProgress;
        public long mOverallTotal;
        public long mTimeRemaining;
    }

    public native void native_DownloadingComplete();

    public native void native_DownloadingFailed(FailedInfo failedInfo);

    public native void native_DownloadingUpdate(DownloadingInfo downloadingInfo);

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eApkExpansionFile/s3eApkExpansionFile$FailedInfo.smali */
    public static final class FailedInfo {
        public int mNewState;
        public String mTextError;

        public FailedInfo(int i, String str) {
            this.mNewState = i;
            this.mTextError = str;
        }
    }

    public int s3eApkExpansionFileInitialize(String str, String str2, String str3) {
        if (LoaderAPI.getActivity() == null) {
            return 1;
        }
        String packageName = LoaderAPI.getActivity().getPackageName();
        try {
            int i = LoaderAPI.getActivity().getPackageManager().getPackageInfo(packageName, 0).versionCode;
            File obbDir = LoaderAPI.getActivity().getObbDir();
            if (obbDir == null) {
                obbDir = new File(Environment.getExternalStorageDirectory(), "Android/obb/" + packageName);
            }
            this.mainPath = new File(obbDir, "main." + i + "." + packageName + ".obb").getPath();
            this.patchPath = new File(obbDir, "patch." + i + "." + packageName + ".obb").getPath();
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            return 1;
        }
    }

    public String s3eApkExpansionFileGetPathToMainObb() {
        return this.mainPath;
    }

    public String s3eApkExpansionFileGetPathToPatchObb() {
        return this.patchPath;
    }

    public boolean s3eApkExpansionFileNeedDownloadMainObb() {
        return this.mainPath == null || !new File(this.mainPath).isFile();
    }

    public boolean s3eApkExpansionFileNeedDownloadPatchObb() {
        if (this.patchPath == null) {
            return false;
        }
        new File(this.patchPath).isFile();
        return false;
    }

    public void s3eApkExpansionFileStartDownloading() {
        native_DownloadingFailed(new FailedInfo(-1, "No expansion downloader is configured"));
    }

    public void s3eApkExpansionFileStopDownloading() {
    }
}
