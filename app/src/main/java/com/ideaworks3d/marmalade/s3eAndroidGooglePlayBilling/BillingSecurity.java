package com.ideaworks3d.marmalade.s3eAndroidGooglePlayBilling;

import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/BillingSecurity.smali */
final class BillingSecurity {
    BillingSecurity() {
    }

    static boolean verifyPurchase(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null || str.length() == 0 || str3.length() == 0) {
            return false;
        }
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode(str)));
            Signature signature = Signature.getInstance("SHA1withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str2.getBytes("UTF-8"));
            return signature.verify(decode(str3));
        } catch (Exception e) {
            return false;
        }
    }

    private static byte[] decode(String str) {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                if (cCharAt == '=') {
                    i3++;
                    if (i3 > 2) {
                        throw new IllegalArgumentException();
                    }
                    z = true;
                } else {
                    if (z) {
                        throw new IllegalArgumentException();
                    }
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        i = cCharAt - 'A';
                    } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                        i = (cCharAt - 'a') + 26;
                    } else if (cCharAt >= '0' && cCharAt <= '9') {
                        i = (cCharAt - '0') + 52;
                    } else if (cCharAt == '+') {
                        i = 62;
                    } else {
                        i = cCharAt == '/' ? 63 : -1;
                    }
                    if (i < 0) {
                        throw new IllegalArgumentException();
                    }
                    i4 = (i4 << 6) | i;
                    i5 += 6;
                    i2++;
                    if (i5 >= 8) {
                        i5 -= 8;
                        byteArrayOutputStream.write((i4 >> i5) & 255);
                    }
                }
            }
        }
        if (i2 % 4 == 1 || ((i3 > 0 && (i2 + i3) % 4 != 0) || (i5 > 0 && (((1 << i5) - 1) & i4) != 0))) {
            throw new IllegalArgumentException();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
