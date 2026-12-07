package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/internal/zzsm.smali */
public final class zzsm {
    private final byte[] buffer;
    private int zzbtZ;
    private int zzbua;
    private int zzbub;
    private int zzbuc;
    private int zzbud;
    private int zzbuf;
    private int zzbue = Integer.MAX_VALUE;
    private int zzbug = 64;
    private int zzbuh = 67108864;

    private zzsm(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzbtZ = i;
        this.zzbua = i2 + i;
        this.zzbuc = i;
    }

    public static zzsm zzD(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    private void zzJj() {
        int i = this.zzbua + this.zzbub;
        this.zzbua = i;
        int i2 = this.zzbue;
        if (i <= i2) {
            this.zzbub = 0;
            return;
        }
        int i3 = i - i2;
        this.zzbub = i3;
        this.zzbua = i - i3;
    }

    public static zzsm zza(byte[] bArr, int i, int i2) {
        return new zzsm(bArr, i, i2);
    }

    public static long zzan(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zzmp(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public int getPosition() {
        return this.zzbuc - this.zzbtZ;
    }

    public byte[] readBytes() throws IOException {
        int iZzJf = zzJf();
        int i = this.zzbua;
        int i2 = this.zzbuc;
        if (iZzJf > i - i2 || iZzJf <= 0) {
            return iZzJf == 0 ? zzsx.zzbuD : zzmt(iZzJf);
        }
        byte[] bArr = new byte[iZzJf];
        System.arraycopy(this.buffer, i2, bArr, 0, iZzJf);
        this.zzbuc += iZzJf;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(zzJi());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(zzJh());
    }

    public String readString() throws IOException {
        int iZzJf = zzJf();
        int i = this.zzbua;
        int i2 = this.zzbuc;
        if (iZzJf > i - i2 || iZzJf <= 0) {
            return new String(zzmt(iZzJf), "UTF-8");
        }
        String str = new String(this.buffer, i2, iZzJf, "UTF-8");
        this.zzbuc += iZzJf;
        return str;
    }

    public int zzIX() throws IOException {
        if (zzJl()) {
            this.zzbud = 0;
            return 0;
        }
        int iZzJf = zzJf();
        this.zzbud = iZzJf;
        if (iZzJf != 0) {
            return iZzJf;
        }
        throw zzst.zzJv();
    }

    public void zzIY() throws IOException {
        int iZzIX;
        do {
            iZzIX = zzIX();
            if (iZzIX == 0) {
                return;
            }
        } while (zzmo(iZzIX));
    }

    public long zzIZ() throws IOException {
        return zzJg();
    }

    public long zzJa() throws IOException {
        return zzJg();
    }

    public int zzJb() throws IOException {
        return zzJf();
    }

    public boolean zzJc() throws IOException {
        return zzJf() != 0;
    }

    public int zzJd() throws IOException {
        return zzmp(zzJf());
    }

    public long zzJe() throws IOException {
        return zzan(zzJg());
    }

    public int zzJf() throws IOException {
        int i;
        byte bZzJm = zzJm();
        if (bZzJm >= 0) {
            return bZzJm;
        }
        int i2 = bZzJm & 127;
        byte bZzJm2 = zzJm();
        if (bZzJm2 >= 0) {
            i = bZzJm2 << 7;
        } else {
            i2 |= (bZzJm2 & 127) << 7;
            byte bZzJm3 = zzJm();
            if (bZzJm3 >= 0) {
                i = bZzJm3 << 14;
            } else {
                i2 |= (bZzJm3 & 127) << 14;
                byte bZzJm4 = zzJm();
                if (bZzJm4 < 0) {
                    int i3 = i2 | ((bZzJm4 & 127) << 21);
                    byte bZzJm5 = zzJm();
                    int i4 = i3 | (bZzJm5 << 28);
                    if (bZzJm5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (zzJm() >= 0) {
                            return i4;
                        }
                    }
                    throw zzst.zzJu();
                }
                i = bZzJm4 << 21;
            }
        }
        return i2 | i;
    }

    public long zzJg() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzJm = zzJm();
            j |= ((long) (bZzJm & 127)) << i;
            if ((bZzJm & 128) == 0) {
                return j;
            }
        }
        throw zzst.zzJu();
    }

    public int zzJh() throws IOException {
        return (zzJm() & 255) | ((zzJm() & 255) << 8) | ((zzJm() & 255) << 16) | ((zzJm() & 255) << 24);
    }

    public long zzJi() throws IOException {
        byte bZzJm = zzJm();
        return ((((long) zzJm()) & 255) << 8) | (((long) bZzJm) & 255) | ((((long) zzJm()) & 255) << 16) | ((((long) zzJm()) & 255) << 24) | ((((long) zzJm()) & 255) << 32) | ((((long) zzJm()) & 255) << 40) | ((((long) zzJm()) & 255) << 48) | ((((long) zzJm()) & 255) << 56);
    }

    public int zzJk() {
        int i = this.zzbue;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.zzbuc;
    }

    public boolean zzJl() {
        return this.zzbuc == this.zzbua;
    }

    public byte zzJm() throws IOException {
        int i = this.zzbuc;
        if (i == this.zzbua) {
            throw zzst.zzJs();
        }
        byte[] bArr = this.buffer;
        this.zzbuc = i + 1;
        return bArr[i];
    }

    public void zza(zzsu zzsuVar) throws IOException {
        int iZzJf = zzJf();
        if (this.zzbuf >= this.zzbug) {
            throw zzst.zzJy();
        }
        int iZzmq = zzmq(iZzJf);
        this.zzbuf++;
        zzsuVar.mergeFrom(this);
        zzmn(0);
        this.zzbuf--;
        zzmr(iZzmq);
    }

    public void zza(zzsu zzsuVar, int i) throws IOException {
        int i2 = this.zzbuf;
        if (i2 >= this.zzbug) {
            throw zzst.zzJy();
        }
        this.zzbuf = i2 + 1;
        zzsuVar.mergeFrom(this);
        zzmn(zzsx.zzF(i, 4));
        this.zzbuf--;
    }

    public void zzmn(int i) throws zzst {
        if (this.zzbud != i) {
            throw zzst.zzJw();
        }
    }

    public boolean zzmo(int i) throws IOException {
        switch (zzsx.zzmI(i)) {
            case 0:
                zzJb();
                return true;
            case 1:
                zzJi();
                return true;
            case 2:
                zzmu(zzJf());
                return true;
            case 3:
                zzIY();
                zzmn(zzsx.zzF(zzsx.zzmJ(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                zzJh();
                return true;
            default:
                throw zzst.zzJx();
        }
    }

    public int zzmq(int i) throws zzst {
        if (i < 0) {
            throw zzst.zzJt();
        }
        int i2 = i + this.zzbuc;
        int i3 = this.zzbue;
        if (i2 > i3) {
            throw zzst.zzJs();
        }
        this.zzbue = i2;
        zzJj();
        return i3;
    }

    public void zzmr(int i) {
        this.zzbue = i;
        zzJj();
    }

    public void zzms(int i) {
        int i2 = this.zzbuc;
        int i3 = this.zzbtZ;
        if (i > i2 - i3) {
            throw new IllegalArgumentException("Position " + i + " is beyond current " + (this.zzbuc - this.zzbtZ));
        }
        if (i < 0) {
            throw new IllegalArgumentException("Bad position " + i);
        }
        this.zzbuc = i3 + i;
    }

    public byte[] zzmt(int i) throws IOException {
        if (i < 0) {
            throw zzst.zzJt();
        }
        int i2 = this.zzbuc;
        int i3 = i2 + i;
        int i4 = this.zzbue;
        if (i3 > i4) {
            zzmu(i4 - i2);
            throw zzst.zzJs();
        }
        if (i > this.zzbua - i2) {
            throw zzst.zzJs();
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.buffer, i2, bArr, 0, i);
        this.zzbuc += i;
        return bArr;
    }

    public void zzmu(int i) throws IOException {
        if (i < 0) {
            throw zzst.zzJt();
        }
        int i2 = this.zzbuc;
        int i3 = i2 + i;
        int i4 = this.zzbue;
        if (i3 > i4) {
            zzmu(i4 - i2);
            throw zzst.zzJs();
        }
        if (i > this.zzbua - i2) {
            throw zzst.zzJs();
        }
        this.zzbuc = i2 + i;
    }

    public byte[] zzz(int i, int i2) {
        if (i2 == 0) {
            return zzsx.zzbuD;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzbtZ + i, bArr, 0, i2);
        return bArr;
    }
}
