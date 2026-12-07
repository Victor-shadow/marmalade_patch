package android.support.v4.text;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/text/TextUtilsCompatJellybeanMr1.smali */
public class TextUtilsCompatJellybeanMr1 {
    public static String htmlEncode(String s) {
        return TextUtils.htmlEncode(s);
    }

    public static int getLayoutDirectionFromLocale(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
