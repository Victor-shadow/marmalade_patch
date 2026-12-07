package defpackage;

import android.content.SharedPreferences;
import android.provider.Settings;
import com.ideaworks3d.marmalade.LoaderAPI;
import java.util.UUID;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eDeviceUniqueID.smali */
public final class s3eDeviceUniqueID {
    private static final String PREF = "device_id";

    public String s3eDeviceUniqueID_getID() {
        if (LoaderAPI.getActivity() == null) {
            return "";
        }
        SharedPreferences sharedPreferences = LoaderAPI.getActivity().getSharedPreferences(PREF, 0);
        String string = sharedPreferences.getString("id", null);
        if (string != null) {
            return string;
        }
        String string2 = Settings.Secure.getString(LoaderAPI.getActivity().getContentResolver(), "android_id");
        if (string2 == null || string2.isEmpty() || "9774d56d682e549c".equals(string2)) {
            string2 = UUID.randomUUID().toString();
        }
        sharedPreferences.edit().putString("id", string2).commit();
        return string2;
    }

    public static String getUniquePsuedoID() {
        return new s3eDeviceUniqueID().s3eDeviceUniqueID_getID();
    }
}
