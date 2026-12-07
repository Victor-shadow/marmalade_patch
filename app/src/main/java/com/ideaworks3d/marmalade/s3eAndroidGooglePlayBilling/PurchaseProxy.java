package com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/PurchaseProxy.smali */
public class PurchaseProxy extends Activity {
    static final int RC_REQUEST = 3147;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s3eAndroidGooglePlayBilling s3eandroidgoogleplaybilling = s3eAndroidGooglePlayBilling.mHelper;
        if (s3eandroidgoogleplaybilling == null) {
            finish();
            return;
        }
        s3eandroidgoogleplaybilling.attachPurchaseActivity(this);
        if (s3eAndroidGooglePlayBilling.m_SendRequest) {
            s3eAndroidGooglePlayBilling.m_SendRequest = false;
            Intent intent = getIntent();
            s3eandroidgoogleplaybilling.launchPurchase(this, intent.getStringExtra("productID"), intent.getBooleanExtra("inApp", true), intent.getStringExtra("developerPayLoad"));
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        s3eAndroidGooglePlayBilling s3eandroidgoogleplaybilling = s3eAndroidGooglePlayBilling.mHelper;
        if (s3eandroidgoogleplaybilling == null || !s3eandroidgoogleplaybilling.handleActivityResult(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
            if (s3eandroidgoogleplaybilling == null) {
                finish();
            }
        }
    }
}
