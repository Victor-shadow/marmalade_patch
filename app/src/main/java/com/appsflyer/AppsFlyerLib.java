package com.appsflyer;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/AppsFlyerLib.smali */
public class AppsFlyerLib extends BroadcastReceiver {
    static final String AF_COUNTER_PREF = "appsFlyerCount";
    private static final String AF_SHARED_PREF = "appsflyer-data";
    public static final String APPS_FLYER_USER = "https://track.appsflyer.com/api/v2.2/androidevent?buildnumber=1.3.19&app_id=";
    public static final String ATTRIBUTION_ID_COLUMN_NAME = "aid";
    private static final String INSTALL_UPDATE_DATE_FORMAT = "yyyy-MM-dd_hhmmZ";
    public static final String LOG_TAG = "AppsFlyer";
    static final String REFERRER_PREF = "referrer";
    public static final String SDK_BUILD_NUMBER = "1.3.19";
    static final String SENT_SUCCESSFULLY_PREF = "sentSuccessfully";
    public static final String SERVER_BUILD_NUMBER = "2.2";
    private static int lastResponseCode;
    private static long latestRequest;
    public static final Uri ATTRIBUTION_ID_CONTENT_URI = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
    private static Scheduler scheduler = new Scheduler() { // from class: com.appsflyer.AppsFlyerLib.1
        @Override // com.appsflyer.AppsFlyerLib.Scheduler
        public void schedule(final Runnable runnable, long j) {
            final ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
            try {
                scheduledExecutorServiceNewScheduledThreadPool.schedule(new Runnable() { // from class: com.appsflyer.AppsFlyerLib.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            runnable.run();
                        } finally {
                            scheduledExecutorServiceNewScheduledThreadPool.shutdown();
                        }
                    }
                }, j, TimeUnit.MILLISECONDS);
            } catch (RuntimeException e) {
                scheduledExecutorServiceNewScheduledThreadPool.shutdown();
                throw e;
            }
        }
    };
    private static String lastState = "idle";
    private static String lastFailure = "";

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/AppsFlyerLib$Scheduler.smali */
    interface Scheduler {
        void schedule(Runnable runnable, long j);
    }

    private static synchronized long queued() {
        long j;
        j = latestRequest + 1;
        latestRequest = j;
        lastState = "queued";
        lastFailure = "";
        lastResponseCode = 0;
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void result(long j, String str, int i, String str2) {
        if (j == latestRequest) {
            lastState = str;
            lastResponseCode = i;
            lastFailure = str2;
        }
    }

    public static synchronized String getLastTrackingState() {
        return lastState;
    }

    public static synchronized String getLastTrackingFailure() {
        return lastFailure;
    }

    public static synchronized int getLastTrackingResponseCode() {
        return lastResponseCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void failed(long j, Throwable th) {
        result(j, "failed", 0, String.valueOf(th.getClass().getSimpleName()) + ": " + th.getMessage());
        Log.e(LOG_TAG, "", th);
    }

    public static void setProperty(String str, String str2) {
        AppsFlyerProperties.getInstance().set(str, str2);
    }

    public static String getProperty(String str) {
        return AppsFlyerProperties.getInstance().get(str);
    }

    public static void setAppsFlyerKey(String str) {
        setProperty(AppsFlyerProperties.AF_KEY, str);
    }

    public static void setAppUserId(String str) {
        setProperty(AppsFlyerProperties.APP_USER_ID, str);
    }

    public static String getAppUserId() {
        return getProperty(AppsFlyerProperties.APP_USER_ID);
    }

    public static void setAppId(String str) {
        setProperty(AppsFlyerProperties.APP_ID, str);
    }

    public static String getAppId() {
        return getProperty(AppsFlyerProperties.APP_ID);
    }

    public static void setCurrencyCode(String str) {
        setProperty(AppsFlyerProperties.CURRENCY_CODE, str);
    }

    public static void setUseHTTPFalback(boolean z) {
        setProperty(AppsFlyerProperties.USE_HTTP_FALLBACK, Boolean.toString(z));
    }

    public static void setDeviceTrackingDisabled(boolean z) {
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
    }

    public static void setIsUpdate(boolean z) {
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
    }

    public static void setCollectIMEI(boolean z) {
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.COLLECT_IMEI, z);
    }

    public static void setCollectAndroidID(boolean z) {
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.COLLECT_ANDROID_ID, z);
    }

    public static void setCollectMACAddress(boolean z) {
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.COLLECT_MAC, z);
    }

    public static String getAppsFlyerUID(Context context) {
        return Installation.id(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void debugAction(String str, String str2, Context context) {
        if (context != null && "com.appsflyer".equals(context.getPackageName())) {
            DebugLogQueue.getInstance().push(String.valueOf(str) + str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public static String getAttributionId(ContentResolver contentResolver) {
        String string;
        Cursor cursorQuery = contentResolver.query(ATTRIBUTION_ID_CONTENT_URI, new String[]{ATTRIBUTION_ID_COLUMN_NAME}, null, null, null);
        if (cursorQuery == null) {
            string = null;
        } else {
            try {
                if (cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex(ATTRIBUTION_ID_COLUMN_NAME));
                } else {
                    string = null;
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return string;
    }

    private static String getNetwork(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager.getNetworkInfo(1).isConnectedOrConnecting()) {
            return "WIFI";
        }
        return connectivityManager.getNetworkInfo(0).isConnectedOrConnecting() ? "MOBILE" : "unkown";
    }

    private static Map<String, String> getConversionData(Context context) {
        int i;
        HashMap map = new HashMap();
        String string = context.getSharedPreferences(AF_SHARED_PREF, 0).getString(REFERRER_PREF, "");
        if (string != null) {
            debugAction("Found referrer=", string, context);
            int iIndexOf = string.indexOf(38);
            if (iIndexOf >= 0 && string.length() > (i = iIndexOf + 1)) {
                for (String str : string.substring(i).split("&")) {
                    String[] strArrSplit = str.split("=");
                    map.put(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : "");
                }
            }
        }
        return map;
    }

    public static void sendTracking(Context context) {
        sendTracking(context, null);
    }

    public static void sendTracking(Context context, String str) {
        sendTrackingWithEvent(context, str, null, null);
    }

    public static void sendTrackingWithEvent(Context context, String str, String str2) {
        sendTrackingWithEvent(context, null, str, str2);
    }

    public static void sendTrackingWithEvent(Context context, String str, String str2, String str3) {
        String string = context.getSharedPreferences(AF_SHARED_PREF, 0).getString(REFERRER_PREF, "");
        long jQueued = queued();
        try {
            scheduler.schedule(new DataCollector(context, str, str2, str3, string, jQueued), 5L);
        } catch (RuntimeException e) {
            failed(jQueued, e);
            throw e;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/AppsFlyerLib$DataCollector.smali */
    private static final class DataCollector implements Runnable {
        private final Context context;
        private final String eventName;
        private final String eventValue;
        private final String key;
        private final String referrer;
        private final long request;

        DataCollector(Context context, String str, String str2, String str3, String str4, long j) {
            this.context = context;
            this.key = str;
            this.eventName = str2;
            this.eventValue = str3;
            this.referrer = str4;
            this.request = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppsFlyerLib.collect(this.context, this.key, this.eventName, this.eventValue, this.referrer, this.request);
        }
    }

    private static void putIfPresent(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void collect(Context context, String str, String str2, String str3, String str4, long j) {
        try {
            result(j, "collecting", 0, "");
            debugAction("collect data for server", "", context);
            String str5 = APPS_FLYER_USER + context.getPackageName();
            HashMap map = new HashMap();
            map.put("brand", Build.BRAND);
            map.put("device", Build.DEVICE);
            map.put("product", Build.PRODUCT);
            map.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
            map.put("model", Build.MODEL);
            map.put("deviceType", Build.TYPE);
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                putIfPresent(map, "channel", applicationInfo.metaData.getString("CHANNEL"));
            }
            putIfPresent(map, "appsflyerKey", str == null ? getProperty(AppsFlyerProperties.AF_KEY) : str);
            putIfPresent(map, "appUserId", getAppUserId());
            if (str2 != null && str3 != null) {
                map.put("eventName", str2);
                map.put("eventValue", str3);
            }
            putIfPresent(map, AppsFlyerProperties.APP_ID, getProperty(AppsFlyerProperties.APP_ID));
            String property = getProperty(AppsFlyerProperties.CURRENCY_CODE);
            if (property != null) {
                if (property.length() != 3) {
                    Log.w(LOG_TAG, "Appsflyer WARNING: currency code should be 3 characters!!! '" + property + "' is not a legal value.");
                }
                map.put("currency", property);
            }
            putIfPresent(map, "isUpdate", getProperty(AppsFlyerProperties.IS_UPDATE));
            putIfPresent(map, "fb", getAttributionId(context.getContentResolver()));
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            if (appsFlyerProperties.getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            }
            if (appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_IMEI, true)) {
                try {
                    putIfPresent(map, "imei", ((TelephonyManager) context.getSystemService("phone")).getDeviceId());
                } catch (Exception e) {
                }
            }
            if (appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, true)) {
                try {
                    putIfPresent(map, "android_id", Settings.Secure.getString(context.getContentResolver(), "android_id"));
                } catch (Exception e2) {
                }
            }
            try {
                putIfPresent(map, "uid", Installation.id(context));
            } catch (Exception e3) {
                Log.i(LOG_TAG, "could not get uid " + e3.getMessage());
            }
            try {
                map.put("lang", Locale.getDefault().getDisplayLanguage());
            } catch (Exception e4) {
            }
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                map.put("operator", telephonyManager.getSimOperatorName());
                map.put("carrier", telephonyManager.getNetworkOperatorName());
            } catch (Exception e5) {
            }
            try {
                map.put("network", getNetwork(context));
            } catch (Exception e6) {
                Log.i(LOG_TAG, "checking network error " + e6.getMessage());
            }
            if (appsFlyerProperties.getBoolean(AppsFlyerProperties.COLLECT_MAC, true)) {
                try {
                    putIfPresent(map, "mac", ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress());
                } catch (Exception e7) {
                }
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(INSTALL_UPDATE_DATE_FORMAT);
            try {
                map.put("installDate", simpleDateFormat.format(new Date(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime)));
            } catch (Exception e8) {
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                map.put("app_version_code", Integer.toString(packageInfo.versionCode));
                map.put("app_version_name", packageInfo.versionName);
                map.put("date1", simpleDateFormat.format(new Date(packageInfo.firstInstallTime)));
                map.put("date2", simpleDateFormat.format(new Date(packageInfo.lastUpdateTime)));
            } catch (PackageManager.NameNotFoundException e9) {
            } catch (NoSuchFieldError e10) {
            }
            new SimpleDateFormat("dd-MM-yyyy_hhmmZ").format(new Date(context.getFilesDir().lastModified()));
            if (str4.length() > 0) {
                map.put(REFERRER_PREF, str4);
            }
            scheduler.schedule(new SendToServerRunnable(str5, map, context.getApplicationContext(), j), 5000L);
        } catch (Throwable th) {
            failed(j, th);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/appsflyer/AppsFlyerLib$SendToServerRunnable.smali */
    private static final class SendToServerRunnable implements Runnable {
        private final WeakReference<Context> ctxReference;
        private final Map<String, String> params;
        private final long request;
        private final String urlString;

        SendToServerRunnable(String str, Map<String, String> map, Context context, long j) {
            this.urlString = str;
            this.params = map;
            this.ctxReference = new WeakReference<>(context);
            this.request = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zEquals;
            try {
                boolean z = false;
                AppsFlyerLib.result(this.request, "sending", 0, "");
                Context context = this.ctxReference.get();
                if (context == null) {
                    zEquals = false;
                } else {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(AppsFlyerLib.AF_SHARED_PREF, 0);
                    String string = sharedPreferences.getString(AppsFlyerLib.REFERRER_PREF, "");
                    if (string != null && string.length() > 0 && this.params.get(AppsFlyerLib.REFERRER_PREF) == null) {
                        this.params.put(AppsFlyerLib.REFERRER_PREF, string);
                    }
                    zEquals = "true".equals(sharedPreferences.getString(AppsFlyerLib.SENT_SUCCESSFULLY_PREF, ""));
                    this.params.put("counter", Integer.toString(sharedPreferences.getInt(AppsFlyerLib.AF_COUNTER_PREF, 1)));
                }
                Map<String, String> map = this.params;
                if (!zEquals) {
                    z = true;
                }
                map.put("isFirstCall", Boolean.toString(z));
                StringBuilder sb = new StringBuilder();
                for (String str : this.params.keySet()) {
                    if (sb.length() > 0) {
                        sb.append('&');
                    }
                    String str2 = this.params.get(str);
                    sb.append(str).append('=').append(str2 == null ? "" : URLEncoder.encode(str2, "UTF-8"));
                }
                Log.i(AppsFlyerLib.LOG_TAG, "url: " + this.urlString);
                AppsFlyerLib.debugAction("call server.", "\n" + this.urlString + "\nPOST:" + sb.toString(), context);
                try {
                    callServer(new URL(this.urlString), sb.toString());
                } catch (IOException e) {
                    if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.USE_HTTP_FALLBACK, true)) {
                        AppsFlyerLib.debugAction("https failed. trying http....", "", context);
                        callServer(new URL(this.urlString.replace("https:", "http:")), sb.toString());
                    } else {
                        Log.i(AppsFlyerLib.LOG_TAG, "failed to send requeset to server. " + e.getLocalizedMessage());
                        AppsFlyerLib.failed(this.request, e);
                    }
                }
            } catch (Throwable th) {
                AppsFlyerLib.failed(this.request, th);
            }
        }

        private void callServer(URL url, String str) throws IOException {
            Context context = this.ctxReference.get();
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Length", Integer.toString(str.getBytes().length));
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setDoOutput(true);
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                try {
                    outputStreamWriter.write(str);
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i(AppsFlyerLib.LOG_TAG, "response code: " + responseCode);
                    AppsFlyerLib.debugAction("response from server. status=", Integer.toString(responseCode), context);
                    if (responseCode != 200) {
                        AppsFlyerLib.result(this.request, "failed", responseCode, "HTTP " + responseCode);
                    } else {
                        if (this.ctxReference.get() != null) {
                            SharedPreferences sharedPreferences = context.getSharedPreferences(AppsFlyerLib.AF_SHARED_PREF, 0);
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString(AppsFlyerLib.SENT_SUCCESSFULLY_PREF, "true");
                            editorEdit.putInt(AppsFlyerLib.AF_COUNTER_PREF, sharedPreferences.getInt(AppsFlyerLib.AF_COUNTER_PREF, 1) + 1);
                            if (!editorEdit.commit()) {
                                AppsFlyerLib.result(this.request, "failed", responseCode, "Tracking accepted; preference commit failed");
                                httpURLConnection.disconnect();
                                return;
                            }
                        }
                        AppsFlyerLib.result(this.request, "succeeded", responseCode, "");
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    outputStreamWriter.close();
                    throw th;
                }
            } catch (Throwable th2) {
                httpURLConnection.disconnect();
                throw th2;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra(REFERRER_PREF);
        Log.i(LOG_TAG, "referrer=" + stringExtra);
        if (stringExtra != null) {
            debugAction("BroadcastReceiver got referrer: ", stringExtra, context);
            debugAction("onRecieve called. refferer=", stringExtra, context);
            context.getSharedPreferences(AF_SHARED_PREF, 0).edit().putString(REFERRER_PREF, stringExtra).commit();
            collect(context, "", null, null, stringExtra, queued());
        }
    }
}
