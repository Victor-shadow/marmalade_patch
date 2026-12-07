package com.nikka.shadowfight;

import android.content.pm.PackageManager;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;
import com.nikka.sf2.GoogleActivity;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/shadowfight/Main.smali */
public final class Main extends GoogleActivity {
    public static String installedVersionName() {
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null) {
            return "";
        }
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }
}
