package defpackage;

import android.telephony.TelephonyManager;
import android.util.Log;
import com.ideaworks3d.marmalade.LoaderActivity;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eGetSimOperator.smali */
public final class s3eGetSimOperator {
    public String s3eGetSimOperatorCode() {
        try {
            return ((TelephonyManager) LoaderActivity.m_Activity.getSystemService("phone")).getSimOperator();
        } catch (Exception e) {
            Log.i("s3eGetSimOperator", e.toString());
            return "";
        }
    }
}
