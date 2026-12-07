package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.ideaworks3d.marmalade.LoaderAPI;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eAppsFlyer.smali */
public final class s3eAppsFlyer {
    public static final String TAG = "s3eAppsFlyer";
    private String failure = "";

    private static native void native_onInstallRefererRecievedCallback(String[] strArr, String[] strArr2);

    private Object sdk(String str, Class<?>[] clsArr, Object[] objArr) throws Exception {
        try {
            return Class.forName("com.appsflyer.AppsFlyerLib").getMethod(str, clsArr).invoke(null, objArr);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof Exception) {
                throw ((Exception) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw e;
        }
    }

    private Context application() {
        if (LoaderAPI.getActivity() == null) {
            throw new IllegalStateException("Loader activity unavailable");
        }
        Application application = LoaderAPI.getActivity().getApplication();
        if (application == null) {
            throw new IllegalStateException("Application unavailable");
        }
        return application;
    }

    private void failed(String str, Throwable th) {
        String str2 = String.valueOf(str) + ": " + th.getClass().getSimpleName();
        this.failure = str2;
        Log.w("s3eAppsFlyer", str2);
    }

    public boolean s3eAppsFlyerOperationSucceeded() {
        return this.failure.length() == 0;
    }

    public String s3eAppsFlyerFailure() {
        return this.failure;
    }

    public int s3eAppsFlyerStartSession(String str, String str2, String str3, boolean z, String str4) {
        this.failure = "";
        if (str2 == null || str2 == "") {
            Log.i("s3eAppsFlyer", "s3eAppsFlyerStartSession - no dev key specified");
            this.failure = "s3eAppsFlyerStartSession: missing dev key";
            return 1;
        }
        try {
            sdk("setAppsFlyerKey", new Class[]{String.class}, new Object[]{str2});
            if (str4 != null && str4 != "") {
                sdk("setAppUserId", new Class[]{String.class}, new Object[]{str4});
            }
            if (str3 != null && str3 != "") {
                sdk("setCurrencyCode", new Class[]{String.class}, new Object[]{str3});
            }
            Class<?>[] clsArr = {Boolean.TYPE};
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(!z);
            sdk("setUseHTTPFalback", clsArr, objArr);
            Log.i("s3eAppsFlyer", "sendTracking with " + str2);
            sdk("sendTracking", new Class[]{Context.class}, new Object[]{application()});
            return 0;
        } catch (Exception e) {
            failed("s3eAppsFlyerStartSession", e);
            return 1;
        } catch (LinkageError e2) {
            failed("s3eAppsFlyerStartSession", e2);
            return 1;
        }
    }

    private void setting(String str, String str2, Class<?> cls, Object obj) {
        this.failure = "";
        try {
            sdk(str2, new Class[]{cls}, new Object[]{obj});
        } catch (Exception e) {
            failed(str, e);
        } catch (LinkageError e2) {
            failed(str, e2);
        }
    }

    public void s3eAppsFlyerSetHTTPS(boolean z) {
        setting("s3eAppsFlyerSetHTTPS", "setUseHTTPFalback", Boolean.TYPE, Boolean.valueOf(!z));
    }

    public void s3eAppsFlyerSetTrackingDisable(boolean z) {
        setting("s3eAppsFlyerSetTrackingDisable", "setDeviceTrackingDisabled", Boolean.TYPE, Boolean.valueOf(z));
    }

    public void s3eAppsFlyerSetIsDebug(boolean z) {
        this.failure = "";
    }

    public void s3eAppsFlyerSetCurrencyCode(String str) {
        this.failure = "";
        if (str != null && str != "") {
            setting("s3eAppsFlyerSetCurrencyCode", "setCurrencyCode", String.class, str);
        }
    }

    public void s3eAppsFlyerSetCustomerUserID(String str) {
        this.failure = "";
        if (str != null && str != "") {
            setting("s3eAppsFlyerSetCustomerUserID", "setAppUserId", String.class, str);
        }
    }

    public void s3eAppsFlyerTrackEvent(String str, String str2) {
        this.failure = "";
        if (str2 == null) {
            str2 = "";
        }
        Log.i("s3eAppsFlyer", "sendTrackingWithEvent(" + str + ", " + str2 + ")");
        try {
            sdk("sendTrackingWithEvent", new Class[]{Context.class, String.class, String.class}, new Object[]{application(), str, str2});
        } catch (Exception e) {
            failed("s3eAppsFlyerTrackEvent", e);
        } catch (LinkageError e2) {
            failed("s3eAppsFlyerTrackEvent", e2);
        }
    }

    public String getAppsFlyerUID() {
        this.failure = "";
        try {
            return (String) sdk("getAppsFlyerUID", new Class[]{Context.class}, new Object[]{application()});
        } catch (Exception e) {
            failed("getAppsFlyerUID", e);
            return null;
        } catch (LinkageError e2) {
            failed("getAppsFlyerUID", e2);
            return null;
        }
    }

    public void s3eAppsFlyerLoadConversionData() {
        this.failure = "";
        try {
            String string = application().getSharedPreferences("s3eappsflyer-data", 0).getString("referrer", "");
            if (string != null && string.length() != 0) {
                native_onInstallRefererRecievedCallback(new String[]{"referrer"}, new String[]{string});
            } else {
                Log.i("s3eAppsFlyer", "No referer info found");
            }
        } catch (Exception e) {
            failed("s3eAppsFlyerLoadConversionData", e);
        } catch (LinkageError e2) {
            Log.i("s3eAppsFlyer", "Failed to send InstallRefererRecievedCallback");
            failed("s3eAppsFlyerLoadConversionData", e2);
        }
    }
}
