package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ideaworks3d.marmalade.LoaderAPI;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook.smali */
public final class s3eFacebook {
    private static final String REDIRECT = "fbconnect://success";
    private Session activeSession;
    private final Handler ui = new Handler(Looper.getMainLooper());

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$WebCompletion.smali */
    private interface WebCompletion {
        void finished(String str, boolean z);
    }

    public native void nativeDialogCallback(Object obj, boolean z);

    public native void nativeLoginCallback(Object obj, boolean z);

    public native void nativeReauthorizeCallback(Object obj, boolean z);

    public native void nativeRequestCallback(Object obj, boolean z);

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$Session.smali */
    private static final class Session {
        final String appId;
        boolean closed;
        String[] permissions = new String[0];
        final SharedPreferences preferences;
        String token;

        Session(String str) {
            this.appId = str;
            SharedPreferences sharedPreferences = LoaderAPI.getActivity().getSharedPreferences("s3eFacebook." + str, 0);
            this.preferences = sharedPreferences;
            this.token = sharedPreferences.getString("access_token", "");
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$Operation.smali */
    private static class Operation {
        volatile boolean complete;
        volatile boolean deleted;
        volatile boolean error;
        int errorCode;
        final String path;
        Object response;
        final Session session;
        final Map<String, String> parameters = new LinkedHashMap();
        String errorMessage = "";
        String url = "";
        String raw = "";

        Operation(Session session, String str) {
            this.session = session;
            this.path = str;
        }

        void fail(int i, String str) {
            this.error = true;
            this.errorCode = i;
            this.errorMessage = str;
            this.complete = true;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$Request.smali */
    private static final class Request extends Operation {
        final String method;

        Request(Session session, String str, String str2) {
            super(session, str);
            this.method = str2 == null ? "GET" : str2.toUpperCase(Locale.US);
        }
    }

    public Object s3eFBInit(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return new Session(str);
    }

    public int s3eFBTerminate(Object obj) {
        if (!(obj instanceof Session)) {
            return 1;
        }
        Session session = (Session) obj;
        session.closed = true;
        if (this.activeSession == session) {
            this.activeSession = null;
            return 0;
        }
        return 0;
    }

    public boolean s3eFBSession_LoggedIn(Object obj) {
        if (!(obj instanceof Session)) {
            return false;
        }
        Session session = (Session) obj;
        return (session.closed || session.token.length() == 0) ? false : true;
    }

    public boolean s3eFBSession_IsActive(Object obj) {
        return (obj instanceof Session) && obj == this.activeSession && !((Session) obj).closed;
    }

    public String[] s3eFBSession_GetPermissions(Object obj) {
        return obj instanceof Session ? (String[]) ((Session) obj).permissions.clone() : new String[0];
    }

    public String s3eFBSession_AccessToken(Object obj) {
        if (s3eFBSession_LoggedIn(obj)) {
            return ((Session) obj).token;
        }
        return null;
    }

    public int s3eFBSession_Close(Object obj, int i) {
        if (!(obj instanceof Session)) {
            return 1;
        }
        Session session = (Session) obj;
        session.closed = true;
        if (i == 1) {
            session.token = "";
            session.preferences.edit().clear().apply();
        }
        if (this.activeSession == session) {
            this.activeSession = null;
            return 0;
        }
        return 0;
    }

    public int s3eFBSession_Login(Object obj, String[] strArr, int i) {
        boolean z = true;
        if (i != 1 && i != 3) {
            z = false;
        }
        return login(obj, strArr, false, z);
    }

    public int s3eFBSession_Reauthorize(Object obj, String[] strArr, boolean z, int i) {
        return login(obj, strArr, true, !s3eFBSession_LoggedIn(obj));
    }

    private int login(Object obj, String[] strArr, final boolean z, boolean z2) {
        if (!(obj instanceof Session)) {
            return 1;
        }
        final Session session = (Session) obj;
        session.closed = false;
        session.permissions = strArr == null ? new String[0] : (String[]) strArr.clone();
        this.activeSession = session;
        if (z2) {
            this.ui.post(new Runnable() { // from class: s3eFacebook.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!session.closed) {
                        if (z) {
                            s3eFacebook.this.nativeReauthorizeCallback(session, false);
                        } else {
                            s3eFacebook.this.nativeLoginCallback(session, false);
                        }
                    }
                }
            });
            return 0;
        }
        final String string = Uri.parse("https://www.facebook.com/dialog/oauth").buildUpon().appendQueryParameter("client_id", session.appId).appendQueryParameter("redirect_uri", REDIRECT).appendQueryParameter("response_type", "token").appendQueryParameter("scope", TextUtils.join(",", session.permissions)).build().toString();
        this.ui.post(new Runnable() { // from class: s3eFacebook.2
            @Override // java.lang.Runnable
            public void run() {
                s3eFacebook s3efacebook = s3eFacebook.this;
                String str = string;
                final Session session2 = session;
                final boolean z3 = z;
                s3efacebook.showWeb(str, new WebCompletion() { // from class: s3eFacebook.2.1
                    @Override // s3eFacebook.WebCompletion
                    public void finished(String str2, boolean z4) {
                        if (session2.closed) {
                            return;
                        }
                        String fragment = Uri.parse(str2).getFragment();
                        String queryParameter = fragment == null ? null : Uri.parse("https://callback/?" + fragment).getQueryParameter("access_token");
                        boolean z5 = (!z4 || queryParameter == null || queryParameter.length() == 0) ? false : true;
                        if (z5) {
                            session2.token = queryParameter;
                            session2.preferences.edit().putString("access_token", queryParameter).apply();
                        }
                        if (z3) {
                            s3eFacebook.this.nativeReauthorizeCallback(session2, z5);
                        } else {
                            s3eFacebook.this.nativeLoginCallback(session2, z5);
                        }
                    }
                });
            }
        });
        return 0;
    }

    public Object s3eFBDialog_WithAction(Object obj, String str) {
        if (!(obj instanceof Session) || str == null) {
            return null;
        }
        return new Operation((Session) obj, str);
    }

    public int s3eFBDialog_Delete(Object obj) {
        return delete(obj);
    }

    public int s3eFBDialog_AddParamString(Object obj, String str, String str2) {
        return parameter(obj, str, str2);
    }

    public int s3eFBDialog_AddParamNumber(Object obj, String str, long j) {
        return parameter(obj, str, Long.toString(j));
    }

    public int s3eFBDialog_Show(Object obj) {
        if (!(obj instanceof Operation) || (obj instanceof Request)) {
            return 1;
        }
        final Operation operation = (Operation) obj;
        Uri.Builder builderAppendQueryParameter = Uri.parse("https://www.facebook.com/dialog/").buildUpon().appendPath(operation.path).appendQueryParameter("app_id", operation.session.appId).appendQueryParameter("redirect_uri", REDIRECT);
        for (Map.Entry<String, String> entry : operation.parameters.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        final String string = builderAppendQueryParameter.build().toString();
        this.ui.post(new Runnable() { // from class: s3eFacebook.3
            @Override // java.lang.Runnable
            public void run() {
                s3eFacebook s3efacebook = s3eFacebook.this;
                String str = string;
                final Operation operation2 = operation;
                s3efacebook.showWeb(str, new WebCompletion() { // from class: s3eFacebook.3.1
                    @Override // s3eFacebook.WebCompletion
                    public void finished(String str2, boolean z) {
                        if (operation2.deleted || operation2.session.closed) {
                            return;
                        }
                        operation2.url = str2;
                        operation2.complete = true;
                        if (!z) {
                            operation2.fail(-1, "Canceled or unavailable");
                        }
                        s3eFacebook.this.nativeDialogCallback(operation2, z);
                    }
                });
            }
        });
        return 0;
    }

    public boolean s3eFBDialog_Error(Object obj) {
        return !(obj instanceof Operation) || ((Operation) obj).error;
    }

    public int s3eFBDialog_ErrorCode(Object obj) {
        if (obj instanceof Operation) {
            return ((Operation) obj).errorCode;
        }
        return -1;
    }

    public String s3eFBDialog_ErrorString(Object obj) {
        return obj instanceof Operation ? ((Operation) obj).errorMessage : "Invalid operation";
    }

    public boolean s3eFBDialog_Complete(Object obj) {
        return (obj instanceof Operation) && ((Operation) obj).complete;
    }

    public String s3eFBDialog_DidNotCompleteWithUrl(Object obj) {
        if (obj instanceof Operation) {
            return ((Operation) obj).url;
        }
        return null;
    }

    public String s3eFBDialog_DidCompleteWithUrl(Object obj, String str) {
        if (!(obj instanceof Operation) || str == null) {
            return null;
        }
        return Uri.parse(((Operation) obj).url).getQueryParameter(str);
    }

    public Object s3eFBRequest_WithMethodName(Object obj, String str, String str2) {
        if (!(obj instanceof Session) || str == null) {
            return null;
        }
        return new Request((Session) obj, "https://api.facebook.com/method/" + str, str2);
    }

    public Object s3eFBRequest_WithGraphPath(Object obj, String str, String str2) {
        if (!(obj instanceof Session) || str == null) {
            return null;
        }
        return new Request((Session) obj, "https://graph.facebook.com/" + str, str2);
    }

    public Object s3eFBRequest_WithURL(Object obj, String str, String str2) {
        if (!(obj instanceof Session) || str == null) {
            return null;
        }
        return new Request((Session) obj, str, str2);
    }

    public int s3eFBRequest_Delete(Object obj) {
        return delete(obj);
    }

    public int s3eFBRequest_AddParamString(Object obj, String str, String str2) {
        return parameter(obj, str, str2);
    }

    public int s3eFBRequest_AddParamNumber(Object obj, String str, long j) {
        return parameter(obj, str, Long.toString(j));
    }

    private int delete(Object obj) {
        if (!(obj instanceof Operation)) {
            return 1;
        }
        ((Operation) obj).deleted = true;
        return 0;
    }

    private int parameter(Object obj, String str, String str2) {
        if (!(obj instanceof Operation) || str == null || str2 == null) {
            return 1;
        }
        Operation operation = (Operation) obj;
        if (operation.deleted) {
            return 1;
        }
        operation.parameters.put(str, str2);
        return 0;
    }

    public int s3eFBRequest_Send(Object obj) {
        if (!(obj instanceof Request)) {
            return 1;
        }
        final Request request = (Request) obj;
        if (request.deleted) {
            return 1;
        }
        new Thread(new Runnable() { // from class: s3eFacebook.4
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                HttpURLConnection httpURLConnection = null;
                HttpURLConnection httpURLConnection2 = null;
                try {
                    try {
                        URL url = new URL(request.path);
                        if (!"https".equals(url.getProtocol())) {
                            throw new IOException("HTTPS required");
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(request.parameters);
                        if ((url.getHost().equals("facebook.com") || url.getHost().endsWith(".facebook.com")) && request.session.token.length() != 0) {
                            linkedHashMap.put("access_token", request.session.token);
                        }
                        StringBuilder sb = new StringBuilder();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            if (sb.length() != 0) {
                                sb.append('&');
                            }
                            sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8")).append('=').append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                        }
                        boolean zEquals = "POST".equals(request.method);
                        if (!zEquals && sb.length() != 0) {
                            url = new URL(String.valueOf(request.path) + (request.path.contains("?") ? "&" : "?") + ((Object) sb));
                        }
                        HttpURLConnection httpURLConnection3 = (HttpURLConnection) url.openConnection();
                        try {
                            httpURLConnection3.setConnectTimeout(s3eTapjoy.ERROR_NETWORK_ERROR);
                            httpURLConnection3.setReadTimeout(s3eTapjoy.ERROR_NETWORK_ERROR);
                            httpURLConnection3.setInstanceFollowRedirects(false);
                            httpURLConnection3.setRequestMethod(request.method);
                            if (zEquals) {
                                httpURLConnection3.setDoOutput(true);
                                httpURLConnection3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                                OutputStream outputStream = httpURLConnection3.getOutputStream();
                                try {
                                    outputStream.write(sb.toString().getBytes("UTF-8"));
                                    outputStream.close();
                                } catch (Throwable th) {
                                    outputStream.close();
                                    throw th;
                                }
                            }
                            int responseCode = httpURLConnection3.getResponseCode();
                            InputStream inputStream = responseCode < 400 ? httpURLConnection3.getInputStream() : httpURLConnection3.getErrorStream();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            if (inputStream != null) {
                                try {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i = inputStream.read(bArr);
                                        if (i != -1) {
                                            if (byteArrayOutputStream.size() + i > 4194304) {
                                                throw new IOException("Response too large");
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i);
                                        } else {
                                            inputStream.close();
                                            break;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    inputStream.close();
                                    throw th2;
                                }
                            }
                            request.raw = byteArrayOutputStream.toString("UTF-8");
                            request.response = new JSONTokener(request.raw).nextValue();
                            JSONObject jSONObjectOptJSONObject = request.response instanceof JSONObject ? ((JSONObject) request.response).optJSONObject("error") : null;
                            if (responseCode >= 400 || jSONObjectOptJSONObject != null) {
                                Request request2 = request;
                                if (jSONObjectOptJSONObject != null) {
                                    responseCode = jSONObjectOptJSONObject.optInt("code", responseCode);
                                }
                                request2.fail(responseCode, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message", "Request failed") : "Request failed");
                            }
                            request.complete = true;
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                        } catch (Exception e) {
                            httpURLConnection2 = httpURLConnection3;
                            e = e;
                            request.fail(-1, e.getMessage() == null ? "Request unavailable" : e.getMessage());
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (Throwable th3) {
                            httpURLConnection = httpURLConnection3;
                            th = th3;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                        Handler handler = s3eFacebook.this.ui;
                        final Request request3 = request;
                        handler.post(new Runnable() { // from class: s3eFacebook.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!request3.deleted && !request3.session.closed) {
                                    s3eFacebook s3efacebook = s3eFacebook.this;
                                    Request request4 = request3;
                                    s3efacebook.nativeRequestCallback(request4, !request4.error);
                                }
                            }
                        });
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }, "FacebookRequest").start();
        return 0;
    }

    public boolean s3eFBRequest_Error(Object obj) {
        return s3eFBDialog_Error(obj);
    }

    public int s3eFBRequest_ErrorCode(Object obj) {
        return s3eFBDialog_ErrorCode(obj);
    }

    public String s3eFBRequest_ErrorString(Object obj) {
        return s3eFBDialog_ErrorString(obj);
    }

    public boolean s3eFBRequest_Complete(Object obj) {
        return s3eFBDialog_Complete(obj);
    }

    public String s3eFBRequest_ResponseRaw(Object obj) {
        if (obj instanceof Request) {
            return ((Request) obj).raw;
        }
        return null;
    }

    private Object response(Object obj) {
        if (obj instanceof Request) {
            return ((Request) obj).response;
        }
        return null;
    }

    public int s3eFBRequest_ResponseType(Object obj) {
        Object objResponse = response(obj);
        if (objResponse instanceof String) {
            return 0;
        }
        if (objResponse instanceof Number) {
            return 1;
        }
        if (objResponse instanceof JSONArray) {
            return 2;
        }
        return objResponse instanceof JSONObject ? 3 : 4;
    }

    public String s3eFBRequest_ResponseAsString(Object obj) {
        Object objResponse = response(obj);
        if (objResponse == null) {
            return null;
        }
        return objResponse.toString();
    }

    public long s3eFBRequest_ResponseAsNumber(Object obj) {
        Object objResponse = response(obj);
        if (objResponse instanceof Number) {
            return ((Number) objResponse).longValue();
        }
        return 0L;
    }

    public int s3eFBRequest_ResponseArrayCount(Object obj) {
        Object objResponse = response(obj);
        if (objResponse instanceof JSONArray) {
            return ((JSONArray) objResponse).length();
        }
        return 0;
    }

    public String s3eFBRequest_ResponseArrayItemAsString(Object obj, int i) {
        Object objResponse = response(obj);
        if (objResponse instanceof JSONArray) {
            return ((JSONArray) objResponse).optString(i, null);
        }
        return null;
    }

    public boolean s3eFBRequest_ResponseDictionaryContainsItem(Object obj, String str) {
        Object objResponse = response(obj);
        return (objResponse instanceof JSONObject) && ((JSONObject) objResponse).has(str);
    }

    public String s3eFBRequest_ResponseDictionaryItemAsString(Object obj, String str) {
        Object objResponse = response(obj);
        if (objResponse instanceof JSONObject) {
            return ((JSONObject) objResponse).optString(str, null);
        }
        return null;
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$BrowserClient.smali */
    private static class BrowserClient extends WebViewClient {
        final WebView browser;
        final WebCompletion completion;
        final Dialog dialog;
        boolean finished;

        BrowserClient(Dialog dialog, WebView webView, WebCompletion webCompletion) {
            this.dialog = dialog;
            this.browser = webView;
            this.completion = webCompletion;
        }

        final void finish(String str, boolean z, boolean z2) {
            if (this.finished) {
                return;
            }
            this.finished = true;
            if (!z2) {
                this.browser.stopLoading();
            }
            ViewParent parent = this.browser.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.browser);
            }
            this.dialog.setOnCancelListener(null);
            this.dialog.dismiss();
            try {
                this.completion.finished(str, z);
            } finally {
                this.browser.destroy();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            if ("fbconnect".equals(uri.getScheme())) {
                finish(str, "success".equals(uri.getHost()) && uri.getQueryParameter("error") == null, false);
                return true;
            }
            return !"https".equals(uri.getScheme());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            finish(str2, false, false);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
            finish("", false, false);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eFacebook$BrowserClientApi26.smali */
    private static final class BrowserClientApi26 extends BrowserClient {
        BrowserClientApi26(Dialog dialog, WebView webView, WebCompletion webCompletion) {
            super(dialog, webView, webCompletion);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("s3eFacebook", "Web renderer exited; request failed");
            finish("", false, true);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWeb(String str, WebCompletion webCompletion) {
        if (LoaderAPI.getActivity() == null || LoaderAPI.getActivity().isFinishing()) {
            webCompletion.finished("", false);
            return;
        }
        Dialog dialog = new Dialog(LoaderAPI.getActivity());
        WebView webView = new WebView(LoaderAPI.getActivity());
        final BrowserClient browserClientApi26 = Build.VERSION.SDK_INT >= 26 ? new BrowserClientApi26(dialog, webView, webCompletion) : new BrowserClient(dialog, webView, webCompletion);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(browserClientApi26);
        dialog.setContentView(webView);
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: s3eFacebook.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                browserClientApi26.finish("", false, false);
            }
        });
        dialog.show();
        dialog.getWindow().setLayout(-1, -1);
        webView.loadUrl(str);
    }
}
