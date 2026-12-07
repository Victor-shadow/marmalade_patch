package com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling.smali */
public class s3eAndroidGooglePlayBilling {
    private static final String NOT_AVAILABLE = "Android Market Billing is not available, did you call s3eAndroidGooglePlayBillingStart?";
    private static final String TAG = "s3eAndroidGooglePlayBilling";
    private static final String UPDATED = "com.android.vending.billing.PURCHASES_UPDATED";
    public static s3eAndroidGooglePlayBilling mHelper;
    public static boolean m_SendRequest;
    private volatile boolean available;
    private boolean bound;
    private ServiceConnection connection;
    private Context context;
    private volatile int generation;
    private String publicKey;
    private PurchaseProxy purchaseActivity;
    private String purchaseType;
    private boolean receiverRegistered;
    private volatile BillingService service;
    private volatile boolean subscriptionsSupported;
    private ExecutorService worker;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (s3eAndroidGooglePlayBilling.UPDATED.equals(intent.getAction())) {
                try {
                    s3eAndroidGooglePlayBilling.native_PROMO_CODES_CALLBACK();
                } catch (UnsatisfiedLinkError e) {
                    Log.v(s3eAndroidGooglePlayBilling.TAG, "No native promo handler", e);
                }
            }
        }
    };

    public static native void native_CONSUME_CALLBACK(int i, String str);

    public static native void native_LIST_PRODUCTS_CALLBACK(int i, String str, S3eBillingItemInfo[] s3eBillingItemInfoArr);

    public static native void native_PROMO_CODES_CALLBACK();

    public static native void native_PURCHASE_CALLBACK(int i, String str, S3eBillingPurchase s3eBillingPurchase);

    public static native void native_RESTORE_CALLBACK(int i, String str, S3eBillingPurchase[] s3eBillingPurchaseArr);

    public int s3eAndroidGooglePlayBillingStart(String str) {
        if (str == null) {
            return 1;
        }
        s3eAndroidGooglePlayBillingStop();
        LoaderActivity activity = LoaderAPI.getActivity();
        this.context = activity;
        if (activity == null) {
            return 1;
        }
        this.worker = Executors.newSingleThreadExecutor();
        this.publicKey = str;
        mHelper = this;
        this.connection = new AnonymousClass2(this.generation, this.context.getPackageName());
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        try {
            if (!this.context.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
                this.bound = this.context.bindService(intent, this.connection, 1);
            }
            if (!this.bound) {
                Log.d(TAG, "Billing service unavailable on device.");
            }
            this.context.sendBroadcast(new Intent(UPDATED).setPackage(this.context.getPackageName()));
            this.context.registerReceiver(this.receiver, new IntentFilter(UPDATED));
            this.receiverRegistered = true;
        } catch (RuntimeException e) {
            Log.d(TAG, "Billing service setup failed", e);
        }
        return 0;
    }

    /* JADX INFO: renamed from: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling$2, reason: invalid class name */
    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling$2.smali */
    class AnonymousClass2 implements ServiceConnection {
        private final /* synthetic */ int val$epoch;
        private final /* synthetic */ String val$packageName;

        AnonymousClass2(int i, String str) {
            this.val$epoch = i;
            this.val$packageName = str;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (this.val$epoch != s3eAndroidGooglePlayBilling.this.generation) {
                return;
            }
            final BillingService billingService = new BillingService(iBinder);
            s3eAndroidGooglePlayBilling.this.service = billingService;
            ExecutorService executorService = s3eAndroidGooglePlayBilling.this.worker;
            final String str = this.val$packageName;
            final int i = this.val$epoch;
            executorService.execute(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.2.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final int iIsBillingSupported = billingService.isBillingSupported(str, "inapp");
                        final boolean z = iIsBillingSupported == 0 && billingService.isBillingSupported(str, "subs") == 0;
                        Handler handler = s3eAndroidGooglePlayBilling.this.main;
                        final int i2 = i;
                        handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (i2 != s3eAndroidGooglePlayBilling.this.generation) {
                                    return;
                                }
                                s3eAndroidGooglePlayBilling.this.available = iIsBillingSupported == 0;
                                s3eAndroidGooglePlayBilling.this.subscriptionsSupported = z;
                                if (!s3eAndroidGooglePlayBilling.this.available) {
                                    Log.d(s3eAndroidGooglePlayBilling.TAG, "Problem setting up in-app billing: " + BillingResponse.description(iIsBillingSupported));
                                }
                            }
                        });
                    } catch (RemoteException e) {
                        if (i == s3eAndroidGooglePlayBilling.this.generation) {
                            s3eAndroidGooglePlayBilling.this.available = false;
                            s3eAndroidGooglePlayBilling.this.service = null;
                        }
                        Log.d(s3eAndroidGooglePlayBilling.TAG, "Remote exception during billing setup", e);
                    }
                }
            });
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (this.val$epoch == s3eAndroidGooglePlayBilling.this.generation) {
                s3eAndroidGooglePlayBilling.this.available = false;
                s3eAndroidGooglePlayBilling.this.service = null;
            }
        }
    }

    public void s3eAndroidGooglePlayBillingStop() {
        ServiceConnection serviceConnection;
        this.generation++;
        this.available = false;
        this.subscriptionsSupported = false;
        this.service = null;
        ExecutorService executorService = this.worker;
        if (executorService != null) {
            executorService.shutdownNow();
            this.worker = null;
        }
        Context context = this.context;
        if (context != null && this.bound && (serviceConnection = this.connection) != null) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException e) {
                Log.d(TAG, "Billing service already unbound", e);
            }
        }
        Context context2 = this.context;
        if (context2 != null && this.receiverRegistered) {
            try {
                context2.unregisterReceiver(this.receiver);
            } catch (IllegalArgumentException e2) {
                Log.d(TAG, "Billing receiver already unregistered", e2);
            }
        }
        this.bound = false;
        this.receiverRegistered = false;
        this.connection = null;
        this.purchaseActivity = null;
        this.purchaseType = null;
        m_SendRequest = false;
        if (mHelper == this) {
            mHelper = null;
        }
    }

    public int s3eAndroidGooglePlayBillingIsSupported() {
        return !this.available ? 1 : 0;
    }

    public void s3eAndroidGooglePlayBillingRequestPurchase(String str, boolean z, String str2) {
        if (!this.available || this.service == null) {
            purchaseResult(new BillingResponse(3, NOT_AVAILABLE), null);
            return;
        }
        m_SendRequest = true;
        Intent intent = new Intent(LoaderAPI.getActivity(), (Class<?>) PurchaseProxy.class);
        intent.putExtra("productID", str);
        intent.putExtra("inApp", z);
        intent.putExtra("developerPayLoad", str2);
        try {
            LoaderAPI.getActivity().startActivity(intent);
        } catch (RuntimeException e) {
            m_SendRequest = false;
            purchaseResult(new BillingResponse(-1004, "Failed to launch purchase activity"), null);
        }
    }

    void launchPurchase(final PurchaseProxy purchaseProxy, final String str, boolean z, final String str2) {
        this.purchaseActivity = purchaseProxy;
        this.purchaseType = z ? "inapp" : "subs";
        if (!this.available || this.service == null) {
            finishPurchase(new BillingResponse(3, NOT_AVAILABLE), null);
            return;
        }
        if (!z && !this.subscriptionsSupported) {
            finishPurchase(new BillingResponse(-1009, "Subscriptions are not available."), null);
            return;
        }
        final BillingService billingService = this.service;
        final String str3 = this.purchaseType;
        final String packageName = this.context.getPackageName();
        final int i = this.generation;
        this.worker.execute(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.3
            @Override // java.lang.Runnable
            public void run() {
                final Bundle bundle;
                final BillingResponse billingResponse;
                Bundle bundle2 = null;
                try {
                    BillingService billingService2 = billingService;
                    String str4 = packageName;
                    String str5 = str;
                    String str6 = str3;
                    String str7 = str2;
                    if (str7 == null) {
                        str7 = "";
                    }
                    Bundle buyIntent = billingService2.getBuyIntent(str4, str5, str6, str7);
                    try {
                        int iResponse = s3eAndroidGooglePlayBilling.response(buyIntent);
                        if (iResponse == 0) {
                            billingResponse = null;
                            bundle = buyIntent;
                        } else {
                            billingResponse = new BillingResponse(iResponse, "Unable to buy item");
                            bundle = buyIntent;
                        }
                    } catch (RemoteException e) {
                        bundle2 = buyIntent;
                        bundle = bundle2;
                        billingResponse = new BillingResponse(-1001, "Remote exception while launching purchase flow.");
                    }
                } catch (RemoteException e2) {
                }
                Handler handler = s3eAndroidGooglePlayBilling.this.main;
                final int i2 = i;
                final PurchaseProxy purchaseProxy2 = purchaseProxy;
                handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (i2 != s3eAndroidGooglePlayBilling.this.generation) {
                            return;
                        }
                        if (billingResponse == null) {
                            Bundle bundle3 = bundle;
                            PendingIntent pendingIntent = bundle3 == null ? null : (PendingIntent) bundle3.getParcelable("BUY_INTENT");
                            if (pendingIntent != null) {
                                try {
                                    purchaseProxy2.startIntentSenderForResult(pendingIntent.getIntentSender(), 3147, new Intent(), 0, 0, 0);
                                    return;
                                } catch (Exception e3) {
                                    s3eAndroidGooglePlayBilling.this.finishPurchase(new BillingResponse(-1004, "Failed to send intent."), null);
                                    return;
                                }
                            }
                            s3eAndroidGooglePlayBilling.this.finishPurchase(new BillingResponse(-1002, "Missing BUY_INTENT"), null);
                            return;
                        }
                        s3eAndroidGooglePlayBilling.this.finishPurchase(billingResponse, null);
                    }
                });
            }
        });
    }

    void attachPurchaseActivity(PurchaseProxy purchaseProxy) {
        this.purchaseActivity = purchaseProxy;
    }

    boolean handleActivityResult(int i, int i2, Intent intent) {
        if (i != 3147) {
            return false;
        }
        if (intent == null) {
            finishPurchase(new BillingResponse(-1002, "Null data in IAB result"), null);
            return true;
        }
        int iCode = BillingResponse.code(intent.getExtras() == null ? null : intent.getExtras().get("RESPONSE_CODE"));
        if (i2 == -1 && iCode == 0) {
            String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
            String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
            if (stringExtra == null || stringExtra2 == null) {
                finishPurchase(new BillingResponse(-1008, "IAB returned null purchaseData or dataSignature"), null);
            } else {
                try {
                    S3eBillingPurchase s3eBillingPurchase = new S3eBillingPurchase(stringExtra, stringExtra2);
                    if (!BillingSecurity.verifyPurchase(this.publicKey, stringExtra, stringExtra2) || !this.context.getPackageName().equals(s3eBillingPurchase.m_PackageID)) {
                        finishPurchase(new BillingResponse(-1003, "Signature verification failed for sku " + s3eBillingPurchase.m_ProductId), null);
                    } else {
                        finishPurchase(new BillingResponse(0, "Success"), s3eBillingPurchase);
                    }
                } catch (JSONException e) {
                    finishPurchase(new BillingResponse(-1002, "Failed to parse purchase data."), null);
                }
            }
        } else if (i2 == -1) {
            finishPurchase(new BillingResponse(iCode, "Problem purchasing item."), null);
        } else if (i2 == 0) {
            finishPurchase(new BillingResponse(-1005, "User canceled."), null);
        } else {
            finishPurchase(new BillingResponse(-1006, "Unknown purchase response."), null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishPurchase(BillingResponse billingResponse, S3eBillingPurchase s3eBillingPurchase) {
        PurchaseProxy purchaseProxy = this.purchaseActivity;
        this.purchaseActivity = null;
        this.purchaseType = null;
        purchaseResult(billingResponse, s3eBillingPurchase);
        if (purchaseProxy != null) {
            purchaseProxy.finish();
        }
    }

    public void s3eAndroidGooglePlayBillingRequestProductInformation(final String[] strArr, final String[] strArr2) {
        if (!this.available || this.service == null) {
            productsResult(new BillingResponse(3, NOT_AVAILABLE), null);
            return;
        }
        final BillingService billingService = this.service;
        final String packageName = this.context.getPackageName();
        final int i = this.generation;
        this.worker.execute(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.4
            @Override // java.lang.Runnable
            public void run() {
                final BillingResponse billingResponse = new BillingResponse(0, "Inventory refresh successful.");
                final S3eBillingItemInfo[] s3eBillingItemInfoArr = null;
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    s3eAndroidGooglePlayBilling.this.queryProducts(billingService, packageName, "inapp", strArr, linkedHashMap);
                    String[] strArr3 = strArr2;
                    if (strArr3 != null && strArr3.length > 0) {
                        if (!s3eAndroidGooglePlayBilling.this.subscriptionsSupported) {
                            throw new BillingFailure(-1009, "Error getting subscription product details as subscriptions are not available.");
                        }
                        s3eAndroidGooglePlayBilling.this.queryProducts(billingService, packageName, "subs", strArr2, linkedHashMap);
                    }
                    s3eBillingItemInfoArr = (S3eBillingItemInfo[]) linkedHashMap.values().toArray(new S3eBillingItemInfo[linkedHashMap.size()]);
                } catch (RemoteException e) {
                    billingResponse = new BillingResponse(-1001, "Remote exception while getting product details.");
                } catch (BillingFailure e2) {
                    billingResponse = e2.response;
                } catch (JSONException e3) {
                    billingResponse = new BillingResponse(-1002, "Error parsing product details.");
                }
                Handler handler = s3eAndroidGooglePlayBilling.this.main;
                final int i2 = i;
                handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (i2 == s3eAndroidGooglePlayBilling.this.generation) {
                            s3eAndroidGooglePlayBilling.productsResult(billingResponse, s3eBillingItemInfoArr);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryProducts(BillingService billingService, String str, String str2, String[] strArr, LinkedHashMap<String, S3eBillingItemInfo> linkedHashMap) throws JSONException, BillingFailure, RemoteException {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str3 : strArr) {
            arrayList.add(str3);
        }
        bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
        Bundle skuDetails = billingService.getSkuDetails(str, str2, bundle);
        check(skuDetails, "Error getting product details.");
        ArrayList<String> stringArrayList = skuDetails.getStringArrayList("DETAILS_LIST");
        if (stringArrayList == null) {
            throw new BillingFailure(-1002, "Missing DETAILS_LIST");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            S3eBillingItemInfo s3eBillingItemInfo = new S3eBillingItemInfo(it.next());
            linkedHashMap.put(s3eBillingItemInfo.m_ProductID, s3eBillingItemInfo);
        }
    }

    public void s3eAndroidGooglePlayBillingRestoreTransactions() {
        if (!this.available || this.service == null) {
            restoreResult(new BillingResponse(3, NOT_AVAILABLE), null);
            return;
        }
        final BillingService billingService = this.service;
        final String packageName = this.context.getPackageName();
        final int i = this.generation;
        final boolean z = this.subscriptionsSupported;
        this.worker.execute(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.5
            @Override // java.lang.Runnable
            public void run() {
                final BillingResponse billingResponse = new BillingResponse(0, "Inventory refresh successful.");
                final S3eBillingPurchase[] s3eBillingPurchaseArr = null;
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    boolean zQueryPurchases = s3eAndroidGooglePlayBilling.this.queryPurchases(billingService, packageName, "inapp", linkedHashMap);
                    if (z) {
                        zQueryPurchases &= s3eAndroidGooglePlayBilling.this.queryPurchases(billingService, packageName, "subs", linkedHashMap);
                    }
                    if (!zQueryPurchases) {
                        throw new BillingFailure(-1003, "Purchase signature verification failed.");
                    }
                    s3eBillingPurchaseArr = (S3eBillingPurchase[]) linkedHashMap.values().toArray(new S3eBillingPurchase[linkedHashMap.size()]);
                    Handler handler = s3eAndroidGooglePlayBilling.this.main;
                    final int i2 = i;
                    handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (i2 == s3eAndroidGooglePlayBilling.this.generation) {
                                s3eAndroidGooglePlayBilling.restoreResult(billingResponse, s3eBillingPurchaseArr);
                            }
                        }
                    });
                } catch (RemoteException e) {
                    billingResponse = new BillingResponse(-1001, "Remote exception while refreshing inventory.");
                } catch (BillingFailure e2) {
                    billingResponse = e2.response;
                } catch (JSONException e3) {
                    billingResponse = new BillingResponse(-1002, "Error parsing purchase data.");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean queryPurchases(BillingService billingService, String str, String str2, LinkedHashMap<String, S3eBillingPurchase> linkedHashMap) throws JSONException, BillingFailure, RemoteException {
        HashSet hashSet = new HashSet();
        String string = null;
        boolean z = true;
        do {
            Bundle purchases = billingService.getPurchases(str, str2, string);
            check(purchases, "Error refreshing inventory.");
            ArrayList<String> stringArrayList = purchases.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = purchases.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = purchases.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            if (stringArrayList == null || stringArrayList2 == null || stringArrayList3 == null || stringArrayList.size() != stringArrayList2.size() || stringArrayList2.size() != stringArrayList3.size()) {
                throw new BillingFailure(-1002, "Missing or mismatched purchase lists.");
            }
            for (int i = 0; i < stringArrayList2.size(); i++) {
                if (BillingSecurity.verifyPurchase(this.publicKey, stringArrayList2.get(i), stringArrayList3.get(i))) {
                    S3eBillingPurchase s3eBillingPurchase = new S3eBillingPurchase(stringArrayList2.get(i), stringArrayList3.get(i));
                    linkedHashMap.put(s3eBillingPurchase.m_ProductId, s3eBillingPurchase);
                } else {
                    z = false;
                }
            }
            string = purchases.getString("INAPP_CONTINUATION_TOKEN");
            if (string != null && string.length() > 0 && !hashSet.add(string)) {
                throw new BillingFailure(-1002, "Repeated purchase continuation token.");
            }
            if (string == null) {
                break;
            }
        } while (string.length() > 0);
        return z;
    }

    public void s3eAndroidGooglePlayBillingConsumeItem(final String str) {
        if (!this.available || this.service == null) {
            consumeResult(new BillingResponse(3, NOT_AVAILABLE));
            return;
        }
        final BillingService billingService = this.service;
        final String packageName = this.context.getPackageName();
        final int i = this.generation;
        this.worker.execute(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.6
            @Override // java.lang.Runnable
            public void run() {
                final BillingResponse billingResponse;
                String str2 = str;
                if (str2 == null || str2.length() == 0) {
                    billingResponse = new BillingResponse(-1007, "Purchase token is missing.");
                } else {
                    try {
                        billingResponse = new BillingResponse(billingService.consumePurchase(packageName, str), "Consumption finished.");
                    } catch (RemoteException e) {
                        billingResponse = new BillingResponse(-1001, "Remote exception while consuming.");
                    }
                }
                Handler handler = s3eAndroidGooglePlayBilling.this.main;
                final int i2 = i;
                handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling.s3eAndroidGooglePlayBilling.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (i2 == s3eAndroidGooglePlayBilling.this.generation) {
                            s3eAndroidGooglePlayBilling.consumeResult(billingResponse);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int response(Bundle bundle) {
        if (bundle == null) {
            return -1002;
        }
        return BillingResponse.code(bundle.get("RESPONSE_CODE"));
    }

    private static void check(Bundle bundle, String str) throws BillingFailure {
        int iResponse = response(bundle);
        if (iResponse != 0) {
            throw new BillingFailure(iResponse, str);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling$BillingFailure.smali */
    private static final class BillingFailure extends Exception {
        final BillingResponse response;

        BillingFailure(int i, String str) {
            this.response = new BillingResponse(i, str);
        }
    }

    private static void purchaseResult(BillingResponse billingResponse, S3eBillingPurchase s3eBillingPurchase) {
        try {
            int i = billingResponse.code;
            String str = billingResponse.message;
            if (billingResponse.code != 0) {
                s3eBillingPurchase = null;
            }
            native_PURCHASE_CALLBACK(i, str, s3eBillingPurchase);
        } catch (UnsatisfiedLinkError e) {
            Log.v(TAG, "No native purchase handler", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void productsResult(BillingResponse billingResponse, S3eBillingItemInfo[] s3eBillingItemInfoArr) {
        try {
            native_LIST_PRODUCTS_CALLBACK(billingResponse.code, billingResponse.message, s3eBillingItemInfoArr);
        } catch (UnsatisfiedLinkError e) {
            Log.v(TAG, "No native products handler", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void restoreResult(BillingResponse billingResponse, S3eBillingPurchase[] s3eBillingPurchaseArr) {
        try {
            native_RESTORE_CALLBACK(billingResponse.code, billingResponse.message, s3eBillingPurchaseArr);
        } catch (UnsatisfiedLinkError e) {
            Log.v(TAG, "No native restore handler", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void consumeResult(BillingResponse billingResponse) {
        try {
            native_CONSUME_CALLBACK(billingResponse.code, billingResponse.message);
        } catch (UnsatisfiedLinkError e) {
            Log.v(TAG, "No native consume handler", e);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling$S3eBillingPurchase.smali */
    public static class S3eBillingPurchase {
        public String m_DeveloperPayload;
        public String m_JSON;
        public String m_OrderID;
        public String m_PackageID;
        public String m_ProductId;
        public int m_PurchaseState;
        public long m_PurchaseTime;
        public String m_PurchaseToken;
        public String m_Signature;

        S3eBillingPurchase(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject(str);
            this.m_OrderID = jSONObject.optString("orderId");
            this.m_PackageID = jSONObject.optString("packageName");
            this.m_ProductId = jSONObject.optString("productId");
            this.m_PurchaseTime = jSONObject.optLong("purchaseTime");
            this.m_PurchaseState = jSONObject.optInt("purchaseState");
            this.m_PurchaseToken = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
            this.m_DeveloperPayload = jSONObject.optString("developerPayload");
            this.m_JSON = str;
            this.m_Signature = str2;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling$S3eBillingItemInfo.smali */
    public static class S3eBillingItemInfo {
        public String m_Description;
        public String m_Price;
        public String m_PriceAmountMicros;
        public String m_PriceCurrencyCode;
        public String m_ProductID;
        public String m_Title;
        public String m_Type;

        S3eBillingItemInfo(String str) throws JSONException {
            JSONObject jSONObject = new JSONObject(str);
            this.m_ProductID = jSONObject.optString("productId");
            this.m_Type = jSONObject.optString("type");
            this.m_Price = jSONObject.optString("price");
            this.m_Title = jSONObject.optString("title");
            this.m_Description = jSONObject.optString("description");
            this.m_PriceAmountMicros = jSONObject.optString("price_amount_micros");
            this.m_PriceCurrencyCode = jSONObject.optString("price_currency_code");
        }
    }
}
