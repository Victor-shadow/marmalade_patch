package android.support.v4.os;

import android.os.Build;
import java.io.File;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/os/EnvironmentCompat.smali */
public class EnvironmentCompat {
    public static final String MEDIA_UNKNOWN = "unknown";
    private static final String TAG = "EnvironmentCompat";

    public static String getStorageState(File path) {
        int i = Build.VERSION.SDK_INT;
        return EnvironmentCompatKitKat.getStorageState(path);
    }
}
