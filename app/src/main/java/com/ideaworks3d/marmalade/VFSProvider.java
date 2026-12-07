package com.ideaworks3d.marmalade;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.drive.DriveFile;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/VFSProvider.smali */
public class VFSProvider extends ContentProvider {
    static Uri getAssetUri(Context context) {
        return Uri.parse("content://" + context.getPackageName() + ".vfs");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public AssetFileDescriptor openAssetFile(Uri uri, String str) throws FileNotFoundException {
        String encodedPath = uri.getEncodedPath();
        if (encodedPath.startsWith("/")) {
            encodedPath = encodedPath.substring(1);
        }
        return getAssetFileDescriptor(encodedPath);
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFile = openAssetFile(uri, str);
        if (assetFileDescriptorOpenAssetFile != null) {
            return assetFileDescriptorOpenAssetFile.getParcelFileDescriptor();
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public AssetFileDescriptor getAssetFileDescriptor(String str) {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length < 3) {
            return null;
        }
        try {
            long j = Long.parseLong(strArrSplit[strArrSplit.length - 2]);
            long j2 = Long.parseLong(strArrSplit[strArrSplit.length - 1]);
            String str2 = strArrSplit[0];
            for (int i = 1; i < strArrSplit.length - 2; i++) {
                str2 = String.valueOf(str2) + "/" + strArrSplit[i];
            }
            return new AssetFileDescriptor(ParcelFileDescriptor.open(new File(str2), DriveFile.MODE_READ_ONLY), j, j2);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (NumberFormatException e2) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return "vnd.android.cursor.item/asset";
    }
}
