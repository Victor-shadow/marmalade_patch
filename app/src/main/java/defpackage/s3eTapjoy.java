package defpackage;

import android.app.Activity;
import android.content.Context;
import com.ideaworks3d.marmalade.LoaderAPI;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eTapjoy.smali */
public class s3eTapjoy {
    public static final int ERROR_NETWORK_ERROR = 5000;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_NO_CONTENT = 5001;
    private Class<?> awardType;
    private boolean closed;
    private Class<?> connectType;
    private Class<?> getType;
    private boolean isVideoAd;
    private Object listener;
    private Class<?> listenerType;
    private Constructor<?> placementConstructor;
    private Class<?> placementType;
    private String providerError;
    private Class<?> sdk;
    private Class<?> spendType;
    private Class<?> videoType;
    public String userID = "";
    private final Map<String, Object> tapjoyEvents = new HashMap();
    private final Map<String, Method> calls = new HashMap();

    public native void AwardTapPointsCallback(int i, int i2);

    public native void ConnectResultCallback(int i);

    public native void EventCallback(int i, String str, String str2, boolean z, boolean z2);

    public native void GetTapPointsCallback(int i, int i2);

    public native void PurchaseCallback(String str);

    public native void RewardCallback(String str, int i);

    public native void SpendTapPointsCallback(int i, int i2);

    public native void VideoAdCachedCallback();

    public native void VideoAdCompletedCallback();

    public native void VideoAdFailedCallback();

    public native void VideoAdHideCallback();

    public native void VideoAdShowCallback();

    public native void ViewClose();

    public s3eTapjoy() {
        this.providerError = "Tapjoy SDK unavailable";
        try {
            this.sdk = Class.forName("com.tapjoy.Tapjoy");
            this.placementType = Class.forName("com.tapjoy.TJPlacement");
            this.connectType = Class.forName("com.tapjoy.TJConnectListener");
            this.getType = Class.forName("com.tapjoy.TJGetCurrencyBalanceListener");
            this.spendType = Class.forName("com.tapjoy.TJSpendCurrencyListener");
            this.awardType = Class.forName("com.tapjoy.TJAwardCurrencyListener");
            this.videoType = Class.forName("com.tapjoy.TJVideoListener");
            this.listenerType = Class.forName("com.tapjoy.TJPlacementListener");
            cache("setUserConsent", String.class);
            cache("subjectToGDPR", Boolean.TYPE);
            cache("connect", Context.class, String.class, Hashtable.class, this.connectType);
            cache("setDebugEnabled", Boolean.TYPE);
            cache("setVideoListener", this.videoType);
            cache("getCurrencyBalance", this.getType);
            cache("spendCurrency", Integer.TYPE, this.spendType);
            cache("awardCurrency", Integer.TYPE, this.awardType);
            cache("actionComplete", String.class);
            cache("setUserLevel", Integer.TYPE);
            cache("setUserCohortVariable", Integer.TYPE, String.class);
            cache("setGcmSender", String.class);
            cache("setUserID", String.class);
            cache("isConnected", new Class[0]);
            cache("onActivityStart", Activity.class);
            cache("onActivityStop", Activity.class);
            cache("trackPurchase", String.class, String.class, String.class, String.class);
            this.placementConstructor = this.placementType.getConstructor(Context.class, String.class, this.listenerType);
            this.placementType.getMethod("requestContent", new Class[0]);
            this.placementType.getMethod("showContent", new Class[0]);
            this.placementType.getMethod("getName", new Class[0]);
            this.listener = Proxy.newProxyInstance(this.sdk.getClassLoader(), new Class[]{this.connectType, this.getType, this.spendType, this.awardType, this.videoType, this.listenerType}, new InvocationHandler() { // from class: s3eTapjoy.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (method.getDeclaringClass() == Object.class) {
                        if (method.getName().equals("equals")) {
                            return obj == objArr[0];
                        }
                        return method.getName().equals("hashCode") ? Integer.valueOf(System.identityHashCode(obj)) : "s3eTapjoy provider listener";
                    }
                    synchronized (s3eTapjoy.this) {
                        if (!s3eTapjoy.this.closed) {
                            s3eTapjoy.this.delivered(method.getName(), objArr);
                        }
                    }
                    return null;
                }
            });
            this.providerError = "";
        } catch (Exception e) {
            unavailable(e);
        } catch (LinkageError e2) {
            unavailable(e2);
        }
    }

    private void cache(String str, Class<?>... clsArr) throws Exception {
        this.calls.put(str, this.sdk.getMethod(str, clsArr));
    }

    private void unavailable(Throwable th) {
        this.providerError = String.valueOf(th.getClass().getSimpleName()) + ": " + String.valueOf(th.getMessage());
        this.listener = null;
    }

    public synchronized int TapjoyBridgeReady() {
        return (this.closed || this.listener == null || LoaderAPI.getActivity() == null) ? 1 : 0;
    }

    public synchronized String TapjoyBridgeError() {
        return this.providerError;
    }

    private Object actual(String str, Object... objArr) throws Exception {
        Method method = this.calls.get(str);
        if (method == null) {
            throw new IllegalStateException("Missing Tapjoy method: " + str);
        }
        return method.invoke(null, objArr);
    }

    private int invoke(String str, Object... objArr) {
        if (TapjoyBridgeReady() != 0) {
            return 1;
        }
        try {
            actual(str, objArr);
            return 0;
        } catch (Exception e) {
            this.providerError = e.toString();
            return 1;
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyBridgeClose() {
        if (this.closed && this.listener == null) {
            return 0;
        }
        this.closed = true;
        try {
            if (this.listener != null) {
                actual("setVideoListener", new Object[1]);
            }
            this.tapjoyEvents.clear();
            this.listener = null;
            return 0;
        } catch (Exception e) {
            this.providerError = e.toString();
            return 1;
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyRequestConnect(String str, String str2) {
        if (TapjoyBridgeReady() != 0 || str2 == null) {
            return 1;
        }
        try {
            try {
                actual("setUserConsent", "1");
                actual("subjectToGDPR", true);
                Hashtable hashtable = new Hashtable();
                hashtable.put("TJC_OPTION_ENABLE_LOGGING", "true");
                hashtable.put("TJC_OPTION_USER_ID", this.userID);
                actual("connect", LoaderAPI.getActivity(), str2, hashtable, this.listener);
                actual("setDebugEnabled", false);
                return 0;
            } catch (Exception e) {
                this.providerError = e.toString();
                return 1;
            }
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyGetTapPoints() {
        return invoke("getCurrencyBalance", this.listener);
    }

    public synchronized int TapjoySpendTapPoints(int i) {
        return invoke("spendCurrency", Integer.valueOf(i), this.listener);
    }

    public synchronized int TapjoyAwardTapPoints(int i) {
        return invoke("awardCurrency", Integer.valueOf(i), this.listener);
    }

    public synchronized int TapjoyActionComplete(String str) {
        return invoke("actionComplete", str);
    }

    public synchronized int TapjoySetUserLevel(int i) {
        return invoke("setUserLevel", Integer.valueOf(i));
    }

    public synchronized int TapjoySetUserCohortVariable(int i, String str) {
        return invoke("setUserCohortVariable", Integer.valueOf(i), str);
    }

    public synchronized int TapjoySetGCMSenderId(String str) {
        return invoke("setGcmSender", str);
    }

    public synchronized int TapjoySetUserId(String str) {
        this.userID = str;
        return invoke("setUserID", str);
    }

    public synchronized int TapjoyCacheVideoAd() {
        this.isVideoAd = true;
        return invoke("setVideoListener", this.listener);
    }

    public synchronized int TapjoyShowVideoAd() {
        this.isVideoAd = true;
        return TapjoyBridgeReady();
    }

    public synchronized int TapjoyShowOffers() {
        return TapjoyBridgeReady();
    }

    public synchronized int TapjoySetCurrencyMultiplier() {
        return TapjoyBridgeReady();
    }

    public synchronized int TapjoyGetCurrencyMultiplier() {
        return 0;
    }

    public synchronized int TapjoyShowDefaultEarnedCurrencyAlert() {
        return TapjoyBridgeReady();
    }

    public synchronized int TapjoyRegisterCloseViewCallback() {
        return TapjoyBridgeReady();
    }

    public synchronized int TapjoyEventSend(String str) {
        if (TapjoyBridgeReady() != 0 || str == null) {
            return 1;
        }
        try {
            try {
                Object objNewInstance = this.placementConstructor.newInstance(LoaderAPI.getActivity(), str, this.listener);
                this.tapjoyEvents.put(str, objNewInstance);
                this.placementType.getMethod("requestContent", new Class[0]).invoke(objNewInstance, new Object[0]);
                return 0;
            } catch (Exception e) {
                this.providerError = e.toString();
                return 1;
            }
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyEventShow(String str) {
        if (TapjoyBridgeReady() != 0) {
            return 1;
        }
        try {
            Object obj = this.tapjoyEvents.get(str);
            if (obj != null) {
                this.placementType.getMethod("showContent", new Class[0]).invoke(obj, new Object[0]);
            }
            return 0;
        } catch (Exception e) {
            this.providerError = e.toString();
            return 1;
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyStartSession() {
        if (TapjoyBridgeReady() != 0) {
            return 1;
        }
        try {
            if (Boolean.TRUE.equals(actual("isConnected", new Object[0]))) {
                actual("onActivityStart", LoaderAPI.getActivity());
            }
            return 0;
        } catch (Exception e) {
            this.providerError = e.toString();
            return 1;
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    public synchronized int TapjoyEndSession() {
        return invoke("onActivityStop", LoaderAPI.getActivity());
    }

    public synchronized int TapjoyTrackPurchase(String str, String str2, float f) {
        if (TapjoyBridgeReady() != 0) {
            return 1;
        }
        try {
            String string = new JSONObject(str).getString("productId");
            Class<?> cls = Class.forName("com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling");
            Object obj = cls.getField("mHelper").get(null);
            if (obj == null) {
                return 1;
            }
            Object objInvoke = cls.getMethod("tapjoySkuDetails", String.class).invoke(obj, string);
            if (!(objInvoke instanceof String)) {
                return 1;
            }
            actual("trackPurchase", objInvoke, str, str2, null);
            return 0;
        } catch (Exception e) {
            this.providerError = e.toString();
            return 1;
        } catch (LinkageError e2) {
            this.providerError = e2.toString();
            return 1;
        }
    }

    private String name(Object obj) throws Exception {
        return (String) this.placementType.getMethod("getName", new Class[0]).invoke(obj, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delivered(String str, Object[] objArr) throws Exception {
        if (!str.equals("onConnectSuccess")) {
            if (!str.equals("onConnectFailure")) {
                if (!str.equals("onGetCurrencyBalanceResponse")) {
                    if (!str.equals("onGetCurrencyBalanceResponseFailure")) {
                        if (!str.equals("onSpendCurrencyResponse")) {
                            if (!str.equals("onAwardCurrencyResponse")) {
                                if (!str.equals("onAwardCurrencyResponseFailure")) {
                                    if (!str.equals("onVideoComplete")) {
                                        if (!str.equals("onVideoError")) {
                                            if (!str.equals("onVideoStart")) {
                                                if (!str.equals("onContentDismiss")) {
                                                    if (!str.equals("onContentShow")) {
                                                        if (!str.equals("onContentReady")) {
                                                            if (!str.equals("onRequestSuccess")) {
                                                                if (str.equals("onRequestFailure")) {
                                                                    EventCallback(5, name(objArr[0]), (String) objArr[1].getClass().getField("message").get(objArr[1]), false, false);
                                                                    return;
                                                                } else {
                                                                    if (!str.equals("onRewardRequest")) {
                                                                        if (str.equals("onPurchaseRequest")) {
                                                                            PurchaseCallback((String) objArr[2]);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    RewardCallback((String) objArr[2], ((Integer) objArr[3]).intValue());
                                                                    return;
                                                                }
                                                            }
                                                            EventCallback(4, name(objArr[0]), "", false, false);
                                                            return;
                                                        }
                                                        EventCallback(2, name(objArr[0]), "", true, false);
                                                        return;
                                                    }
                                                    EventCallback(1, name(objArr[0]), "", false, false);
                                                    return;
                                                }
                                                EventCallback(0, name(objArr[0]), "", false, false);
                                                return;
                                            }
                                            VideoAdShowCallback();
                                            return;
                                        }
                                        VideoAdFailedCallback();
                                        return;
                                    }
                                    VideoAdCompletedCallback();
                                    return;
                                }
                                AwardTapPointsCallback(0, ERROR_NETWORK_ERROR);
                                return;
                            }
                            AwardTapPointsCallback(((Integer) objArr[1]).intValue(), 0);
                            return;
                        }
                        SpendTapPointsCallback(((Integer) objArr[1]).intValue(), 0);
                        return;
                    }
                    GetTapPointsCallback(0, ERROR_NETWORK_ERROR);
                    return;
                }
                GetTapPointsCallback(((Integer) objArr[1]).intValue(), 0);
                return;
            }
            ConnectResultCallback(1);
            return;
        }
        actual("setVideoListener", this.listener);
        ConnectResultCallback(0);
    }

    public synchronized void getSpendPointsResponseFailed(String str) {
        if (!this.closed) {
            SpendTapPointsCallback(0, ERROR_NETWORK_ERROR);
        }
    }

    public synchronized void getFullScreenAdResponse() {
        if (!this.closed) {
            VideoAdCachedCallback();
        }
    }

    public synchronized void getFullScreenAdResponseFailed(int i) {
        if (this.closed) {
            return;
        }
        this.isVideoAd = false;
        if (invoke("setVideoListener", new Object[1]) == 0) {
            VideoAdFailedCallback();
        }
    }
}
