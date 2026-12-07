package com.ideaworks3d.marmalade;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/CryptoService.smali */
public final class CryptoService {
    private static final byte[][] PREFIXES = {hex("3020300c06082a864886f70d020505000410"), hex("3021300906052b0e03021a05000414"), hex("302d300d06096086480165030402040500041c"), hex("3031300d060960864801650304020105000420"), hex("3041300d060960864801650304020205000430"), hex("3051300d060960864801650304020305000440")};
    private static final int[] LENGTHS = {16, 20, 28, 32, 48, 64};

    private CryptoService() {
    }

    private static byte[] hex(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    public static int verifyRsa(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null || bArr2 == null || bArr3 == null || bArr4 == null || bArr.length < 64 || bArr.length > 8192 || bArr3.length < 64 || bArr3.length > 8192 || bArr4.length == 0 || bArr4.length > 512) {
            return 1;
        }
        int i = 0;
        while (true) {
            int[] iArr = LENGTHS;
            if (i >= iArr.length) {
                i = -1;
                break;
            }
            if (bArr2.length == iArr[i]) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return 1;
        }
        try {
            BigInteger bigInteger = new BigInteger(1, bArr3);
            BigInteger bigInteger2 = new BigInteger(1, bArr4);
            if (bigInteger2.compareTo(BigInteger.valueOf(3L)) >= 0 && bigInteger2.testBit(0) && bigInteger.signum() > 0 && bArr.length == (bigInteger.bitLength() + 7) / 8) {
                RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(bigInteger, bigInteger2));
                Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                cipher.init(2, rSAPublicKey);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                if (bArrDoFinal.length == bArr.length && bArrDoFinal.length >= 11 && bArrDoFinal[0] == 0 && bArrDoFinal[1] == 1) {
                    int i2 = 2;
                    while (i2 < bArrDoFinal.length && bArrDoFinal[i2] == -1) {
                        i2++;
                    }
                    if (i2 >= 10 && i2 < bArrDoFinal.length) {
                        int i3 = i2 + 1;
                        if (bArrDoFinal[i2] == 0) {
                            byte[] bArr5 = PREFIXES[i];
                            if (bArrDoFinal.length - i3 != bArr5.length + bArr2.length) {
                                return 2;
                            }
                            for (int i4 = 0; i4 < bArr5.length; i4++) {
                                if (bArrDoFinal[i3 + i4] != bArr5[i4]) {
                                    return 2;
                                }
                            }
                            int i5 = 0;
                            for (int i6 = 0; i6 < bArr2.length; i6++) {
                                i5 |= bArrDoFinal[(bArr5.length + i3) + i6] ^ bArr2[i6];
                            }
                            return i5 == 0 ? 0 : 3;
                        }
                    }
                    return 2;
                }
                return 2;
            }
            return 1;
        } catch (RuntimeException e) {
            return 4;
        } catch (GeneralSecurityException e2) {
            return 2;
        }
    }
}
