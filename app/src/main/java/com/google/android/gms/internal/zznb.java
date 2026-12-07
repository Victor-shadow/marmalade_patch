package com.google.android.gms.internal;

import android.support.v4.view.MotionEventCompat;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zznb.smali */
public final class zznb {
    private static final Pattern zzaoi = Pattern.compile("\\\\.");
    private static final Pattern zzaoj = Pattern.compile("[\\\\\"/\b\f\n\r\t]");

    public static String zzcU(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Matcher matcher = zzaoj.matcher(str);
        StringBuffer stringBuffer = null;
        while (matcher.find()) {
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer();
            }
            switch (matcher.group().charAt(0)) {
                case '\b':
                    str2 = "\\\\b";
                    break;
                case '\t':
                    str2 = "\\\\t";
                    break;
                case '\n':
                    str2 = "\\\\n";
                    break;
                case MotionEventCompat.AXIS_RX /* 12 */:
                    str2 = "\\\\f";
                    break;
                case '\r':
                    str2 = "\\\\r";
                    break;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    str2 = "\\\\\\\"";
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    str2 = "\\\\/";
                    break;
                case '\\':
                    str2 = "\\\\\\\\";
                    break;
                default:
                    continue;
            }
            matcher.appendReplacement(stringBuffer, str2);
        }
        if (stringBuffer == null) {
            return str;
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static boolean zze(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            JSONObject jSONObject = (JSONObject) obj;
            JSONObject jSONObject2 = (JSONObject) obj2;
            if (jSONObject.length() != jSONObject2.length()) {
                return false;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject2.has(next)) {
                    return false;
                }
                try {
                    if (!zze(jSONObject.get(next), jSONObject2.get(next))) {
                        return false;
                    }
                } catch (JSONException e) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
            return obj.equals(obj2);
        }
        JSONArray jSONArray = (JSONArray) obj;
        JSONArray jSONArray2 = (JSONArray) obj2;
        if (jSONArray.length() != jSONArray2.length()) {
            return false;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (!zze(jSONArray.get(i), jSONArray2.get(i))) {
                    return false;
                }
            } catch (JSONException e2) {
                return false;
            }
        }
        return true;
    }
}
