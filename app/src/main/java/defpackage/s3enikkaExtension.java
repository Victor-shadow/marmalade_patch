package defpackage;

import android.content.SharedPreferences;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;
import java.util.UUID;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3enikkaExtension.smali */
public final class s3enikkaExtension {
    private static final String GUID = "guid";
    private static final String PREFERENCES = "nikka";

    public String s3enikkaGetAccount() {
        return "";
    }

    public String getGUID() {
        LoaderActivity activity = LoaderAPI.getActivity();
        SharedPreferences sharedPreferences = activity.getSharedPreferences(PREFERENCES, 0);
        String string = sharedPreferences.getString(GUID, null);
        if (string != null) {
            return string;
        }
        String[] strArrSplit = activity.getPackageName().split("\\.", 3);
        if (strArrSplit.length == 3 && !PREFERENCES.equals(strArrSplit[1])) {
            string = activity.getSharedPreferences(strArrSplit[1], 0).getString(GUID, null);
        }
        if (string == null) {
            string = UUID.randomUUID().toString();
        }
        sharedPreferences.edit().putString(GUID, string).commit();
        return string;
    }
}
