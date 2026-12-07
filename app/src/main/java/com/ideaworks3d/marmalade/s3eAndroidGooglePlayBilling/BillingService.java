package com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/BillingService.smali */
final class BillingService {
    static final String DESCRIPTOR = "com.android.vending.billing.IInAppBillingService";
    private final IBinder remote;

    BillingService(IBinder iBinder) {
        this.remote = iBinder;
    }

    private Parcel request(int i, String str) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(DESCRIPTOR);
        parcelObtain.writeInt(i);
        parcelObtain.writeString(str);
        return parcelObtain;
    }

    private void transact(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (!this.remote.transact(i, parcel, parcel2, 0)) {
            throw new RemoteException("Billing service rejected transaction " + i);
        }
        parcel2.readException();
    }

    int isBillingSupported(String str, String str2) throws RemoteException {
        Parcel parcelRequest = request(3, str);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelRequest.writeString(str2);
            transact(1, parcelRequest, parcelObtain);
            return parcelObtain.readInt();
        } finally {
            parcelObtain.recycle();
            parcelRequest.recycle();
        }
    }

    Bundle getSkuDetails(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelRequest = request(3, str);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelRequest.writeString(str2);
            parcelRequest.writeInt(bundle == null ? 0 : 1);
            if (bundle != null) {
                bundle.writeToParcel(parcelRequest, 0);
            }
            transact(2, parcelRequest, parcelObtain);
            return parcelObtain.readInt() == 0 ? null : (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
            parcelRequest.recycle();
        }
    }

    Bundle getBuyIntent(String str, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelRequest = request(3, str);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelRequest.writeString(str2);
            parcelRequest.writeString(str3);
            parcelRequest.writeString(str4);
            transact(3, parcelRequest, parcelObtain);
            return parcelObtain.readInt() == 0 ? null : (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
            parcelRequest.recycle();
        }
    }

    Bundle getPurchases(String str, String str2, String str3) throws RemoteException {
        Parcel parcelRequest = request(3, str);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelRequest.writeString(str2);
            parcelRequest.writeString(str3);
            transact(4, parcelRequest, parcelObtain);
            return parcelObtain.readInt() == 0 ? null : (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
            parcelRequest.recycle();
        }
    }

    int consumePurchase(String str, String str2) throws RemoteException {
        Parcel parcelRequest = request(3, str);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelRequest.writeString(str2);
            transact(5, parcelRequest, parcelObtain);
            return parcelObtain.readInt();
        } finally {
            parcelObtain.recycle();
            parcelRequest.recycle();
        }
    }
}
