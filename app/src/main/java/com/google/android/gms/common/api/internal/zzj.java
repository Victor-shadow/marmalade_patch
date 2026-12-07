package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzmf;
import com.google.android.gms.internal.zzrn;
import com.google.android.gms.internal.zzro;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj.smali */
public final class zzj extends GoogleApiClient implements zzp.zza {
    private final Context mContext;
    private final Lock zzXG;
    private final int zzagp;
    private final Looper zzagr;
    private final com.google.android.gms.common.zzc zzags;
    final Api.zza<? extends zzrn, zzro> zzagt;
    final Map<Api<?>, Integer> zzahA;
    private final com.google.android.gms.common.internal.zzk zzahL;
    private volatile boolean zzahO;
    private final zza zzahR;
    zzc zzahS;
    final Map<Api.zzc<?>, Api.zzb> zzahT;
    private com.google.android.gms.common.api.zza zzahX;
    private final ArrayList<com.google.android.gms.common.api.internal.zzc> zzahY;
    private Integer zzahZ;
    final com.google.android.gms.common.internal.zzf zzahz;
    private final com.google.android.gms.common.internal.zzk.zza zzaic;
    private zzp zzahM = null;
    final Queue<com.google.android.gms.common.api.internal.zza.AbstractC0009zza<?, ?>> zzahN = new LinkedList();
    private long zzahP = 120000;
    private long zzahQ = 5000;
    Set<Scope> zzahU = new HashSet();
    private final Set<zzq<?>> zzahV = Collections.newSetFromMap(new WeakHashMap());
    final Set<zze<?>> zzahW = Collections.newSetFromMap(new ConcurrentHashMap(16, 0.75f, 2));
    Set<zzx> zzaia = null;
    private final zzd zzaib = new zzd() { // from class: com.google.android.gms.common.api.internal.zzj.1
        @Override // com.google.android.gms.common.api.internal.zzj.zzd
        public void zzc(zze<?> zzeVar) {
            zzj.this.zzahW.remove(zzeVar);
            if (zzeVar.zzpa() == null || zzj.this.zzahX == null) {
                return;
            }
            zzj.this.zzahX.remove(zzeVar.zzpa().intValue());
        }
    };

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj$zza.smali */
    final class zza extends Handler {
        zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    zzj.this.zzpD();
                    break;
                case 2:
                    zzj.this.resume();
                    break;
                default:
                    Log.w("GoogleApiClientImpl", "Unknown message id: " + message.what);
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj$zzb.smali */
    private static class zzb implements IBinder.DeathRecipient, zzd {
        private final WeakReference<zze<?>> zzaii;
        private final WeakReference<com.google.android.gms.common.api.zza> zzaij;
        private final WeakReference<IBinder> zzaik;

        private zzb(zze zzeVar, com.google.android.gms.common.api.zza zzaVar, IBinder iBinder) {
            this.zzaij = new WeakReference<>(zzaVar);
            this.zzaii = new WeakReference<>(zzeVar);
            this.zzaik = new WeakReference<>(iBinder);
        }

        private void zzpI() {
            zze<?> zzeVar = this.zzaii.get();
            com.google.android.gms.common.api.zza zzaVar = this.zzaij.get();
            if (zzaVar != null && zzeVar != null) {
                zzaVar.remove(zzeVar.zzpa().intValue());
            }
            IBinder iBinder = this.zzaik.get();
            if (this.zzaik != null) {
                iBinder.unlinkToDeath(this, 0);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            zzpI();
        }

        @Override // com.google.android.gms.common.api.internal.zzj.zzd
        public void zzc(zze<?> zzeVar) {
            zzpI();
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj$zzc.smali */
    static class zzc extends zzn {
        private WeakReference<zzj> zzail;

        zzc(zzj zzjVar) {
            this.zzail = new WeakReference<>(zzjVar);
        }

        @Override // com.google.android.gms.common.api.internal.zzn
        public void zzpJ() {
            zzj zzjVar = this.zzail.get();
            if (zzjVar == null) {
                return;
            }
            zzjVar.resume();
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj$zzd.smali */
    interface zzd {
        void zzc(zze<?> zzeVar);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/common/api/internal/zzj$zze.smali */
    interface zze<A extends Api.zzb> {
        void cancel();

        boolean isReady();

        void zza(zzd zzdVar);

        void zzb(A a) throws DeadObjectException;

        Api.zzc<A> zzoR();

        Integer zzpa();

        void zzpe();

        void zzpg();

        void zzw(Status status);

        void zzx(Status status);
    }

    public zzj(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.zzf zzfVar, com.google.android.gms.common.zzc zzcVar, Api.zza<? extends zzrn, zzro> zzaVar, Map<Api<?>, Integer> map, List<GoogleApiClient.ConnectionCallbacks> list, List<GoogleApiClient.OnConnectionFailedListener> list2, Map<Api.zzc<?>, Api.zzb> map2, int i, int i2, ArrayList<com.google.android.gms.common.api.internal.zzc> arrayList) {
        this.zzahZ = null;
        com.google.android.gms.common.internal.zzk.zza zzaVar2 = new com.google.android.gms.common.internal.zzk.zza() { // from class: com.google.android.gms.common.api.internal.zzj.2
            @Override // com.google.android.gms.common.internal.zzk.zza
            public boolean isConnected() {
                return zzj.this.isConnected();
            }

            @Override // com.google.android.gms.common.internal.zzk.zza
            public Bundle zzoi() {
                return null;
            }
        };
        this.zzaic = zzaVar2;
        this.mContext = context;
        this.zzXG = lock;
        this.zzahL = new com.google.android.gms.common.internal.zzk(looper, zzaVar2);
        this.zzagr = looper;
        this.zzahR = new zza(looper);
        this.zzags = zzcVar;
        this.zzagp = i;
        if (i >= 0) {
            this.zzahZ = Integer.valueOf(i2);
        }
        this.zzahA = map;
        this.zzahT = map2;
        this.zzahY = arrayList;
        Iterator<GoogleApiClient.ConnectionCallbacks> it = list.iterator();
        while (it.hasNext()) {
            this.zzahL.registerConnectionCallbacks(it.next());
        }
        Iterator<GoogleApiClient.OnConnectionFailedListener> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.zzahL.registerConnectionFailedListener(it2.next());
        }
        this.zzahz = zzfVar;
        this.zzagt = zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume() {
        this.zzXG.lock();
        try {
            if (zzpB()) {
                zzpC();
            }
        } finally {
            this.zzXG.unlock();
        }
    }

    public static int zza(Iterable<Api.zzb> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (Api.zzb zzbVar : iterable) {
            if (zzbVar.zzmE()) {
                z2 = true;
            }
            if (zzbVar.zznb()) {
                z3 = true;
            }
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(final GoogleApiClient googleApiClient, final zzv zzvVar, final boolean z) {
        zzmf.zzamA.zzf(googleApiClient).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.gms.common.api.internal.zzj.5
            @Override // com.google.android.gms.common.api.ResultCallback
            /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
            public void onResult(Status status) {
                com.google.android.gms.auth.api.signin.internal.zzq.zzaf(zzj.this.mContext).zznr();
                if (status.isSuccess() && zzj.this.isConnected()) {
                    zzj.this.reconnect();
                }
                zzvVar.zza(status);
                if (z) {
                    googleApiClient.disconnect();
                }
            }
        });
    }

    private static void zza(zze<?> zzeVar, com.google.android.gms.common.api.zza zzaVar, IBinder iBinder) {
        if (zzeVar.isReady()) {
            zzeVar.zza(new zzb(zzeVar, zzaVar, iBinder));
            return;
        }
        if (iBinder == null || !iBinder.isBinderAlive()) {
            zzeVar.zza(null);
        } else {
            zzb zzbVar = new zzb(zzeVar, zzaVar, iBinder);
            zzeVar.zza(zzbVar);
            try {
                iBinder.linkToDeath(zzbVar, 0);
                return;
            } catch (RemoteException e) {
            }
        }
        zzeVar.cancel();
        zzaVar.remove(zzeVar.zzpa().intValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    private void zzbB(int i) {
        zzp zzlVar;
        Integer num = this.zzahZ;
        if (num == null) {
            this.zzahZ = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            throw new IllegalStateException("Cannot use sign-in mode: " + zzbC(i) + ". Mode was already set to " + zzbC(this.zzahZ.intValue()));
        }
        if (this.zzahM != null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (Api.zzb zzbVar : this.zzahT.values()) {
            if (zzbVar.zzmE()) {
                z = true;
            }
            if (zzbVar.zznb()) {
                z2 = true;
            }
        }
        switch (this.zzahZ.intValue()) {
            case 1:
                if (!z) {
                    throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                }
                if (z2) {
                    throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
                zzlVar = new zzl(this.mContext, this, this.zzXG, this.zzagr, this.zzags, this.zzahT, this.zzahz, this.zzahA, this.zzagt, this.zzahY, this);
                this.zzahM = zzlVar;
                return;
            case 2:
                if (z) {
                    zzlVar = new com.google.android.gms.common.api.internal.zzd(this.mContext, this, this.zzXG, this.zzagr, this.zzags, this.zzahT, this.zzahz, this.zzahA, this.zzagt, this.zzahY);
                } else {
                    zzlVar = new zzl(this.mContext, this, this.zzXG, this.zzagr, this.zzags, this.zzahT, this.zzahz, this.zzahA, this.zzagt, this.zzahY, this);
                }
                this.zzahM = zzlVar;
                return;
            case 3:
            default:
                zzlVar = new zzl(this.mContext, this, this.zzXG, this.zzagr, this.zzags, this.zzahT, this.zzahz, this.zzahA, this.zzagt, this.zzahY, this);
                this.zzahM = zzlVar;
                return;
        }
    }

    static String zzbC(int i) {
        switch (i) {
            case 1:
                return "SIGN_IN_MODE_REQUIRED";
            case 2:
                return "SIGN_IN_MODE_OPTIONAL";
            case 3:
                return "SIGN_IN_MODE_NONE";
            default:
                return "UNKNOWN";
        }
    }

    private void zzpC() {
        this.zzahL.zzqR();
        this.zzahM.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzpD() {
        this.zzXG.lock();
        try {
            if (zzpF()) {
                zzpC();
            }
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect() {
        boolean z = true;
        com.google.android.gms.common.internal.zzx.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.zzXG.lock();
        try {
            if (this.zzagp >= 0) {
                if (this.zzahZ == null) {
                    z = false;
                }
                com.google.android.gms.common.internal.zzx.zza(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.zzahZ;
                if (num == null) {
                    this.zzahZ = Integer.valueOf(zza(this.zzahT.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            zzbB(this.zzahZ.intValue());
            this.zzahL.zzqR();
            ConnectionResult connectionResultBlockingConnect = this.zzahM.blockingConnect();
            this.zzXG.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.zzXG.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzx.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        com.google.android.gms.common.internal.zzx.zzb(timeUnit, "TimeUnit must not be null");
        this.zzXG.lock();
        try {
            Integer num = this.zzahZ;
            if (num == null) {
                this.zzahZ = Integer.valueOf(zza(this.zzahT.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzbB(this.zzahZ.intValue());
            this.zzahL.zzqR();
            ConnectionResult connectionResultBlockingConnect = this.zzahM.blockingConnect(j, timeUnit);
            this.zzXG.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.zzXG.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public PendingResult<Status> clearDefaultAccountAndReconnect() {
        com.google.android.gms.common.internal.zzx.zza(isConnected(), "GoogleApiClient is not connected yet.");
        com.google.android.gms.common.internal.zzx.zza(this.zzahZ.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        final zzv zzvVar = new zzv(this);
        if (this.zzahT.containsKey(zzmf.zzUI)) {
            zza((GoogleApiClient) this, zzvVar, false);
        } else {
            final AtomicReference atomicReference = new AtomicReference();
            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(this.mContext).addApi(zzmf.API).addConnectionCallbacks(new GoogleApiClient.ConnectionCallbacks() { // from class: com.google.android.gms.common.api.internal.zzj.3
                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnected(Bundle bundle) {
                    zzj.this.zza((GoogleApiClient) atomicReference.get(), zzvVar, true);
                }

                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnectionSuspended(int i) {
                }
            }).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.google.android.gms.common.api.internal.zzj.4
                @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
                public void onConnectionFailed(ConnectionResult connectionResult) {
                    zzvVar.zza(new Status(8));
                }
            }).setHandler(this.zzahR).build();
            atomicReference.set(googleApiClientBuild);
            googleApiClientBuild.connect();
        }
        return zzvVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect() {
        this.zzXG.lock();
        try {
            if (this.zzagp >= 0) {
                com.google.android.gms.common.internal.zzx.zza(this.zzahZ != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.zzahZ;
                if (num == null) {
                    this.zzahZ = Integer.valueOf(zza(this.zzahT.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            connect(this.zzahZ.intValue());
            this.zzXG.unlock();
        } catch (Throwable th) {
            this.zzXG.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect(int i) {
        this.zzXG.lock();
        boolean z = true;
        if (i != 3 && i != 1 && i != 2) {
            z = false;
        }
        try {
            com.google.android.gms.common.internal.zzx.zzb(z, "Illegal sign-in mode: " + i);
            zzbB(i);
            zzpC();
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void disconnect() {
        this.zzXG.lock();
        try {
            zzp zzpVar = this.zzahM;
            zzaa((zzpVar == null || zzpVar.disconnect()) ? false : true);
            Iterator<zzq<?>> it = this.zzahV.iterator();
            while (it.hasNext()) {
                it.next().clear();
            }
            this.zzahV.clear();
            for (com.google.android.gms.common.api.internal.zza.AbstractC0009zza<?, ?> abstractC0009zza : this.zzahN) {
                abstractC0009zza.zza((zzd) null);
                abstractC0009zza.cancel();
            }
            this.zzahN.clear();
            if (this.zzahM == null) {
                return;
            }
            zzpF();
            this.zzahL.zzqQ();
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.mContext);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.zzahO);
        printWriter.append(" mWorkQueue.size()=").print(this.zzahN.size());
        printWriter.append(" mUnconsumedRunners.size()=").println(this.zzahW.size());
        zzp zzpVar = this.zzahM;
        if (zzpVar != null) {
            zzpVar.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult getConnectionResult(Api<?> api) {
        ConnectionResult connectionResult;
        this.zzXG.lock();
        try {
            if (!isConnected() && !zzpB()) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (!this.zzahT.containsKey(api.zzoR())) {
                throw new IllegalArgumentException(api.getName() + " was never registered with GoogleApiClient");
            }
            ConnectionResult connectionResult2 = this.zzahM.getConnectionResult(api);
            if (connectionResult2 != null) {
                this.zzXG.unlock();
                return connectionResult2;
            }
            if (zzpB()) {
                connectionResult = ConnectionResult.zzafB;
            } else {
                Log.i("GoogleApiClientImpl", zzpH());
                Log.wtf("GoogleApiClientImpl", api.getName() + " requested in getConnectionResult is not connected but is not present in the failed  connections map", new Exception());
                connectionResult = new ConnectionResult(8, null);
            }
            this.zzXG.unlock();
            return connectionResult;
        } catch (Throwable th) {
            this.zzXG.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Looper getLooper() {
        return this.zzagr;
    }

    public int getSessionId() {
        return System.identityHashCode(this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean hasConnectedApi(Api<?> api) {
        Api.zzb zzbVar = this.zzahT.get(api.zzoR());
        return zzbVar != null && zzbVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnected() {
        zzp zzpVar = this.zzahM;
        return zzpVar != null && zzpVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnecting() {
        zzp zzpVar = this.zzahM;
        return zzpVar != null && zzpVar.isConnecting();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        return this.zzahL.isConnectionCallbacksRegistered(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return this.zzahL.isConnectionFailedListenerRegistered(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void reconnect() {
        disconnect();
        connect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzahL.registerConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzahL.registerConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void stopAutoManage(final FragmentActivity fragmentActivity) {
        if (this.zzagp < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        zzw zzwVarZza = zzw.zza(fragmentActivity);
        if (zzwVarZza == null) {
            new Handler(this.mContext.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.common.api.internal.zzj.6
                @Override // java.lang.Runnable
                public void run() {
                    if (fragmentActivity.isFinishing() || fragmentActivity.getSupportFragmentManager().isDestroyed()) {
                        return;
                    }
                    zzw.zzb(fragmentActivity).zzbD(zzj.this.zzagp);
                }
            });
        } else {
            zzwVarZza.zzbD(this.zzagp);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzahL.unregisterConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzahL.unregisterConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <C extends Api.zzb> C zza(Api.zzc<C> zzcVar) {
        C c = (C) this.zzahT.get(zzcVar);
        com.google.android.gms.common.internal.zzx.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, R extends Result, T extends com.google.android.gms.common.api.internal.zza.AbstractC0009zza<R, A>> T zza(T t) {
        com.google.android.gms.common.internal.zzx.zzb(t.zzoR() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        com.google.android.gms.common.internal.zzx.zzb(this.zzahT.containsKey(t.zzoR()), "GoogleApiClient is not configured to use the API required for this call.");
        this.zzXG.lock();
        try {
            zzp zzpVar = this.zzahM;
            if (zzpVar == null) {
                this.zzahN.add(t);
            } else {
                t = (T) zzpVar.zza(t);
            }
            return t;
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zza(zzx zzxVar) {
        this.zzXG.lock();
        try {
            if (this.zzaia == null) {
                this.zzaia = new HashSet();
            }
            this.zzaia.add(zzxVar);
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean zza(Api<?> api) {
        return this.zzahT.containsKey(api.zzoR());
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean zza(zzu zzuVar) {
        zzp zzpVar = this.zzahM;
        return zzpVar != null && zzpVar.zza(zzuVar);
    }

    void zzaa(boolean z) {
        for (zze<?> zzeVar : this.zzahW) {
            if (zzeVar.zzpa() != null) {
                zzeVar.zzpe();
                zza(zzeVar, this.zzahX, zza((Api.zzc) zzeVar.zzoR()).zzoT());
            } else if (z) {
                zzeVar.zzpg();
            } else {
                zzeVar.cancel();
            }
            this.zzahW.remove(zzeVar);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, T extends com.google.android.gms.common.api.internal.zza.AbstractC0009zza<? extends Result, A>> T zzb(T t) {
        com.google.android.gms.common.internal.zzx.zzb(t.zzoR() != null, "This task can not be executed (it's probably a Batch or malformed)");
        this.zzXG.lock();
        try {
            if (this.zzahM == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (zzpB()) {
                this.zzahN.add(t);
                while (!this.zzahN.isEmpty()) {
                    com.google.android.gms.common.api.internal.zza.AbstractC0009zza<?, ?> abstractC0009zzaRemove = this.zzahN.remove();
                    zzb((zze) abstractC0009zzaRemove);
                    abstractC0009zzaRemove.zzw(Status.zzagE);
                }
            } else {
                t = (T) this.zzahM.zzb(t);
            }
            this.zzXG.unlock();
            return t;
        } catch (Throwable th) {
            this.zzXG.unlock();
            throw th;
        }
    }

    <A extends Api.zzb> void zzb(zze<A> zzeVar) {
        this.zzahW.add(zzeVar);
        zzeVar.zza(this.zzaib);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzb(zzx zzxVar) {
        String str;
        Exception exc;
        this.zzXG.lock();
        try {
            Set<zzx> set = this.zzaia;
            if (set != null) {
                if (!set.remove(zzxVar)) {
                    str = "Failed to remove pending transform - this may lead to memory leaks!";
                    exc = new Exception();
                } else if (!zzpG()) {
                    this.zzahM.zzpj();
                }
            }
            str = "Attempted to remove pending transform when no transforms are registered.";
            exc = new Exception();
            Log.wtf("GoogleApiClientImpl", str, exc);
        } finally {
            this.zzXG.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzp.zza
    public void zzc(int i, boolean z) {
        if (i == 1 && !z) {
            zzpE();
        }
        for (zze<?> zzeVar : this.zzahW) {
            if (z) {
                zzeVar.zzpe();
            }
            zzeVar.zzx(new Status(8, "The connection to Google Play services was lost"));
        }
        this.zzahW.clear();
        this.zzahL.zzbT(i);
        this.zzahL.zzqQ();
        if (i == 2) {
            zzpC();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzp.zza
    public void zzd(ConnectionResult connectionResult) {
        if (!this.zzags.zzd(this.mContext, connectionResult.getErrorCode())) {
            zzpF();
        }
        if (zzpB()) {
            return;
        }
        this.zzahL.zzk(connectionResult);
        this.zzahL.zzqQ();
    }

    @Override // com.google.android.gms.common.api.internal.zzp.zza
    public void zzi(Bundle bundle) {
        while (!this.zzahN.isEmpty()) {
            zzb(this.zzahN.remove());
        }
        this.zzahL.zzk(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzoW() {
        zzp zzpVar = this.zzahM;
        if (zzpVar != null) {
            zzpVar.zzoW();
        }
    }

    boolean zzpB() {
        return this.zzahO;
    }

    void zzpE() {
        if (zzpB()) {
            return;
        }
        this.zzahO = true;
        if (this.zzahS == null) {
            this.zzahS = (zzc) zzn.zza(this.mContext.getApplicationContext(), new zzc(this), this.zzags);
        }
        zza zzaVar = this.zzahR;
        zzaVar.sendMessageDelayed(zzaVar.obtainMessage(1), this.zzahP);
        zza zzaVar2 = this.zzahR;
        zzaVar2.sendMessageDelayed(zzaVar2.obtainMessage(2), this.zzahQ);
    }

    boolean zzpF() {
        if (!zzpB()) {
            return false;
        }
        this.zzahO = false;
        this.zzahR.removeMessages(2);
        this.zzahR.removeMessages(1);
        zzc zzcVar = this.zzahS;
        if (zzcVar != null) {
            zzcVar.unregister();
            this.zzahS = null;
        }
        return true;
    }

    boolean zzpG() {
        Lock lock;
        this.zzXG.lock();
        try {
            Set<zzx> set = this.zzaia;
            if (set == null) {
                return false;
            }
            return !set.isEmpty();
        } finally {
            this.zzXG.unlock();
        }
    }

    String zzpH() {
        StringWriter stringWriter = new StringWriter();
        dump("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <L> zzq<L> zzr(L l) {
        com.google.android.gms.common.internal.zzx.zzb(l, "Listener must not be null");
        this.zzXG.lock();
        try {
            zzq<L> zzqVar = new zzq<>(this.zzagr, l);
            this.zzahV.add(zzqVar);
            return zzqVar;
        } finally {
            this.zzXG.unlock();
        }
    }
}
