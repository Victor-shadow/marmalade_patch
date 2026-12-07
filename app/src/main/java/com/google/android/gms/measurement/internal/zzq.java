package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.zzmq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzq.smali */
public class zzq extends zzz {

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzq$zza.smali */
    interface zza {
        void zza(String str, int i, Throwable th, byte[] bArr);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzq$zzb.smali */
    private static class zzb implements Runnable {
        private final int zzBc;
        private final String zzTJ;
        private final zza zzaWP;
        private final Throwable zzaWQ;
        private final byte[] zzaWR;

        private zzb(String str, zza zzaVar, int i, Throwable th, byte[] bArr) {
            com.google.android.gms.common.internal.zzx.zzz(zzaVar);
            this.zzaWP = zzaVar;
            this.zzBc = i;
            this.zzaWQ = th;
            this.zzaWR = bArr;
            this.zzTJ = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.zzaWP.zza(this.zzTJ, this.zzBc, this.zzaWQ, this.zzaWR);
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/measurement/internal/zzq$zzc.smali */
    private class zzc implements Runnable {
        private final String zzTJ;
        private final byte[] zzaWS;
        private final zza zzaWT;
        private final Map<String, String> zzaWU;
        private final URL zzzq;

        public zzc(String str, URL url, byte[] bArr, Map<String, String> map, zza zzaVar) {
            com.google.android.gms.common.internal.zzx.zzcM(str);
            com.google.android.gms.common.internal.zzx.zzz(url);
            com.google.android.gms.common.internal.zzx.zzz(zzaVar);
            this.zzzq = url;
            this.zzaWS = bArr;
            this.zzaWT = zzaVar;
            this.zzTJ = str;
            this.zzaWU = map;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpURLConnection httpURLConnectionZzc;
            IOException iOException;
            int i;
            zzb zzbVar;
            zzv zzvVarZzCn;
            int i2;
            zzq.this.zzCd();
            Throwable th = null;
            byte[] bArr = null;
            OutputStream outputStream = null;
            try {
                httpURLConnectionZzc = zzq.this.zzc(this.zzzq);
                try {
                    Map<String, String> map = this.zzaWU;
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            httpURLConnectionZzc.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    if (this.zzaWS != null) {
                        byte[] bArrZzg = zzq.this.zzCk().zzg(this.zzaWS);
                        zzq.this.zzAo().zzCK().zzj("Uploading data. size", Integer.valueOf(bArrZzg.length));
                        httpURLConnectionZzc.setDoOutput(true);
                        httpURLConnectionZzc.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnectionZzc.setFixedLengthStreamingMode(bArrZzg.length);
                        httpURLConnectionZzc.connect();
                        OutputStream outputStream2 = httpURLConnectionZzc.getOutputStream();
                        try {
                            outputStream2.write(bArrZzg);
                            outputStream2.close();
                        } catch (IOException e) {
                            iOException = e;
                            outputStream = outputStream2;
                            i2 = 0;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    zzq.this.zzAo().zzCE().zzj("Error closing HTTP compressed POST connection output stream", e2);
                                }
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            zzvVarZzCn = zzq.this.zzCn();
                            zzbVar = new zzb(this.zzTJ, this.zzaWT, i2, iOException, null);
                            zzvVarZzCn.zzg(zzbVar);
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = outputStream2;
                            i = 0;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e3) {
                                    zzq.this.zzAo().zzCE().zzj("Error closing HTTP compressed POST connection output stream", e3);
                                }
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            zzq.this.zzCn().zzg(new zzb(this.zzTJ, this.zzaWT, i, null, bArr));
                            throw th;
                        }
                    }
                    int responseCode = httpURLConnectionZzc.getResponseCode();
                    try {
                        byte[] bArrZzc = zzq.this.zzc(httpURLConnectionZzc);
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzvVarZzCn = zzq.this.zzCn();
                        zzbVar = new zzb(this.zzTJ, this.zzaWT, responseCode, th, bArrZzc);
                    } catch (IOException e4) {
                        iOException = e4;
                        i2 = responseCode;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzvVarZzCn = zzq.this.zzCn();
                        zzbVar = new zzb(this.zzTJ, this.zzaWT, i2, iOException, null);
                    } catch (Throwable th3) {
                        th = th3;
                        i = responseCode;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzq.this.zzCn().zzg(new zzb(this.zzTJ, this.zzaWT, i, null, bArr));
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    iOException = e;
                    i2 = 0;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnectionZzc != null) {
                        httpURLConnectionZzc.disconnect();
                    }
                    zzvVarZzCn = zzq.this.zzCn();
                    zzbVar = new zzb(this.zzTJ, this.zzaWT, i2, iOException, null);
                    zzvVarZzCn.zzg(zzbVar);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (IOException e6) {
                e = e6;
                httpURLConnectionZzc = null;
            } catch (Throwable th5) {
                th = th5;
                httpURLConnectionZzc = null;
            }
            zzvVarZzCn.zzg(zzbVar);
        }
    }

    public zzq(zzw zzwVar) {
        super(zzwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] zzc(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzp zzAo() {
        return super.zzAo();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ void zzCd() {
        super.zzCd();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.zzc zzCe() {
        return super.zzCe();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzab zzCf() {
        return super.zzCf();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzn zzCg() {
        return super.zzCg();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzg zzCh() {
        return super.zzCh();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzac zzCi() {
        return super.zzCi();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zze zzCj() {
        return super.zzCj();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzaj zzCk() {
        return super.zzCk();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzu zzCl() {
        return super.zzCl();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzad zzCm() {
        return super.zzCm();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzv zzCn() {
        return super.zzCn();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzt zzCo() {
        return super.zzCo();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzd zzCp() {
        return super.zzCp();
    }

    public void zza(String str, URL url, Map<String, String> map, zza zzaVar) {
        zzjk();
        zzjv();
        com.google.android.gms.common.internal.zzx.zzz(url);
        com.google.android.gms.common.internal.zzx.zzz(zzaVar);
        zzCn().zzh(new zzc(str, url, null, map, zzaVar));
    }

    public void zza(String str, URL url, byte[] bArr, Map<String, String> map, zza zzaVar) {
        zzjk();
        zzjv();
        com.google.android.gms.common.internal.zzx.zzz(url);
        com.google.android.gms.common.internal.zzx.zzz(bArr);
        com.google.android.gms.common.internal.zzx.zzz(zzaVar);
        zzCn().zzh(new zzc(str, url, bArr, map, zzaVar));
    }

    protected HttpURLConnection zzc(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain HTTP connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout((int) zzCp().zzBO());
        httpURLConnection.setReadTimeout((int) zzCp().zzBP());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    protected void zziJ() {
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ void zzjj() {
        super.zzjj();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ void zzjk() {
        super.zzjk();
    }

    @Override // com.google.android.gms.measurement.internal.zzy
    public /* bridge */ /* synthetic */ zzmq zzjl() {
        return super.zzjl();
    }

    public boolean zzlB() {
        NetworkInfo activeNetworkInfo;
        zzjv();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            activeNetworkInfo = null;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
