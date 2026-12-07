package com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/BillingResponse.smali */
final class BillingResponse {
    static final int BAD_RESPONSE = -1002;
    static final int MISSING_TOKEN = -1007;
    static final int OK = 0;
    static final int REMOTE_ERROR = -1001;
    static final int SEND_INTENT_FAILED = -1004;
    static final int SUBSCRIPTIONS_UNAVAILABLE = -1009;
    static final int UNAVAILABLE = 3;
    static final int UNKNOWN_ERROR = -1008;
    static final int UNKNOWN_PURCHASE = -1006;
    static final int USER_CANCELLED = -1005;
    static final int VERIFICATION_FAILED = -1003;
    final int code;
    final String message;

    BillingResponse(int i, String str) {
        String strDescription;
        this.code = i;
        if (str == null || str.trim().length() == 0) {
            strDescription = description(i);
        } else {
            strDescription = String.valueOf(str) + " (response: " + description(i) + ")";
        }
        this.message = strDescription;
    }

    static int code(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return obj instanceof Long ? ((Long) obj).intValue() : BAD_RESPONSE;
    }

    static String description(int i) {
        String[] strArr = {"0:OK", "1:User Canceled", "2:Unknown", "3:Billing Unavailable", "4:Item unavailable", "5:Developer Error", "6:Error", "7:Item Already Owned", "8:Item not owned"};
        String[] strArr2 = {"0:OK", "-1001:Remote exception during initialization", "-1002:Bad response received", "-1003:Purchase signature verification failed", "-1004:Send intent failed", "-1005:User cancelled", "-1006:Unknown purchase response", "-1007:Missing token", "-1008:Unknown error", "-1009:Subscriptions not available", "-1010:Invalid consumption attempt"};
        if (i > -1000) {
            return (i < 0 || i >= 9) ? String.valueOf(i) + ":Unknown" : strArr[i];
        }
        int i2 = (-1000) - i;
        return (i2 < 0 || i2 >= 11) ? String.valueOf(i) + ":Unknown IAB Helper Error" : strArr2[i2];
    }
}
